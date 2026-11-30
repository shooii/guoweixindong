package cn.jpush.android.ui;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.View$OnClickListener;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager$LayoutParams;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.LinearLayout$LayoutParams;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import cn.jpush.android.ad.m;
import cn.jpush.android.ad.p;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.ProxyActivityAction;
import cn.jpush.android.webview.bridge.HostJsScope;
import cn.jpush.android.webview.bridge.d;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.File;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c extends ProxyActivityAction {
    public static d a;
    private cn.jpush.android.d.d c;
    private String e;
    private WebView g;
    private RelativeLayout h;
    private TextView i;
    private ImageButton j;
    private ProgressBar k;
    private a l;
    private int b = 0;
    private boolean d = false;
    private boolean f = false;
    private View$OnClickListener m = new c$2(this);

    private void b(Activity activity, cn.jpush.android.d.d dVar) {
        String str;
        Logger.i("PushActivityImpl", "Action: processShow");
        if (dVar == null) {
            Logger.ww("PushActivityImpl", "Null message entity! Close PushActivity!");
        } else {
            if (dVar.ae != 0) {
                return;
            }
            this.b = dVar.ac;
            int identifier = activity.getResources().getIdentifier("jpush_webview_layout", "layout", activity.getPackageName());
            if (identifier == 0) {
                str = "Please add layout resource jpush_webview_layout.xml to res/layout !";
            } else {
                activity.setContentView(identifier);
                String str2 = dVar.Z;
                if (cn.jpush.android.ad.b.c(str2)) {
                    String str3 = dVar.ab;
                    if (dVar.s) {
                        int identifier2 = activity.getResources().getIdentifier("actionbarLayoutId", "id", activity.getPackageName());
                        if (identifier2 == 0) {
                            str = "Please use default code in jpush_webview_layout.xml!";
                        } else {
                            View viewFindViewById = activity.findViewById(identifier2);
                            if (viewFindViewById != null) {
                                a(activity, viewFindViewById, dVar);
                                if (TextUtils.isEmpty(str3) || !new File(str3.replace("file://", "")).exists() || this.d) {
                                    this.g.loadUrl(str2);
                                } else {
                                    this.g.loadUrl(str3);
                                }
                            }
                        }
                    }
                    if (this.d || this.f) {
                        return;
                    }
                    byte b = dVar.ai;
                    if (b == 0) {
                        cn.jpush.android.helper.d.a(this.e, 1000L, activity);
                        return;
                    } else {
                        cn.jpush.android.helper.d.a(dVar.d, "", b, 1000L, activity);
                        return;
                    }
                }
                cn.jpush.android.x.b.c(activity, dVar);
            }
            Logger.ee("PushActivityImpl", str);
        }
        activity.finish();
    }

    private void c(Activity activity) {
        try {
            WindowManager$LayoutParams attributes = activity.getWindow().getAttributes();
            attributes.flags &= -1025;
            activity.getWindow().setAttributes(attributes);
            activity.getWindow().clearFlags(512);
        } catch (Throwable unused) {
            Logger.w("PushActivityImpl", "quitFullScreen errno");
        }
    }

    public void a(Activity activity, View view, cn.jpush.android.d.d dVar) {
        try {
            String str = dVar.aa;
            view.setFocusable(true);
            int identifier = activity.getResources().getIdentifier("fullWebView", "id", activity.getPackageName());
            if (identifier > 0) {
                ((LinearLayout) view).removeView(activity.findViewById(identifier));
            }
            WebView webView = new WebView(activity.getApplicationContext());
            this.g = webView;
            webView.setLayoutParams(new LinearLayout$LayoutParams(-1, -1));
            this.g.setBackgroundColor(Color.parseColor("#000000"));
            ((LinearLayout) view).addView(this.g);
            this.h = (RelativeLayout) activity.findViewById(activity.getResources().getIdentifier("rlRichpushTitleBar", "id", activity.getPackageName()));
            this.i = (TextView) activity.findViewById(activity.getResources().getIdentifier("tvRichpushTitle", "id", activity.getPackageName()));
            this.j = (ImageButton) activity.findViewById(activity.getResources().getIdentifier("imgRichpushBtnBack", "id", activity.getPackageName()));
            this.k = (ProgressBar) activity.findViewById(activity.getResources().getIdentifier("pushPrograssBar", "id", activity.getPackageName()));
            if (this.g == null || this.h == null || this.i == null || this.j == null) {
                Logger.ee("PushActivityImpl", "Please use default code in jpush_webview_layout.xml!");
                activity.finish();
            }
            if (1 == dVar.ad) {
                this.h.setVisibility(8);
                activity.getWindow().setFlags(DataUtil.SIZE_1K, DataUtil.SIZE_1K);
            } else {
                this.i.setText(str);
                this.j.setOnClickListener(this.m);
                p.a(activity.getApplicationContext(), this.j, true, 10, 6, 10, 6);
            }
            this.g.setScrollbarFadingEnabled(true);
            this.g.setScrollBarStyle(33554432);
            WebSettings settings = this.g.getSettings();
            cn.jpush.android.ad.b.c(settings);
            cn.jpush.android.ad.b.a(this.g);
            cn.jpush.android.ad.b.a(settings);
            settings.setSavePassword(false);
            a = new d(activity, dVar);
            Logger.dd("PushActivityImpl", "Android sdk version greater than or equal to 17, Java—Js interact by annotation!");
            Logger.d("PushActivityImpl", "Android sdk version greater than or equal to 17, Java—Js interact by annotation!");
            b();
            this.g.setWebChromeClient(new cn.jpush.android.webview.bridge.a("JPushWeb", HostJsScope.class, this.k, this.i));
            a aVar = new a(dVar, activity);
            this.l = aVar;
            aVar.a(this.f);
            this.g.setWebViewClient(this.l);
            HostJsScope.setWebViewHelper(a);
        } catch (Throwable unused) {
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onBackPressed(Activity activity) {
        Activity activity2;
        byte b;
        WebView webView = this.g;
        if (webView != null && webView.canGoBack()) {
            this.g.goBack();
            return;
        }
        cn.jpush.android.d.d dVar = this.c;
        if (dVar == null || (b = dVar.ai) == 0) {
            activity2 = activity;
            cn.jpush.android.helper.d.a(this.e, 1006L, activity2);
        } else {
            activity2 = activity;
            cn.jpush.android.helper.d.a(this.e, "", b, 1006L, activity2);
        }
        a(activity2);
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onCreate(Activity activity, Bundle bundle) {
        cn.jpush.android.ad.b.e(activity);
        b(activity);
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public boolean onCreateOptionsMenu(Activity activity, Menu menu) {
        return false;
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onDestroy(Activity activity) {
        WebView webView = this.g;
        if (webView != null) {
            ViewParent parent = webView.getParent();
            if (parent != null) {
                Logger.d("PushActivityImpl", "webview parent view " + parent.toString());
                ((ViewGroup) parent).removeView(this.g);
            }
            this.g.getSettings().setJavaScriptEnabled(false);
            this.g.clearCache(true);
            this.g.clearHistory();
            this.g.clearView();
            this.g.removeAllViews();
            this.g.clearSslPreferences();
            this.g.destroy();
            this.g = null;
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onEvent(Activity activity, String str, Bundle bundle) {
        if (TextUtils.isEmpty(str) || !str.equals("push_show_titlebar")) {
            return;
        }
        activity.runOnUiThread(new c$1(this, "PushActivityImpl#onEvent"));
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public boolean onKeyDown(Activity activity, int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onNewIntent(Activity activity, Intent intent) {
        activity.setIntent(intent);
        b(activity);
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onPause(Activity activity) {
        WebView webView = this.g;
        if (webView != null) {
            webView.onPause();
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onResume(Activity activity) {
        WebView webView = this.g;
        if (webView != null) {
            webView.onResume();
            HostJsScope.setWebViewHelper(a);
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onRestart(Activity activity) {
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onStop(Activity activity) {
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onConfigurationChanged(Activity activity, Configuration configuration) {
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onStart(Activity activity, Intent intent) {
    }

    private void b(Activity activity) {
        if (activity.getIntent() != null) {
            try {
                if (cn.jpush.android.x.b.a(activity, activity.getIntent())) {
                    this.d = activity.getIntent().getBooleanExtra(PushActivity.FROM_OTHER_WAY, false);
                    cn.jpush.android.d.d dVarA = a(activity, activity.getIntent());
                    this.c = dVarA;
                    if (dVarA == null) {
                        Logger.ww("PushActivityImpl", "Warning，null message entity! Close PushActivity!");
                        activity.finish();
                        return;
                    } else {
                        this.e = dVarA.d;
                        this.f = !TextUtils.isEmpty(dVarA.bh);
                        a(activity, this.c);
                        cn.jpush.android.k.a.a(activity, this.c);
                        return;
                    }
                }
                return;
            } catch (Throwable th) {
                Logger.ee("PushActivityImpl", "Extra data is not serializable!" + th);
            }
        } else {
            Logger.ww("PushActivityImpl", "PushActivity get NULL intent!");
        }
        activity.finish();
    }

    private void b() {
        try {
            m.a(this.g, "addJavascriptInterface", new Class[]{Object.class, String.class}, new Object[]{a, "JPushWeb"});
        } catch (Throwable th) {
            Logger.e("PushActivityImpl", "addJavascriptInterface failed:" + th.toString());
        }
    }

    private cn.jpush.android.d.d a(Activity activity, Intent intent) {
        cn.jpush.android.d.d dVarB = cn.jpush.android.x.b.b(activity, activity.getIntent());
        if (dVarB != null) {
            return dVarB;
        }
        Logger.dd("PushActivityImpl", "parse entity form plugin plateform");
        String string = intent.getData() != null ? intent.getData().toString() : null;
        if (TextUtils.isEmpty(string) && intent.getExtras() != null) {
            string = intent.getExtras().getString("JMessageExtra");
        }
        Logger.d("PushActivityImpl", "content:" + string);
        return cn.jpush.android.ac.d.a(activity, string, "");
    }

    public void a() {
        try {
            RelativeLayout relativeLayout = this.h;
            if (relativeLayout == null || relativeLayout.getVisibility() != 8) {
                return;
            }
            this.h.setVisibility(0);
            c((Activity) this.h.getContext());
            this.j.setOnClickListener(this.m);
            WebView webView = this.g;
            if (webView != null) {
                webView.postDelayed(new c$3(this, "PushActivityImpl#showTitleBar"), 1000L);
            }
        } catch (Throwable unused) {
        }
    }

    public void a(Activity activity) {
        activity.finish();
        if (1 == this.b) {
            try {
                ActivityManager activityManager = (ActivityManager) activity.getSystemService("activity");
                ComponentName componentName = activityManager.getRunningTasks(1).get(0).baseActivity;
                ComponentName componentName2 = activityManager.getRunningTasks(1).get(0).topActivity;
                Logger.d("PushActivityImpl", "baseActivity  = " + componentName.toString());
                Logger.d("PushActivityImpl", "topActivity  = " + componentName2.toString());
                if (componentName2.toString().equals(componentName.toString())) {
                    cn.jpush.android.ad.b.f(activity);
                }
            } catch (Throwable unused) {
                Logger.ww("PushActivityImpl", "Get running tasks failed.");
                cn.jpush.android.ad.b.f(activity);
            }
        }
    }

    public static /* synthetic */ WebView a(c cVar) {
        return cVar.g;
    }

    private void a(Activity activity, cn.jpush.android.d.d dVar) {
        if (dVar == null) {
            Logger.ww("PushActivityImpl", "Null message entity! Close PushActivity!");
            activity.finish();
        } else {
            if (dVar.r == 0) {
                activity.setRequestedOrientation(1);
                b(activity, dVar);
                return;
            }
            Logger.w("PushActivityImpl", "Invalid msg type to show - " + dVar.r);
            cn.jpush.android.x.b.c(activity, dVar);
            activity.finish();
        }
    }
}
