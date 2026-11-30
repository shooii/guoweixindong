package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.R.color;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.bumptech.glide.a;
import defpackage.fy1;
import defpackage.gj2;
import defpackage.hl4;
import defpackage.il4;
import defpackage.jl4;
import defpackage.kl4;
import defpackage.ll4;
import defpackage.m42;
import defpackage.ml4;
import defpackage.nl4;
import defpackage.pw3;
import defpackage.r05;
import java.util.Date;
import java.util.Timer;
import net.bitdynamic.bitdynamicapp.BleServices;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SplashActivity extends db {
    public RelativeLayout D;
    public ImageView E;
    public TextView F;
    public Timer K;
    public Handler G = new Handler();
    public boolean H = false;
    public boolean I = false;
    public boolean J = false;
    public int L = 5;
    public boolean M = false;
    public int N = 0;
    public final m42 O = new m42();

    public static /* synthetic */ void A0(SplashActivity splashActivity) {
        splashActivity.a1();
    }

    public static /* synthetic */ void B0(SplashActivity splashActivity, SplashActivity$d splashActivity.d) {
        splashActivity.S0(splashActivity.d);
    }

    public static /* bridge */ /* synthetic */ int C0(SplashActivity splashActivity) {
        return splashActivity.L;
    }

    public static /* bridge */ /* synthetic */ Handler D0(SplashActivity splashActivity) {
        return splashActivity.G;
    }

    public static /* bridge */ /* synthetic */ RelativeLayout E0(SplashActivity splashActivity) {
        return splashActivity.D;
    }

    public static /* bridge */ /* synthetic */ boolean F0(SplashActivity splashActivity) {
        return splashActivity.I;
    }

    public static /* bridge */ /* synthetic */ TextView G0(SplashActivity splashActivity) {
        return splashActivity.F;
    }

    public static /* bridge */ /* synthetic */ void H0(SplashActivity splashActivity, int i) {
        splashActivity.L = i;
    }

    public static /* bridge */ /* synthetic */ void I0(SplashActivity splashActivity, boolean z) {
        splashActivity.H = z;
    }

    public static /* bridge */ /* synthetic */ void J0(SplashActivity splashActivity) {
        splashActivity.W0();
    }

    public static /* bridge */ /* synthetic */ void K0(SplashActivity splashActivity) {
        splashActivity.X0();
    }

    public static /* bridge */ /* synthetic */ void L0(SplashActivity splashActivity) {
        splashActivity.Y0();
    }

    private void O0() {
        fy1.v = pw3.s();
        if (!pw3.q()) {
            pw3.B(null);
        }
        this.D = (RelativeLayout) findViewById(R.id.b3);
        this.E = (ImageView) findViewById(R.id.b2);
        this.F = (TextView) findViewById(R.id.O8);
        try {
            JSONObject object = JSON.parseObject(fy1.v);
            if (object != null) {
                long longValue = object.getLongValue("advertisingBeginDate");
                long longValue2 = object.getLongValue("advertisingEndDate");
                long time = new Date().getTime();
                if (time >= longValue && time <= longValue2 && !TextUtils.isEmpty(object.getString("advertisingImage"))) {
                    String string = object.getString("adId");
                    String string2 = object.getString("advertisingImage");
                    if (TextUtils.isEmpty(string2)) {
                        return;
                    }
                    c1(string, string2);
                    String string3 = object.getString("advertisingLink");
                    String string4 = object.getString("linkType");
                    if (TextUtils.isEmpty(string3)) {
                        return;
                    }
                    this.D.setOnClickListener(new hl4(this, string, string4, string3));
                    return;
                }
            }
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
        b1();
    }

    private void d1() {
        Timer timer = new Timer();
        this.K = timer;
        timer.schedule(new SplashActivity$b(this), 0L, 1000L);
    }

    private void e1() {
        Timer timer = this.K;
        if (timer != null) {
            timer.cancel();
            this.K = null;
        }
    }

    public static /* synthetic */ void v0(SplashActivity splashActivity) {
        splashActivity.R0();
    }

    public static /* synthetic */ void w0(SplashActivity splashActivity, SplashActivity$d splashActivity.d) {
        splashActivity.T0(splashActivity.d);
    }

    public static /* synthetic */ void x0(SplashActivity splashActivity, View view) {
        splashActivity.U0(view);
    }

    public static /* synthetic */ void y0(SplashActivity splashActivity, String str, String str2) {
        splashActivity.P0(str, str2);
    }

    public static /* synthetic */ void z0(SplashActivity splashActivity, String str, String str2, String str3, View view) {
        splashActivity.Q0(str, str2, str3, view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M0(String str, String str2, String str3) {
        try {
            if (TextUtils.isEmpty(str3)) {
                W0();
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                this.O.b(str, 2);
            }
            if ("10".equals(str2)) {
                W0();
                try {
                    if (!str3.startsWith("http://") && !str3.startsWith("https://")) {
                        str3 = "http://".concat(str3);
                    }
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str3));
                    intent.setFlags(268435456);
                    startActivity(intent);
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (!"20".equals(str2)) {
                W0();
                return;
            }
            try {
                e1();
                String strC = pw3.c();
                this.J = false;
                if (strC == null) {
                    X0();
                    return;
                }
                this.J = true;
                Intent intent2 = new Intent((Context) this, (Class<?>) MainActivity.class);
                if ("20".equals(str3)) {
                    intent2.putExtra("extra_inner_action", "inner_action_warranty");
                }
                startActivity(intent2);
                return;
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
            e.printStackTrace();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void N0(String str, String str2) {
        runOnUiThread(new nl4(this, str, str2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void P0(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(getString(R.string.i0));
        sb.append(str2 == null ? "" : ": ".concat(str2));
        r05.g(sb.toString());
    }

    public final /* synthetic */ void Q0(String str, String str2, String str3, View view) {
        M0(str, str2, str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void R0() {
        startActivity(new Intent((Context) this, (Class<?>) LoginActivity.class));
    }

    public final /* synthetic */ void S0(SplashActivity$d splashActivity.d) {
        this.O.u(new SplashActivity$c(this, splashActivity.d));
    }

    public final /* synthetic */ void T0(SplashActivity$d splashActivity.d) {
        if (this.H) {
            Y0();
        } else {
            this.I = true;
            this.G.postDelayed(splashActivity.d, 4000L);
        }
    }

    public final /* synthetic */ void U0(View view) {
        W0();
    }

    public final void V0() {
        if (fy1.h) {
            X0();
            return;
        }
        this.I = false;
        this.H = false;
        this.J = false;
        if (pw3.c() == null) {
            this.G.postDelayed(new jl4(this), 1000L);
            return;
        }
        SplashActivity$d splashActivity.d = new SplashActivity$d(this, null);
        new Thread(new kl4(this, splashActivity.d)).start();
        this.G.postDelayed(new ll4(this, splashActivity.d), 1000L);
    }

    public final void W0() {
        try {
            e1();
            String strC = pw3.c();
            this.J = false;
            if (strC == null) {
                X0();
            } else {
                Y0();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X0() {
        if (this.J) {
            return;
        }
        this.J = true;
        startActivity(new Intent((Context) this, (Class<?>) LoginActivity.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y0() {
        if (this.J) {
            return;
        }
        this.J = true;
        startActivity(new Intent((Context) this, (Class<?>) MainActivity.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Z0(boolean z) {
        Window window = getWindow();
        bh5.b(window, false);
        ih5 ih5VarA = bh5.a(getWindow(), window.getDecorView());
        ih5VarA.b(z);
        ih5VarA.a(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a1() {
        if (this.M) {
            return;
        }
        try {
            startService(new Intent((Context) this, (Class<?>) BleServices.class));
            this.M = true;
        } catch (Exception e) {
            e.getMessage();
            int i = this.N;
            this.N = i + 1;
            if (i < 3) {
                this.G.postDelayed(new il4(this), 1000L);
            }
        }
    }

    public final void b1() {
        try {
            this.F.setVisibility(8);
            this.E.setVisibility(0);
            V0();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void c1(String str, String str2) {
        this.E.setVisibility(8);
        this.F.setVisibility(0);
        a.u(this).s(str2).v0(new SplashActivity$a(this));
        if (!TextUtils.isEmpty(str)) {
            this.O.b(str, 1);
        }
        this.F.setOnClickListener(new ml4(this));
        d1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        getWindow().setBackgroundDrawableResource(R.color.transparent);
        super/*bt1*/.onCreate(bundle);
        MyApplication.e(getApplicationContext());
        Z0(false);
        setContentView(R.layout.T);
        gj2.j(this);
        O0();
        new Intent((Context) this, (Class<?>) BleServices.class);
        a1();
    }

    public void onDestroy() {
        super.onDestroy();
        e1();
    }
}
