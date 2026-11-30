package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.Handler;
import android.text.InputFilter;
import android.text.InputFilter.LengthFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.a;
import com.tencent.bugly.crashreport.CrashReport;
import defpackage.a95;
import defpackage.do2;
import defpackage.eo2;
import defpackage.fo2;
import defpackage.fy1;
import defpackage.g85;
import defpackage.gj2;
import defpackage.go2;
import defpackage.ho2;
import defpackage.ik4;
import defpackage.ik4.b;
import defpackage.io2;
import defpackage.jo2;
import defpackage.ko2;
import defpackage.lo2;
import defpackage.m42;
import defpackage.mo2;
import defpackage.nd2;
import defpackage.no2;
import defpackage.nw3;
import defpackage.oo;
import defpackage.oo2;
import defpackage.or2;
import defpackage.p11;
import defpackage.po2;
import defpackage.pw3;
import defpackage.qo2;
import defpackage.r05;
import defpackage.ro2;
import defpackage.so2;
import defpackage.xg4;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import net.bitdynamic.bitdynamicapp.R.color;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.mipmap;
import net.bitdynamic.bitdynamicapp.R.string;
import net.bitdynamic.bitdynamicapp.component.CustomSwitch;
import okhttp3.Callback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class LoginActivity extends oo {
    public CustomSwitch F;
    public EditText G;
    public EditText H;
    public TextView I;
    public TextView J;
    public TextView K;
    public TextView L;
    public TextView M;
    public ImageView N;
    public ImageView O;
    public LinearLayout P;
    public m42 S;
    public Timer T;
    public TimerTask U;
    public TextView Y;
    public boolean Q = true;
    public boolean R = true;
    public int V = 60;
    public final Handler W = new Handler();
    public String X = "86";
    public final Callback Z = new LoginActivity$c(this);

    private /* synthetic */ void A1(View view) {
        I1();
    }

    public static /* synthetic */ void J0(LoginActivity loginActivity, a aVar, View view) {
        loginActivity.D1(aVar, view);
    }

    public static /* synthetic */ void K0(LoginActivity loginActivity, View view) {
        loginActivity.B1(view);
    }

    public static /* synthetic */ void L0(LoginActivity loginActivity, View view) {
        loginActivity.v1(view);
    }

    public static /* synthetic */ void M0(LoginActivity loginActivity, View view) {
        loginActivity.w1(view);
    }

    private void M1() {
        this.V = 60;
        this.T = new Timer();
        LoginActivity$g loginActivity.g = new LoginActivity$g(this);
        this.U = loginActivity.g;
        this.T.schedule(loginActivity.g, 0L, 1000L);
    }

    public static /* synthetic */ void N0(LoginActivity loginActivity, View view) {
        loginActivity.r1(view);
    }

    public static /* synthetic */ void O0(LoginActivity loginActivity, View view) {
        loginActivity.u1(view);
    }

    private void O1() {
        Timer timer = this.T;
        if (timer != null) {
            timer.cancel();
            this.U.cancel();
            this.T = null;
            this.U = null;
        }
    }

    public static /* synthetic */ void P0(LoginActivity loginActivity, View view) {
        loginActivity.x1(view);
    }

    public static /* synthetic */ void Q0(LoginActivity loginActivity, View view) {
        loginActivity.s1(view);
    }

    public static /* synthetic */ void R0(LoginActivity loginActivity, View view) {
        loginActivity.q1(view);
    }

    public static /* synthetic */ void S0(a aVar, View view) {
        aVar.dismiss();
        System.exit(0);
    }

    public static /* synthetic */ void T0(LoginActivity loginActivity, View view) {
        loginActivity.C1(view);
    }

    public static /* synthetic */ void U0(LoginActivity loginActivity, View view) {
        loginActivity.z1(view);
    }

    public static /* synthetic */ void V0(a aVar) {
        if (aVar == null || !aVar.isShowing()) {
            return;
        }
        aVar.dismiss();
    }

    public static /* synthetic */ void W0(LoginActivity loginActivity, View view) {
        loginActivity.A1(view);
    }

    public static /* synthetic */ void X0(LoginActivity loginActivity, String str) {
        loginActivity.t1(str);
    }

    public static /* synthetic */ void Y0(LoginActivity loginActivity) {
        loginActivity.y1();
    }

    public static /* bridge */ /* synthetic */ int Z0(LoginActivity loginActivity) {
        return loginActivity.V;
    }

    public static /* bridge */ /* synthetic */ CustomSwitch a1(LoginActivity loginActivity) {
        return loginActivity.F;
    }

    public static /* bridge */ /* synthetic */ EditText b1(LoginActivity loginActivity) {
        return loginActivity.G;
    }

    public static /* bridge */ /* synthetic */ EditText c1(LoginActivity loginActivity) {
        return loginActivity.H;
    }

    public static /* bridge */ /* synthetic */ boolean d1(LoginActivity loginActivity) {
        return loginActivity.Q;
    }

    public static /* bridge */ /* synthetic */ TextView e1(LoginActivity loginActivity) {
        return loginActivity.Y;
    }

    public static /* bridge */ /* synthetic */ TextView f1(LoginActivity loginActivity) {
        return loginActivity.K;
    }

    public static /* bridge */ /* synthetic */ void g1(LoginActivity loginActivity, int i) {
        loginActivity.V = i;
    }

    public static /* bridge */ /* synthetic */ void h1(LoginActivity loginActivity, boolean z) {
        loginActivity.m1(z);
    }

    public static /* bridge */ /* synthetic */ void i1(LoginActivity loginActivity, a aVar) {
        loginActivity.F1(aVar);
    }

    public static /* bridge */ /* synthetic */ void j1(LoginActivity loginActivity, a aVar) {
        loginActivity.G1(aVar);
    }

    public static /* bridge */ /* synthetic */ void k1(LoginActivity loginActivity) {
        loginActivity.O1();
    }

    private void p1() {
        this.N = (ImageView) findViewById(R.id.A1);
        boolean zF = pw3.f();
        this.R = zF;
        this.N.setImageResource(zF ? R.mipmap.j : R.mipmap.k);
        this.N.setOnClickListener(new no2(this));
        this.F = (CustomSwitch) findViewById(R.id.d);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.w4);
        this.P = linearLayout;
        linearLayout.setOnClickListener(new oo2(this));
        this.O = (ImageView) findViewById(R.id.u1);
        this.M = (TextView) findViewById(R.id.m8);
        EditText editText = (EditText) findViewById(R.id.w);
        this.G = editText;
        editText.addTextChangedListener(new LoginActivity$a(this));
        EditText editText2 = (EditText) findViewById(R.id.y);
        this.H = editText2;
        editText2.addTextChangedListener(new LoginActivity$b(this));
        this.I = (TextView) findViewById(R.id.j5);
        m1(false);
        this.J = (TextView) findViewById(R.id.F6);
        this.K = (TextView) findViewById(R.id.Y5);
        Locale localeA = gj2.a();
        Locale locale = Locale.SIMPLIFIED_CHINESE;
        this.Q = localeA != locale;
        this.X = gj2.a() != locale ? "1" : "86";
        this.M.setText(or2.ANY_NON_NULL_MARKER + this.X);
        n1();
        this.I.setOnClickListener(new po2(this));
        this.J.setOnClickListener(new qo2(this));
        this.K.setOnClickListener(new ro2(this));
        o1();
        this.M.setOnClickListener(new so2(this));
        xg4.f().i().h(this, new eo2(this));
        TextView textView = (TextView) findViewById(R.id.D6);
        this.Y = textView;
        textView.setVisibility(8);
        this.Y.setOnClickListener(new fo2(this));
    }

    private /* synthetic */ void s1(View view) {
        J1();
    }

    private /* synthetic */ void u1(View view) {
        H1();
    }

    private /* synthetic */ void v1(View view) {
        l1(!this.R);
    }

    private /* synthetic */ void w1(View view) {
        CustomSwitch customSwitch = this.F;
        customSwitch.setChecked(!customSwitch.d());
    }

    private /* synthetic */ void x1(View view) {
        E1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void z1(View view) {
        this.Q = !this.Q;
        O1();
        runOnUiThread(new go2(this));
        n1();
    }

    public final /* synthetic */ void B1(View view) {
        N1();
    }

    public final /* synthetic */ void C1(View view) {
        L1();
    }

    public final /* synthetic */ void D1(a aVar, View view) {
        aVar.dismiss();
        pw3.R(false);
        P1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType.UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void E1() {
        if (fy1.h) {
            startActivity(new Intent((Context) this, (Class<?>) MainActivity.class));
            return;
        }
        String strTrim = this.G.getText().toString().replaceAll(" ", "").trim();
        String strTrim2 = this.H.getText().toString().trim();
        if (strTrim.isEmpty()) {
            r05.g(getString(this.Q ? R.string.v0 : R.string.w0));
            return;
        }
        if (strTrim2.isEmpty()) {
            r05.g(getString(R.string.x0));
            return;
        }
        if (this.R) {
            boolean z = this.Q;
            a aVarE = p11.e(this);
            aVarE.show();
            this.W.postDelayed(new ho2(aVarE), 10000L);
            this.S.d(this.Q ? null : this.X, strTrim, z ? 1 : 0, strTrim2, new LoginActivity$d(this, aVarE));
            return;
        }
        H0(getString(R.string.L1) + getString(R.string.M2) + getString(R.string.k) + getString(R.string.N1));
    }

    public final void F1(a aVar) {
        if (new nw3().d().equals("")) {
            new m42().C(new LoginActivity$e(this, aVar));
        } else {
            G1(aVar);
        }
    }

    public final void G1(a aVar) {
        this.S.u(new LoginActivity$f(this, aVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H1() {
        if (!this.Q) {
            r05.g(getString(R.string.L0));
            return;
        }
        String strTrim = this.G.getText().toString().replaceAll(" ", "").trim();
        if (strTrim.isEmpty()) {
            r05.g(getString(R.string.v0));
            return;
        }
        if (this.Q && !g85.p(strTrim)) {
            r05.g(getString(R.string.B0));
            this.G.setText("");
            return;
        }
        if (this.R) {
            M1();
            this.K.setEnabled(false);
            this.Y.setVisibility(8);
            this.H.setText("");
            this.S.L(strTrim, this.Z);
            return;
        }
        H0(getString(R.string.L1) + getString(R.string.M2) + getString(R.string.k) + getString(R.string.N1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType.UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void I1() {
        String strTrim = this.G.getText().toString().replaceAll(" ", "").trim();
        boolean zIsEmpty = strTrim.isEmpty();
        boolean z = this.Q;
        if (zIsEmpty) {
            r05.g(getString(z ? R.string.v0 : R.string.w0));
            return;
        }
        if (z) {
            if (!g85.p(strTrim)) {
                r05.g(getString(R.string.B0));
                this.G.setText("");
                return;
            }
        } else if ("86".equals(this.X) && strTrim.length() != 11) {
            r05.g(getString(R.string.C0));
            this.G.setText("");
            return;
        } else if ("1".equals(this.X) && strTrim.length() != 10) {
            r05.g(getString(R.string.C0));
            this.G.setText("");
            return;
        }
        if (!this.R) {
            H0(getString(R.string.L1) + getString(R.string.M2) + getString(R.string.k) + getString(R.string.N1));
            return;
        }
        M1();
        this.K.setEnabled(false);
        this.Y.setVisibility(8);
        boolean z2 = this.Q;
        this.H.setText("");
        this.S.M(this.Q ? null : this.X, strTrim, z2 ? 1 : 0, this.Z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J1() {
        startActivity(new Intent((Context) this, (Class<?>) PhoneProfixSelectActivity.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K1() {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.k0, (ViewGroup) null);
        a aVarD = p11.d(this, viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(R.id.e7);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.a7);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.Y6);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.Z6);
        textView.setVisibility(8);
        textView2.setVisibility(0);
        textView4.setText(getString(R.string.h));
        textView4.setTextColor(getColor(R.color.j));
        textView3.setText(getString(R.string.T1));
        String str = getString(R.string.L1) + getString(R.string.M2) + getString(R.string.k) + getString(R.string.N1) + getString(R.string.M1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ik4.b(getString(R.string.M2), getColor(R.color.o), new do2(this)));
        arrayList.add(new ik4.b(getString(R.string.N1), getColor(R.color.o), new ko2(this)));
        ik4.a(textView2, str, arrayList);
        textView4.setOnClickListener(new lo2(this, aVarD));
        textView3.setOnClickListener(new mo2(aVarD));
        aVarD.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L1() {
        String str = gj2.a().toLanguageTag().startsWith("zh") ? "https://bitdynamic.ai/privacy.html " : "https://bitdynamic.ai/privacy-en.html";
        Intent intent = new Intent((Context) this, (Class<?>) WebViewActivity.class);
        intent.putExtra("webViewUrl", str);
        intent.putExtra("webViewTitle", getString(R.string.N1));
        startActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N1() {
        String str = gj2.a().toLanguageTag().startsWith("zh") ? "https://bitdynamic.ai/terms.html" : "https://bitdynamic.ai/terms-en.html";
        Intent intent = new Intent((Context) this, (Class<?>) WebViewActivity.class);
        intent.putExtra("webViewUrl", str);
        intent.putExtra("webViewTitle", getString(R.string.M2));
        startActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P1() {
        new a95().l(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l1(boolean z) {
        this.R = z;
        pw3.E(z);
        this.N.setImageResource(this.R ? R.mipmap.j : R.mipmap.k);
        if (this.R) {
            new nd2().c(this);
            m55.a(this);
            CrashReport.initCrashReport(getApplicationContext(), "6b3388e6ad", false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m1(boolean z) {
        TextView textView = this.I;
        if (z) {
            textView.setEnabled(true);
            this.I.setBackgroundTintList(null);
        } else {
            textView.setEnabled(false);
            this.I.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.h)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n1() {
        boolean z = this.Q;
        ImageView imageView = this.O;
        if (z) {
            imageView.setImageResource(R.mipmap.a);
            this.M.setVisibility(8);
            this.G.setHint(getString(R.string.v0));
            this.G.setText("");
            this.G.setFilters(new InputFilter[0]);
            this.G.setInputType(208);
            this.J.setText(R.string.M0);
            return;
        }
        imageView.setImageResource(R.mipmap.b);
        this.M.setVisibility(0);
        this.G.setHint(getString(R.string.w0));
        this.G.setFilters(new InputFilter[]{new InputFilter.LengthFilter(13)});
        this.G.setInputType(2);
        this.G.setRawInputType(2);
        this.G.setText("");
        this.J.setText(R.string.L0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o1() {
        this.L = (TextView) findViewById(R.id.m9);
        String str = getString(R.string.K0) + getString(R.string.M2) + getString(R.string.k) + getString(R.string.N1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ik4.b(getString(R.string.M2), getColor(R.color.o), new io2(this)));
        arrayList.add(new ik4.b(getString(R.string.N1), getColor(R.color.o), new jo2(this)));
        ik4.a(this.L, str, arrayList);
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        F0();
        setContentView(R.layout.D);
        p1();
        this.S = new m42();
        if (pw3.r()) {
            K1();
        } else {
            P1();
        }
    }

    public final /* synthetic */ void q1(View view) {
        N1();
    }

    public final /* synthetic */ void r1(View view) {
        L1();
    }

    public final /* synthetic */ void t1(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.X = str;
        this.M.setText(or2.ANY_NON_NULL_MARKER + str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void y1() {
        this.K.setText(getString(R.string.e2));
        this.K.setEnabled(true);
        this.Y.setVisibility(8);
    }
}
