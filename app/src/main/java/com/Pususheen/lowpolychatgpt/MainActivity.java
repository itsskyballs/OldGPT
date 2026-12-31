package com.Pususheen.lowpolychatgpt;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.Toast;

import org.mozilla.geckoview.GeckoRuntime;
import org.mozilla.geckoview.GeckoSession;
import org.mozilla.geckoview.GeckoView;

public final class MainActivity extends Activity {
    private static final String HOME_URL = "https://chatgpt.com/";

    private GeckoRuntime runtime;
    private GeckoSession session;
    private GeckoView geckoView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE);

        runtime = GeckoRuntime.create(this);
        session = new GeckoSession();
        session.open(runtime);

        geckoView = new GeckoView(this);
        geckoView.setSession(session);

        FrameLayout root = new FrameLayout(this);
        root.addView(geckoView, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT));
        setContentView(root);

        session.loadUri(HOME_URL);
    }

    @Override
    public void onBackPressed() {
        if (session != null && session.canGoBack()) {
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
        if (runtime != null) {
            runtime.shutdown();
            runtime = null;
        }
        super.onDestroy();
    }
}
