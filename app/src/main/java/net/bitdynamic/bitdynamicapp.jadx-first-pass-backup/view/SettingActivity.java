package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.a;
import com.bluetrum.devicemanager.common.DeviceInfoRepository;
import defpackage.ag4;
import defpackage.bg4;
import defpackage.cg4;
import defpackage.dg4;
import defpackage.eg4;
import defpackage.fg4;
import defpackage.fy1;
import defpackage.gg4;
import defpackage.gj2;
import defpackage.hg4;
import defpackage.ig4;
import defpackage.jg4;
import defpackage.kg4;
import defpackage.m42;
import defpackage.nw3;
import defpackage.oo;
import defpackage.p11;
import defpackage.pw3;
import defpackage.xg4;
import defpackage.yf4;
import defpackage.zf4;
import java.util.Locale;
import net.bitdynamic.bitdynamicapp.R.color;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SettingActivity extends oo {
    public ImageView F;
    public TextView G;
    public LinearLayout H;
    public LinearLayout I;
    public LinearLayout J;
    public LinearLayout K;
    public TextView L;
    public final Handler M = new Handler(Looper.getMainLooper());
    public int N = 5;
    public boolean O = false;
    public a P;

    public static /* synthetic */ void J0(SettingActivity settingActivity, a aVar, View view) {
        settingActivity.j1(aVar, view);
    }

    public static /* synthetic */ void K0() {
        DeviceInfoRepository.getInstance().reset();
        xg4.f().A(null);
        xg4.f().B(null);
    }

    public static /* synthetic */ void L0(SettingActivity settingActivity, View view) {
        settingActivity.d1(view);
    }

    public static /* synthetic */ void M0(SettingActivity settingActivity, a aVar, View view) {
        settingActivity.c1(aVar, view);
    }

    public static /* synthetic */ void N0(SettingActivity settingActivity, View view) {
        settingActivity.e1(view);
    }

    public static /* synthetic */ void O0(SettingActivity settingActivity, View view) {
        settingActivity.i1(view);
    }

    public static /* synthetic */ void P0(a aVar, View view) {
        aVar.dismiss();
    }

    public static /* synthetic */ void Q0(SettingActivity settingActivity, View view) {
        settingActivity.k1(view);
    }

    public static /* synthetic */ void R0(SettingActivity settingActivity, a aVar, View view) {
        settingActivity.b1(aVar, view);
    }

    public static /* synthetic */ void S0(SettingActivity settingActivity, View view) {
        settingActivity.h1(view);
    }

    public static /* synthetic */ void T0(SettingActivity settingActivity, View view) {
        settingActivity.f1(view);
    }

    public static /* synthetic */ void U0(SettingActivity settingActivity, View view) {
        settingActivity.g1(view);
    }

    public static /* synthetic */ void V0(SettingActivity settingActivity) {
        settingActivity.l1();
    }

    public static /* bridge */ /* synthetic */ void W0(SettingActivity settingActivity) {
        settingActivity.Z0();
    }

    private void Z0() {
        a aVar = this.P;
        if (aVar == null || !aVar.isShowing()) {
            return;
        }
        this.P.dismiss();
        this.P = null;
    }

    private void a1() {
        this.F = (ImageView) findViewById(R.id.S0);
        this.G = (TextView) findViewById(R.id.m6);
        this.I = (LinearLayout) findViewById(R.id.o4);
        this.J = (LinearLayout) findViewById(R.id.d5);
        this.H = (LinearLayout) findViewById(R.id.W3);
        this.K = (LinearLayout) findViewById(R.id.u4);
        if (gj2.a() == Locale.SIMPLIFIED_CHINESE) {
            this.K.setVisibility(0);
            ((TextView) findViewById(R.id.D8)).setOnClickListener(new yf4(this));
        }
        this.F.setOnClickListener(new cg4(this));
        this.G.setOnClickListener(new dg4(this));
        this.H.setOnClickListener(new eg4(this));
        this.I.setOnClickListener(new fg4(this));
        this.J.setOnClickListener(new gg4(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void d1(View view) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://beian.miit.gov.cn"));
        intent.addFlags(268435456);
        startActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void e1(View view) {
        finish();
    }

    private /* synthetic */ void f1(View view) {
        X0();
    }

    private /* synthetic */ void g1(View view) {
        m1();
    }

    private /* synthetic */ void h1(View view) {
        r1();
    }

    private /* synthetic */ void i1(View view) {
        s1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void p1() {
        Z0();
        a aVarF = p11.f(this, new ag4(this));
        this.P = aVarF;
        aVarF.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void r1() {
        String str = gj2.a().toLanguageTag().startsWith("zh") ? "https://bitdynamic.ai/privacy.html " : "https://bitdynamic.ai/privacy-en.html";
        Intent intent = new Intent((Context) this, (Class<?>) WebViewActivity.class);
        intent.putExtra("webViewUrl", str);
        intent.putExtra("webViewTitle", getString(R.string.N1));
        startActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void s1() {
        String str = gj2.a().toLanguageTag().startsWith("zh") ? "https://bitdynamic.ai/terms.html" : "https://bitdynamic.ai/terms-en.html";
        Intent intent = new Intent((Context) this, (Class<?>) WebViewActivity.class);
        intent.putExtra("webViewUrl", str);
        intent.putExtra("webViewTitle", getString(R.string.M2));
        startActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X0() {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.k0, (ViewGroup) null);
        a aVarD = p11.d(this, viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(R.id.e7);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.a7);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.c7);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.Y6);
        this.L = (TextView) viewInflate.findViewById(R.id.Z6);
        textView.setText(getString(R.string.d));
        textView2.setVisibility(0);
        textView3.setVisibility(0);
        textView2.setText(getString(R.string.c));
        textView3.setText(getString(R.string.a));
        this.O = true;
        this.N = 5;
        q1();
        this.L.setOnClickListener(new jg4(this, aVarD));
        textView4.setOnClickListener(new kg4(this, aVarD));
        aVarD.show();
    }

    public final void Y0() {
        p1();
        new m42().j(new SettingActivity$b(this));
    }

    public final /* synthetic */ void b1(a aVar, View view) {
        aVar.dismiss();
        Y0();
    }

    public final /* synthetic */ void c1(a aVar, View view) {
        this.O = false;
        aVar.dismiss();
    }

    public final /* synthetic */ void j1(a aVar, View view) {
        aVar.dismiss();
        n1();
    }

    public final /* synthetic */ void k1(View view) {
        Z0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void l1() {
        int i = this.N - 1;
        this.N = i;
        if (i > 0) {
            q1();
            return;
        }
        this.O = false;
        this.L.setText(getString(R.string.b));
        this.L.setTextColor(getColor(R.color.f));
        this.L.setEnabled(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m1() {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.k0, (ViewGroup) null);
        a aVarD = p11.d(this, viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(R.id.e7);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.Y6);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.Z6);
        textView.setText(getString(R.string.O0));
        textView3.setText(getString(R.string.N0));
        textView3.setOnClickListener(new hg4(this, aVarD));
        textView2.setOnClickListener(new ig4(aVarD));
        aVarD.show();
    }

    public final void n1() {
        p1();
        new m42().x(new SettingActivity$a(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void o1() {
        new nw3().p();
        fy1.a = false;
        fy1.c = null;
        pw3.G(null);
        pw3.B(null);
        fy1.j = R.id.Q2;
        runOnUiThread(new bg4());
        Intent intent = new Intent((Context) this, (Class<?>) LoginActivity.class);
        intent.setFlags(268468224);
        startActivity(intent);
        finish();
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.P);
        a1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q1() {
        if (this.O) {
            this.L.setText(getString(R.string.b) + "(" + this.N + ")");
            this.L.setTextColor(getColor(R.color.v));
            this.L.setEnabled(false);
            this.M.postDelayed(new zf4(this), 1000L);
        }
    }
}
