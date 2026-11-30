package cn.jpush.android.api;

import android.content.Context;
import android.text.TextUtils;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageButton;
import cn.jpush.android.ad.b;
import cn.jpush.android.ad.h;
import cn.jpush.android.d.d;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.webview.bridge.HostJsScope;
import cn.jpush.android.webview.bridge.a;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class SystemAlertHelper$1 extends h {
    final /* synthetic */ d a;
    final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemAlertHelper$1(String str, d dVar, Context context) {
        super(str);
        this.a = dVar;
        this.b = context;
    }

    @Override // cn.jpush.android.ad.h
    public void a() {
        String str = this.a.Z;
        if (TextUtils.isEmpty(str)) {
            Logger.e("SystemAlertHelper", " not Rich Notification");
            return;
        }
        SystemAlertHelper.a((WindowManager) this.b.getSystemService("window"));
        SystemAlertHelper.a(new WebView(this.b));
        SystemAlertHelper.a(new ImageButton(this.b));
        SystemAlertHelper.a(this.b, SystemAlertHelper.a(), SystemAlertHelper.b(), SystemAlertHelper.c());
        SystemAlertHelper.b().setHorizontalScrollBarEnabled(false);
        SystemAlertHelper.b().setVerticalScrollBarEnabled(false);
        SystemAlertHelper.b().setScrollbarFadingEnabled(true);
        SystemAlertHelper.b().setScrollBarStyle(33554432);
        b.c(SystemAlertHelper.b().getSettings());
        b.a(SystemAlertHelper.b());
        SystemAlertHelper.b().setWebChromeClient(new a("JPushWeb", HostJsScope.class, null, null));
        SystemAlertHelper.b().setWebViewClient(new cn.jpush.android.ui.a(this.a, this.b));
        if (!TextUtils.isEmpty(str) && str.startsWith("http")) {
            SystemAlertHelper.b().loadUrl(str);
        }
        SystemAlertHelper.c().setOnClickListener(new SystemAlertHelper$1$1(this));
    }
}
