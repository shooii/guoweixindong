package com.tencent.bugly.crashreport;

import android.webkit.WebSettings;
import android.webkit.WebView;
import com.tencent.bugly.crashreport.crash.h5.H5JavaScriptInterface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class CrashReport$1 implements CrashReport$a {
    final /* synthetic */ WebView a;

    public CrashReport$1(WebView webView) {
        this.a = webView;
    }

    @Override // com.tencent.bugly.crashreport.CrashReport$a
    public final String a() {
        return this.a.getUrl();
    }

    @Override // com.tencent.bugly.crashreport.CrashReport$a
    public final void b() {
        WebSettings settings = this.a.getSettings();
        if (settings.getJavaScriptEnabled()) {
            return;
        }
        settings.setJavaScriptEnabled(true);
    }

    @Override // com.tencent.bugly.crashreport.CrashReport$a
    public final CharSequence c() {
        return this.a.getContentDescription();
    }

    @Override // com.tencent.bugly.crashreport.CrashReport$a
    public final void a(String str) {
        this.a.loadUrl(str);
    }

    @Override // com.tencent.bugly.crashreport.CrashReport$a
    public final void a(H5JavaScriptInterface h5JavaScriptInterface, String str) {
        this.a.addJavascriptInterface(h5JavaScriptInterface, str);
    }
}
