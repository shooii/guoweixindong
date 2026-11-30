package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Context;
import android.content.Intent;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.DisplayCutout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.a;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.ar3;
import defpackage.aw;
import defpackage.bw;
import defpackage.cj2;
import defpackage.cl4;
import defpackage.cw;
import defpackage.dw;
import defpackage.ej2;
import defpackage.ew;
import defpackage.fw;
import defpackage.fy1;
import defpackage.gw;
import defpackage.hw;
import defpackage.iw;
import defpackage.jw;
import defpackage.kw;
import defpackage.lq3;
import defpackage.lw;
import defpackage.m42;
import defpackage.nw3;
import defpackage.oo;
import defpackage.p11;
import defpackage.pw3;
import defpackage.r05;
import defpackage.rw;
import defpackage.xv;
import defpackage.yo3;
import defpackage.yv;
import defpackage.zo3;
import defpackage.zv;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.R.color;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.string;
import net.bitdynamic.bitdynamicapp.db.dao.InterpretationDao;
import net.bitdynamic.bitdynamicapp.model.InterpretationModel;
import net.bitdynamic.bitdynamicapp.model.PackageUsageModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CallInitActivity extends oo {
    public LinearLayout F;
    public LinearLayout G;
    public LinearLayout H;
    public LinearLayout I;
    public TextView J;
    public TextView K;
    public RelativeLayout L;
    public WebView M;
    public RecyclerView N;
    public rw O;
    public cj2 P;
    public cj2 Q;
    public d3 R;
    public Timer S;
    public TimerTask T;
    public InterpretationModel Y;
    public InterpretationDao Z;
    public a e0;
    public int U = 0;
    public int V = 0;
    public boolean W = false;
    public nw3 X = new nw3();
    public final PackageUsageModel c0 = new PackageUsageModel();
    public int d0 = 0;
    public boolean f0 = false;
    public Handler g0 = new Handler();
    public Runnable h0 = new CallInitActivity$c(this);

    private /* synthetic */ void A1(View view) {
        this.W = !this.W;
        T1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void B1(View view) {
        finish();
    }

    private /* synthetic */ void C1(View view) {
        S1(true);
    }

    private /* synthetic */ void D1(View view) {
        S1(false);
    }

    private /* synthetic */ void E1(View view) {
        p1("audio");
    }

    private /* synthetic */ void F1(View view) {
        p1("video");
    }

    public static /* synthetic */ void J0(CallInitActivity callInitActivity, v2 v2Var) {
        callInitActivity.I1(v2Var);
    }

    public static /* synthetic */ void K0(a aVar, View view) {
        aVar.dismiss();
    }

    public static /* synthetic */ void L0(CallInitActivity callInitActivity, View view) {
        callInitActivity.C1(view);
    }

    private void L1() {
        this.R = V(new c3(), new xv(this));
    }

    public static /* synthetic */ void M0(CallInitActivity callInitActivity) {
        callInitActivity.J1();
    }

    public static /* synthetic */ void N0(CallInitActivity callInitActivity) {
        callInitActivity.y1();
    }

    public static /* synthetic */ void O0(CallInitActivity callInitActivity, View view) {
        callInitActivity.F1(view);
    }

    public static /* synthetic */ void P0(CallInitActivity callInitActivity, View view) {
        callInitActivity.z1(view);
    }

    public static /* synthetic */ void Q0(CallInitActivity callInitActivity, View view) {
        callInitActivity.B1(view);
    }

    public static /* synthetic */ void R0(CallInitActivity callInitActivity, View view) {
        callInitActivity.A1(view);
    }

    public static /* synthetic */ void S0(CallInitActivity callInitActivity, View view) {
        callInitActivity.E1(view);
    }

    public static /* synthetic */ void T0(a aVar, View view) {
        aVar.dismiss();
    }

    public static /* synthetic */ void U0(CallInitActivity callInitActivity, View view) {
        callInitActivity.D1(view);
    }

    private void U1() {
        this.g0.post(this.h0);
        this.S = new Timer();
        CallInitActivity$b callInitActivity.b = new CallInitActivity$b(this);
        this.T = callInitActivity.b;
        this.S.schedule(callInitActivity.b, 0L, 1000L);
    }

    public static /* synthetic */ void V0(CallInitActivity callInitActivity, View view) {
        callInitActivity.H1(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void V1() {
        this.g0.removeCallbacks(this.h0);
        w1();
        Timer timer = this.S;
        if (timer != null) {
            timer.cancel();
            this.T.cancel();
            this.S = null;
            this.T = null;
        }
        cl4.y(this, false);
        WebView webView = this.M;
        if (webView != null) {
            this.f0 = false;
            webView.post(new lw(this));
        }
    }

    public static /* synthetic */ void W0(CallInitActivity callInitActivity, List list) {
        callInitActivity.x1(list);
    }

    public static /* synthetic */ void X0(CallInitActivity callInitActivity) {
        callInitActivity.G1();
    }

    public static /* bridge */ /* synthetic */ int Y0(CallInitActivity callInitActivity) {
        return callInitActivity.d0;
    }

    public static /* bridge */ /* synthetic */ InterpretationDao Z0(CallInitActivity callInitActivity) {
        return callInitActivity.Z;
    }

    public static /* bridge */ /* synthetic */ int a1(CallInitActivity callInitActivity) {
        return callInitActivity.U;
    }

    public static /* bridge */ /* synthetic */ boolean b1(CallInitActivity callInitActivity) {
        return callInitActivity.f0;
    }

    public static /* bridge */ /* synthetic */ a c1(CallInitActivity callInitActivity) {
        return callInitActivity.e0;
    }

    public static /* bridge */ /* synthetic */ PackageUsageModel d1(CallInitActivity callInitActivity) {
        return callInitActivity.c0;
    }

    public static /* bridge */ /* synthetic */ nw3 e1(CallInitActivity callInitActivity) {
        return callInitActivity.X;
    }

    public static /* bridge */ /* synthetic */ int f1(CallInitActivity callInitActivity) {
        return callInitActivity.V;
    }

    public static /* bridge */ /* synthetic */ void g1(CallInitActivity callInitActivity, boolean z) {
        callInitActivity.f0 = z;
    }

    public static /* bridge */ /* synthetic */ void h1(CallInitActivity callInitActivity, a aVar) {
        callInitActivity.e0 = aVar;
    }

    public static /* bridge */ /* synthetic */ void i1(CallInitActivity callInitActivity, int i) {
        callInitActivity.V = i;
    }

    public static /* bridge */ /* synthetic */ void j1(CallInitActivity callInitActivity) {
        callInitActivity.s1();
    }

    public static /* bridge */ /* synthetic */ void k1(CallInitActivity callInitActivity) {
        callInitActivity.N1();
    }

    public static /* bridge */ /* synthetic */ void l1(CallInitActivity callInitActivity, int i) {
        callInitActivity.P1(i);
    }

    public static /* bridge */ /* synthetic */ void m1(CallInitActivity callInitActivity, boolean z) {
        callInitActivity.Q1(z);
    }

    public static /* bridge */ /* synthetic */ void n1(CallInitActivity callInitActivity) {
        callInitActivity.U1();
    }

    public static /* bridge */ /* synthetic */ void o1(CallInitActivity callInitActivity) {
        callInitActivity.V1();
    }

    private void s1() {
        new Thread(new dw(this)).start();
    }

    private void t1() {
        PackageUsageModel packageUsageModelC;
        try {
            if (this.d0 == 1) {
                packageUsageModelC = zo3.e();
                this.c0.setServiceType(yo3.f);
            } else {
                packageUsageModelC = zo3.c();
                this.c0.setServiceType(yo3.e);
            }
            if (packageUsageModelC == null || packageUsageModelC.getUsedTranslateDuration() <= 0) {
                return;
            }
            new m42().P(packageUsageModelC);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void u1() {
        this.N = findViewById(R.id.A5);
        this.N.setLayoutManager(new LinearLayoutManager(this));
        rw rwVar = new rw(this);
        this.O = rwVar;
        this.N.setAdapter(rwVar);
        this.O.E(new CallInitActivity$a(this));
    }

    private void v1() {
        this.Q = ej2.f();
        this.P = ej2.d();
        findViewById(R.id.S0).setOnClickListener(new ew(this));
        findViewById(R.id.l1).setOnClickListener(new fw(this));
        this.F = (LinearLayout) findViewById(R.id.h4);
        this.G = (LinearLayout) findViewById(R.id.U4);
        this.J = (TextView) findViewById(R.id.i8);
        this.K = (TextView) findViewById(R.id.V8);
        this.J.setText(this.P.getName());
        this.K.setText(this.Q.getName());
        this.I = (LinearLayout) findViewById(R.id.f4);
        this.H = (LinearLayout) findViewById(R.id.B3);
        this.M = (WebView) findViewById(R.id.H9);
        this.L = (RelativeLayout) findViewById(R.id.J5);
        Q1(true);
        findViewById(R.id.T0).setOnClickListener(new gw(this));
        this.G.setOnClickListener(new hw(this));
        this.F.setOnClickListener(new iw(this));
        findViewById(R.id.B2).setOnClickListener(new jw(this));
        findViewById(R.id.A2).setOnClickListener(new kw(this));
        O1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void z1(View view) {
        finish();
    }

    public final /* synthetic */ void G1() {
        try {
            this.Z.insert(this.Y);
            this.Y = null;
            s1();
        } catch (Exception e) {
            e.toString();
            e.printStackTrace();
        }
        int i = this.V;
        if (i > 0) {
            try {
                PackageUsageModel packageUsageModel = this.c0;
                if (packageUsageModel != null) {
                    packageUsageModel.setUsedTranslateDuration(this.U + i);
                    new m42().P(this.c0);
                } else {
                    new m42().N(this.V, 0, 0);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final /* synthetic */ void H1(View view) {
        a aVar = this.e0;
        if (aVar != null) {
            aVar.dismiss();
            this.e0 = null;
        }
    }

    public final /* synthetic */ void I1(v2 v2Var) {
        Intent intentA;
        cj2 cj2Var;
        if (v2Var.b() != -1 || (intentA = v2Var.a()) == null || (cj2Var = (cj2) intentA.getSerializableExtra("language")) == null) {
            return;
        }
        if (intentA.getBooleanExtra("side", true)) {
            this.Q = cj2Var;
            this.K.setText(cj2Var.getName());
            ej2.Y(cj2Var);
        } else {
            this.P = cj2Var;
            this.J.setText(cj2Var.getName());
            ej2.W(cj2Var);
        }
    }

    public final /* synthetic */ void J1() {
        this.M.loadUrl("about:blank");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K1(String str) {
        try {
            if (this.X.j() - this.X.m() < 0) {
                r05.f(this, getString(R.string.G2));
                return;
            }
            M1(str);
            this.f0 = false;
            this.M.loadUrl(str);
            if (this.e0 == null) {
                a aVarF = p11.f(this, new yv(this));
                this.e0 = aVarF;
                aVarF.show();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void M1(String str) {
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.removeAllCookies(null);
        cookieManager.setCookie(str, "token=" + pw3.c());
        cookieManager.setCookie(str, "originCode=" + this.P.getSpeechCode());
        cookieManager.setCookie(str, "targetCode=" + this.Q.getSpeechCode());
        cookieManager.setCookie(str, "theme=".concat(A0() ? "dark" : "light"));
        cookieManager.setCookie(str, "safeAreaTop=" + ((int) (r1() / getResources().getDisplayMetrics().density)));
        cookieManager.flush();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N1() {
        View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O1() {
        WebSettings settings = this.M.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowContentAccess(true);
        settings.setAllowFileAccess(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setMixedContentMode(2);
        if (Build.VERSION.SDK_INT >= 33) {
            settings.setAlgorithmicDarkeningAllowed(true);
        }
        settings.setForceDark(1);
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(this.M, true);
        this.M.setWebViewClient(new CallInitActivity$e(this, null));
        this.M.setWebChromeClient(new CallInitActivity$d(this, null));
        this.M.addJavascriptInterface(new CallInitActivity$f(this, this), "AndroidInterface");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P1(int i) {
        String str;
        String str2 = getString(R.string.m2) + "\n" + getString(R.string.P1);
        if (i == 0) {
            str = "" + getString(R.string.l2);
        } else if (i == 1) {
            str = "" + getString(R.string.j2);
        } else if (i == 2) {
            str = "" + getString(R.string.k2);
        } else if (i != 3) {
            str = "" + getString(R.string.i2);
        } else {
            str = "" + getString(R.string.n2);
        }
        SpannableString spannableString = new SpannableString(str2.concat(str));
        spannableString.setSpan(new ForegroundColorSpan(getColor(R.color.f)), str2.length(), spannableString.length(), 33);
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.k0, (ViewGroup) null);
        a aVarD = p11.d(this, viewInflate);
        ((TextView) viewInflate.findViewById(R.id.e7)).setVisibility(8);
        TextView textView = (TextView) viewInflate.findViewById(R.id.a7);
        textView.setVisibility(0);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.Y6);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.Z6);
        textView3.setTextColor(getColor(R.color.o));
        textView.setText(spannableString);
        textView3.setText(getString(R.string.r));
        textView3.setOnClickListener(new bw(aVarD));
        textView2.setOnClickListener(new cw(aVarD));
        aVarD.show();
    }

    public final void Q1(boolean z) {
        if (!z) {
            this.H.setVisibility(8);
            this.L.setVisibility(0);
        } else {
            F0();
            this.H.setVisibility(0);
            this.L.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R1(String str) {
        this.d0 = "video".equals(str) ? 1 : 0;
        if (cl4.w(this)) {
            this.M.clearCache(true);
            this.M.clearHistory();
            this.M.clearFormData();
            if (Objects.equals(m42.V, "https://dev.console.bitdynamic.net/prod-api/")) {
                K1("https://dev.console.bitdynamic.net/" + str);
            } else if (Objects.equals(m42.V, "https://test.console.bitdynamic.net/prod-api/")) {
                K1("https://test.call.bitdynamic.net/" + str);
            } else {
                K1("https://call.bitdynamic.net/" + str);
            }
            if (this.Y == null) {
                InterpretationModel interpretationModel = new InterpretationModel();
                this.Y = interpretationModel;
                interpretationModel.setOriginLanguage(this.P.getName());
                this.Y.setTranslateLanguage(this.Q.getName());
                this.Y.setRecordTime(new Date().getTime());
                this.Y.setLocation(fy1.k);
                this.Y.setOriginText("call_1");
                this.Y.setTranslateText(str.equals("audio") ? "1" : "2");
            }
            PackageUsageModel packageUsageModel = this.c0;
            if (packageUsageModel != null) {
                packageUsageModel.setSourceLanguage(this.P.getTranslateCode());
                this.c0.setTargetLanguage(this.Q.getTranslateCode());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S1(boolean z) {
        Intent intent = new Intent((Context) this, (Class<?>) LanguageActivity.class);
        intent.putExtra("side", z);
        this.R.a(intent);
    }

    public final void T1() {
        cj2 cj2Var = this.P;
        cj2 cj2Var2 = this.Q;
        this.P = cj2Var2;
        this.Q = cj2Var;
        ej2.W(cj2Var2);
        ej2.Y(this.Q);
        this.J.setText(this.P.getName());
        this.K.setText(this.Q.getName());
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.l);
        v1();
        u1();
        L1();
        this.Z = MyApplication.e.interpretationDao();
        s1();
        t1();
    }

    @Override // defpackage.oo
    public void onDestroy() {
        WebView webView = this.M;
        if (webView != null) {
            webView.destroy();
            this.M = null;
        }
        V1();
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super/*bt1*/.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 2005) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                lq3.g(true);
                return;
            } else {
                R1("audio");
                return;
            }
        }
        if (i == 2010) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                String str = strArr[i2];
                if (str == "android.permission.CAMERA") {
                    if (i2 >= iArr.length || iArr[i2] == 0) {
                        lq3.i(true);
                    }
                } else if (str == "android.permission.RECORD_AUDIO" && (i2 >= iArr.length || iArr[i2] != 0)) {
                    lq3.g(true);
                }
            }
            if (ar3.s(this)) {
                R1("video");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p1(String str) {
        if ("audio".equals(str)) {
            if (!ar3.o(this)) {
                ar3.x(this);
                return;
            }
        } else if (!ar3.s(this)) {
            ar3.F(this);
            return;
        }
        cl4.y(this, true);
        R1(str);
    }

    public int q1() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int r1() {
        DisplayCutout displayCutout;
        WindowInsets rootWindowInsets = getWindow().getDecorView().getRootWindowInsets();
        int safeInsetTop = (rootWindowInsets == null || (displayCutout = rootWindowInsets.getDisplayCutout()) == null) ? 0 : displayCutout.getSafeInsetTop();
        return safeInsetTop == 0 ? q1() : safeInsetTop;
    }

    public final void w1() {
        int i;
        InterpretationModel interpretationModel = this.Y;
        if (interpretationModel == null || (i = this.V) <= 0) {
            return;
        }
        interpretationModel.setDuration(i);
        new Thread(new aw(this)).start();
    }

    public final /* synthetic */ void x1(List list) {
        if (list == null || list.size() <= 0) {
            this.N.setVisibility(8);
            this.I.setVisibility(0);
        } else {
            this.I.setVisibility(8);
            this.N.setVisibility(0);
            this.O.B(list);
            this.O.l();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void y1() {
        try {
            runOnUiThread(new zv(this, this.Z.getCallList()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
