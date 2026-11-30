package com.huawei.secure.android.common.ssl;

import android.content.Context;
import android.webkit.SslErrorHandler;
import com.huawei.secure.android.common.ssl.util.e;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class WebViewSSLCheckThread$a implements Callback {
    final /* synthetic */ WebViewSSLCheckThread$Callback a;
    final /* synthetic */ Context b;
    final /* synthetic */ String c;
    final /* synthetic */ SslErrorHandler d;

    public WebViewSSLCheckThread$a(WebViewSSLCheckThread$Callback webViewSSLCheckThread$Callback, Context context, String str, SslErrorHandler sslErrorHandler) {
        this.a = webViewSSLCheckThread$Callback;
        this.b = context;
        this.c = str;
        this.d = sslErrorHandler;
    }

    public void onFailure(Call call, IOException iOException) {
        e.b(WebViewSSLCheckThread.a(), "onFailure , IO Exception : " + iOException.getMessage());
        WebViewSSLCheckThread$Callback webViewSSLCheckThread$Callback = this.a;
        if (webViewSSLCheckThread$Callback != null) {
            webViewSSLCheckThread$Callback.onCancel(this.b, this.c);
        } else {
            this.d.cancel();
        }
    }

    public void onResponse(Call call, Response response) throws IOException {
        e.b(WebViewSSLCheckThread.a(), "onResponse . proceed");
        WebViewSSLCheckThread$Callback webViewSSLCheckThread$Callback = this.a;
        if (webViewSSLCheckThread$Callback != null) {
            webViewSSLCheckThread$Callback.onProceed(this.b, this.c);
        } else {
            this.d.proceed();
        }
    }
}
