package cn.jpush.android.ui;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import cn.jpush.android.d.d;
import cn.jpush.android.helper.Logger;
import java.util.PriorityQueue;
import java.util.Queue;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a extends WebViewClient {
    private final d a;
    private final Context b;
    private boolean c = false;
    private String d = "";
    private boolean f = false;
    private Queue<String> e = new PriorityQueue();

    public a(d dVar, Context context) {
        this.a = dVar;
        this.b = context;
    }

    private boolean a(String str) {
        boolean z = false;
        try {
            Intent intentA = str.startsWith("android-app://") ? cn.jpush.android.ad.b.a(str, 2) : cn.jpush.android.ad.b.a(str, 1);
            Context context = this.b;
            if (context != null && intentA != null) {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && packageManager.resolveActivity(intentA, 0) == null) {
                    Logger.w("JPushWebViewClient", "open deeplink intent can be not resolved, url: ".concat(str));
                    return true;
                }
                intentA.addCategory("android.intent.category.BROWSABLE");
                if (!str.startsWith("android-app://")) {
                    intentA.setComponent(null);
                }
                Intent intentA2 = cn.jpush.android.ad.b.a(str, 0);
                intentA2.setFlags(268435456);
                this.b.startActivity(intentA2);
                Logger.d("JPushWebViewClient", "h5 open deeplink success, url: ".concat(str));
            }
            z = true;
        } catch (Throwable th) {
            Logger.w("JPushWebViewClient", "[openDeeplink] Bad URI " + str + ": " + th.getMessage());
        }
        long j = z ? 976L : 977L;
        d dVar = this.a;
        byte b = dVar.ai;
        if (b == 0) {
            cn.jpush.android.helper.d.a(dVar.d, j, this.b);
        } else {
            cn.jpush.android.helper.d.a(dVar.d, "", b, j, this.b);
        }
        return z;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        this.d = str;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        Logger.ww("JPushWebViewClient", "onReceivedSslError stop show:" + webView.getUrl());
        sslErrorHandler.cancel();
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        String string;
        Intent intent;
        String[] strArrSplit;
        String strConcat = str;
        if (strConcat == null || strConcat.trim().isEmpty()) {
            Logger.w("JPushWebViewClient", "Invalid URL: null or empty");
            return true;
        }
        try {
            Uri.parse(strConcat);
            Context context = webView.getContext();
            Logger.i("JPushWebViewClient", "Url vaule is :".concat(strConcat));
            try {
                webView.getSettings().setSavePassword(false);
                cn.jpush.android.ad.b.a(webView);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("url", strConcat);
                    string = jSONObject.toString();
                } catch (Exception e) {
                    Logger.e("JPushWebViewClient", "JSON error", e);
                    string = "{\"url\":\"\"}";
                }
                if (strConcat.endsWith(".mp3")) {
                    Intent intent2 = new Intent("android.intent.action.VIEW");
                    intent2.setDataAndType(Uri.parse(strConcat), "audio/*");
                    webView.getContext().startActivity(intent2);
                    return true;
                }
                try {
                    if (strConcat.endsWith(".mp4") || strConcat.endsWith(".3gp")) {
                        Intent intent3 = new Intent("android.intent.action.VIEW");
                        intent3.setDataAndType(Uri.parse(strConcat), "video/*");
                        webView.getContext().startActivity(intent3);
                        return true;
                    }
                    if (strConcat.endsWith(".apk")) {
                        webView.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strConcat)));
                        return true;
                    }
                    if (strConcat.startsWith("http")) {
                        d dVar = this.a;
                        byte b = dVar.ai;
                        if (b == 0) {
                            cn.jpush.android.helper.d.a(dVar.d, 1016L, string, this.b);
                        } else {
                            cn.jpush.android.helper.d.a(dVar.d, "", b, 1016L, this.b, null, string);
                        }
                        return false;
                    }
                    if (!strConcat.startsWith("mailto")) {
                        return a(strConcat);
                    }
                    if (strConcat.lastIndexOf("direct=") < 0 && !strConcat.startsWith("mailto")) {
                        strConcat = strConcat.indexOf("?") > 0 ? strConcat.concat("&direct=false") : strConcat.concat("?direct=false");
                        strConcat.lastIndexOf("direct=");
                    }
                    int iIndexOf = strConcat.indexOf("?");
                    String strSubstring = strConcat.substring(0, iIndexOf);
                    String strSubstring2 = strConcat.substring(iIndexOf);
                    Logger.v("JPushWebViewClient", "Uri: ".concat(strSubstring));
                    Logger.v("JPushWebViewClient", "QueryString: ".concat(strSubstring2));
                    if (strSubstring.startsWith("mailto") && (strArrSplit = strSubstring.split(":")) != null && strArrSplit.length == 2) {
                        int iIndexOf2 = strSubstring2.indexOf("title=") + 6;
                        int iIndexOf3 = strSubstring2.indexOf("&content=");
                        String strSubstring3 = strSubstring2.substring(iIndexOf2, iIndexOf3);
                        String strSubstring4 = strSubstring2.substring(iIndexOf3 + 9);
                        String[] strArr = {strArrSplit[1]};
                        intent = new Intent("android.intent.action.SEND");
                        intent.setType("plain/text");
                        intent.putExtra("android.intent.extra.EMAIL", strArr);
                        intent.putExtra("android.intent.extra.SUBJECT", strSubstring3);
                        intent.putExtra("android.intent.extra.TEXT", strSubstring4);
                    } else {
                        intent = null;
                    }
                    if (intent != null) {
                        context.startActivity(intent);
                    }
                    d dVar2 = this.a;
                    byte b2 = dVar2.ai;
                    if (b2 == 0) {
                        cn.jpush.android.helper.d.a(dVar2.d, 1016L, string, this.b);
                    } else {
                        cn.jpush.android.helper.d.a(dVar2.d, "", b2, 1016L, this.b, null, string);
                    }
                    return true;
                } catch (Throwable unused) {
                    Logger.e("JPushWebViewClient", "Invalid url");
                    return true;
                }
            } catch (Throwable unused2) {
            }
        } catch (Exception unused3) {
            Logger.w("JPushWebViewClient", "Invalid URL format: ".concat(strConcat));
            return true;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    public void a(boolean z) {
        this.f = z;
    }
}
