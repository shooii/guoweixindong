package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebViewActivity$b extends WebViewClient {
    public final /* synthetic */ Map a;
    public final /* synthetic */ WebViewActivity b;

    public WebViewActivity$b(WebViewActivity webViewActivity, Map map) {
        this.b = webViewActivity;
        this.a = map;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        webView.loadUrl(webResourceRequest.getUrl().toString(), this.a);
        return true;
    }
}
