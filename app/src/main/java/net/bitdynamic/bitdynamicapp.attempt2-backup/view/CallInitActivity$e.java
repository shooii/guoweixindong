package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import defpackage.ow;
import defpackage.qw;
import defpackage.r05;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CallInitActivity$e extends WebViewClient {
    public final /* synthetic */ CallInitActivity a;

    public CallInitActivity$e(CallInitActivity callInitActivity) {
        this.a = callInitActivity;
    }

    public static /* synthetic */ void a(CallInitActivity$e callInitActivity$e, String str) {
        callInitActivity$e.b(str);
    }

    public final /* synthetic */ void b(String str) {
        if (str.toLowerCase().endsWith("video")) {
            CallInitActivity.k1(this.a);
        }
        CallInitActivity.m1(this.a, str.contains("about:blank"));
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        if (CallInitActivity.b1(this.a)) {
            return;
        }
        if (CallInitActivity.c1(this.a) != null) {
            CallInitActivity.c1(this.a).dismiss();
            CallInitActivity.h1(this.a, null);
        }
        this.a.runOnUiThread(new ow(this, str));
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        CallInitActivity.g1(this.a, true);
        Objects.toString(webResourceError.getDescription());
        webResourceError.getErrorCode();
        if (CallInitActivity.c1(this.a) != null) {
            CallInitActivity.c1(this.a).dismiss();
            CallInitActivity.h1(this.a, null);
        }
        r05.g(String.format("Error(%d): %s", Integer.valueOf(webResourceError.getErrorCode()), webResourceError.getDescription()));
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        sslErrorHandler.cancel();
        CallInitActivity.g1(this.a, true);
        if (CallInitActivity.c1(this.a) != null) {
            CallInitActivity.c1(this.a).dismiss();
            CallInitActivity.h1(this.a, null);
        }
        CallInitActivity.l1(this.a, sslError.getPrimaryError());
    }

    public /* synthetic */ CallInitActivity$e(CallInitActivity callInitActivity, qw qwVar) {
        this(callInitActivity);
    }
}
