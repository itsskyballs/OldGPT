package com.Pususheen.lowpolychatgpt;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;

import org.mozilla.geckoview.GeckoRuntime;
import org.mozilla.geckoview.GeckoRuntimeSettings;
import org.mozilla.geckoview.GeckoSession;
import org.mozilla.geckoview.GeckoView;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public final class MainActivity extends Activity {
    private static final String HOME_URL = "https://chatgpt.com/";

    // GeckoRuntime belongs to the app process, not the Activity. Recreating it while
    // Android is changing configuration or restoring the Activity can crash Gecko.
    private static GeckoRuntime runtime;

    private GeckoSession session;
    private GeckoView geckoView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE);

        if (runtime == null) {
            prepareLegacyGraphicsPrefs();
            GeckoRuntimeSettings settings = new GeckoRuntimeSettings.Builder().build();
            runtime = GeckoRuntime.create(getApplicationContext(), settings);
        }

        session = new GeckoSession();
        // GeckoView 118 workaround for Bug 1758212: always attach a content delegate.
        session.setContentDelegate(new GeckoSession.ContentDelegate() {});
        session.open(runtime);

        geckoView = new GeckoView(this);
        geckoView.setSession(session);

        FrameLayout root = new FrameLayout(this);
        root.addView(geckoView, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT));
        setContentView(root);

        if (savedInstanceState == null) {
            session.loadUri(HOME_URL);
        }
    }

    /**
     * GeckoView 118 can crash at startup on older Android GPUs (notably Adreno 3xx).
     * On Android 4.x, force software WebRender and keep the compositor in-process.
     * GeckoView 118 ignores configFilePath on these Android versions, so use profile
     * user.js, which Gecko reads before initializing its rendering pipeline.
     */
    private void prepareLegacyGraphicsPrefs() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            return;
        }

        File mozillaDir = new File(getFilesDir(), "mozilla");
        File profileDir = new File(mozillaDir, "oldgpt.default");
        if (!profileDir.isDirectory() && !profileDir.mkdirs()) {
            return;
        }

        File profilesIni = new File(mozillaDir, "profiles.ini");
        String profiles = "[Profile0]\nName=default\nIsRelative=1\n"
                + "Path=oldgpt.default\nDefault=1\n\n"
                + "[General]\nStartWithLastProfile=1\nVersion=2\n";
        writeIfDifferent(profilesIni, profiles);

        File userJs = new File(profileDir, "user.js");
        String prefs = "user_pref(\"gfx.webrender.software\", true);\n"
                + "user_pref(\"layers.gpu-process.enabled\", false);\n";
        writeIfDifferent(userJs, prefs);
    }

    private static void writeIfDifferent(File file, String value) {
        try {
            if (file.isFile()) {
                java.io.FileInputStream input = new java.io.FileInputStream(file);
                byte[] existing = new byte[(int) file.length()];
                int read = input.read(existing);
                input.close();
                if (read == existing.length
                        && value.equals(new String(existing, StandardCharsets.UTF_8))) {
                    return;
                }
            }
            File parent = file.getParentFile();
            if (parent != null && !parent.isDirectory() && !parent.mkdirs()) {
                return;
            }
            FileOutputStream output = new FileOutputStream(file, false);
            output.write(value.getBytes(StandardCharsets.UTF_8));
            output.flush();
            output.close();
        } catch (IOException ignored) {
            // Gecko will continue with its default settings if profile prefs cannot be written.
        }
    }

    @Override
    public void onBackPressed() {
        if (session != null && session.isOpen()) {
            session.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {
        if (geckoView != null) {
            geckoView.releaseSession();
            geckoView = null;
        }
        if (session != null) {
            session.close();
            session = null;
        }
        // Do not shut down the static runtime here; Gecko is process-scoped.
        super.onDestroy();
    }
}
