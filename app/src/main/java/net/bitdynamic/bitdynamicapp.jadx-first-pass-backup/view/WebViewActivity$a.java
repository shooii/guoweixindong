package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ProgressBar;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebViewActivity$a extends WebChromeClient {
    public final /* synthetic */ ProgressBar a;
    public final /* synthetic */ WebViewActivity b;

    public WebViewActivity$a(WebViewActivity webViewActivity, ProgressBar progressBar) {
        this.b = webViewActivity;
        this.a = progressBar;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        this.a.setProgress(i);
        this.a.setVisibility(i >= 100 ? 8 : 0);
    }
}
