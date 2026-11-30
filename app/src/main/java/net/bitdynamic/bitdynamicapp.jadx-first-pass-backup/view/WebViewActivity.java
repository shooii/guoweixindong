package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import android.widget.ProgressBar;
import android.widget.TextView;
import defpackage.eg5;
import defpackage.oo;
import defpackage.r05;
import java.util.HashMap;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebViewActivity extends oo {
    public static /* synthetic */ void J0(WebViewActivity webViewActivity, View view) {
        webViewActivity.K0(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void K0(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.e0);
        String stringExtra = getIntent().getStringExtra("webViewUrl");
        String stringExtra2 = getIntent().getStringExtra("webViewTitle");
        String stringExtra3 = getIntent().getStringExtra("token");
        if (stringExtra2 != null && !stringExtra2.isEmpty()) {
            ((TextView) findViewById(R.id.h9)).setText(stringExtra2);
        }
        findViewById(R.id.S0).setOnClickListener(new eg5(this));
        WebView webView = (WebView) findViewById(R.id.H9);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebChromeClient(new WebViewActivity$a(this, (ProgressBar) findViewById(R.id.x5)));
        if (TextUtils.isEmpty(stringExtra)) {
            r05.f(this, "url is null");
            return;
        }
        if (TextUtils.isEmpty(stringExtra3)) {
            webView.loadUrl(stringExtra);
            return;
        }
        HashMap map = new HashMap();
        map.put("Authorization", "Bearer " + stringExtra3);
        webView.setWebViewClient(new WebViewActivity$b(this, map));
        webView.loadUrl(stringExtra, map);
    }
}
