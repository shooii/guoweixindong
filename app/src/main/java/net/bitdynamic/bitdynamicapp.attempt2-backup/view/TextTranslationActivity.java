package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.a;
import defpackage.ay4;
import defpackage.by4;
import defpackage.cj2;
import defpackage.ej2;
import defpackage.fy1;
import defpackage.g85;
import defpackage.gh5$l;
import defpackage.l35;
import defpackage.oo;
import defpackage.p11;
import defpackage.qx4;
import defpackage.rx4;
import defpackage.sx4;
import defpackage.tx4;
import defpackage.ux4;
import defpackage.vx4;
import defpackage.wx4;
import defpackage.xx4;
import defpackage.yx4;
import defpackage.zx4;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.model.NodeInfoModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class TextTranslationActivity extends oo {
    public TextView F;
    public TextView G;
    public TextView H;
    public EditText I;
    public ImageView J;
    public ImageView K;
    public cj2 L;
    public cj2 M;
    public d3 N;
    public l35 O = null;
    public a P;

    public static /* synthetic */ void J0(TextTranslationActivity textTranslationActivity, View view) {
        textTranslationActivity.Z0(view);
    }

    public static /* synthetic */ void K0(TextTranslationActivity textTranslationActivity) {
        textTranslationActivity.W0();
    }

    public static /* synthetic */ void L0(TextTranslationActivity textTranslationActivity, String str) {
        textTranslationActivity.i1(str);
    }

    public static /* synthetic */ void M0(TextTranslationActivity textTranslationActivity, View view) {
        textTranslationActivity.d1(view);
    }

    public static /* synthetic */ boolean N0(TextTranslationActivity textTranslationActivity, TextView textView, int i, KeyEvent keyEvent) {
        return textTranslationActivity.f1(textView, i, keyEvent);
    }

    public static /* synthetic */ void O0(TextTranslationActivity textTranslationActivity, View view) {
        textTranslationActivity.c1(view);
    }

    public static /* synthetic */ void P0(TextTranslationActivity textTranslationActivity, String str) {
        textTranslationActivity.h1(str);
    }

    public static /* synthetic */ void Q0(TextTranslationActivity textTranslationActivity, View view) {
        textTranslationActivity.e1(view);
    }

    public static /* synthetic */ gh5 R0(View view, gh5 gh5Var) {
        s92 s92VarF = gh5Var.f(gh5$l.c());
        view.setPadding(s92VarF.a, s92VarF.b, s92VarF.c, s92VarF.d);
        return gh5Var;
    }

    public static /* synthetic */ void S0(TextTranslationActivity textTranslationActivity, v2 v2Var) {
        textTranslationActivity.g1(v2Var);
    }

    public static /* synthetic */ void T0(TextTranslationActivity textTranslationActivity, View view) {
        textTranslationActivity.b1(view);
    }

    public static /* synthetic */ void U0(TextTranslationActivity textTranslationActivity, View view) {
        textTranslationActivity.a1(view);
    }

    public static /* bridge */ /* synthetic */ ImageView V0(TextTranslationActivity textTranslationActivity) {
        return textTranslationActivity.J;
    }

    private void W0() {
        a aVar = this.P;
        if (aVar == null || !aVar.isShowing()) {
            return;
        }
        this.P.dismiss();
        this.P = null;
    }

    private void Y0() {
        findViewById(R.id.S0).setOnClickListener(new ux4(this));
        this.F = (TextView) findViewById(R.id.i8);
        this.G = (TextView) findViewById(R.id.V8);
        this.L = ej2.S();
        this.M = ej2.R();
        this.F.setText(this.L.getName());
        this.G.setText(this.M.getName());
        findViewById(R.id.l1).setOnClickListener(new vx4(this));
        findViewById(R.id.h4).setOnClickListener(new wx4(this));
        findViewById(R.id.U4).setOnClickListener(new xx4(this));
        this.H = (TextView) findViewById(R.id.k9);
        ImageView imageView = (ImageView) findViewById(R.id.Z0);
        this.J = imageView;
        imageView.setOnClickListener(new yx4(this));
        ImageView imageView2 = (ImageView) findViewById(R.id.b1);
        this.K = imageView2;
        imageView2.setOnClickListener(new zx4(this));
        EditText editText = (EditText) findViewById(R.id.s);
        this.I = editText;
        editText.setInputType(1);
        this.I.setMaxLines(16);
        this.I.setHorizontallyScrolling(false);
        this.I.setImeOptions(2);
        this.I.addTextChangedListener(new TextTranslationActivity$a(this));
        this.I.setOnEditorActionListener(new ay4(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void Z0(View view) {
        finish();
    }

    private /* synthetic */ void a1(View view) {
        cj2 cj2Var = this.L;
        cj2 cj2Var2 = this.M;
        this.L = cj2Var2;
        this.M = cj2Var;
        this.F.setText(cj2Var2.getName());
        this.G.setText(this.M.getName());
        ej2.n0(this.L);
        ej2.m0(this.M);
    }

    private /* synthetic */ void b1(View view) {
        l1(true);
    }

    private /* synthetic */ void c1(View view) {
        l1(false);
    }

    private /* synthetic */ void d1(View view) {
        this.I.setText("");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void e1(View view) {
        try {
            String strTrim = this.H.getText().toString().trim();
            if (TextUtils.isEmpty(strTrim)) {
                return;
            }
            g85.a(this, strTrim);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void j1() {
        this.N = V(new c3(), new tx4(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void k1() {
        W0();
        a aVarE = p11.e(this);
        this.P = aVarE;
        aVarE.show();
        new Handler(Looper.getMainLooper()).postDelayed(new rx4(this), 5000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void l1(boolean z) {
        Intent intent = new Intent((Context) this, (Class<?>) LanguageActivity.class);
        intent.putExtra("side", z);
        this.N.a(intent);
    }

    public final void X0() {
        if (this.O == null) {
            this.O = new l35();
        }
        if (fy1.E.isEmpty()) {
            return;
        }
        this.O.b(((NodeInfoModel) fy1.E.get(0)).getTranslateService());
    }

    public final /* synthetic */ boolean f1(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 2) {
            return false;
        }
        m1(this.I.getText().toString().trim());
        return true;
    }

    public final /* synthetic */ void g1(v2 v2Var) {
        Intent intentA;
        cj2 cj2Var;
        if (v2Var.b() != -1 || (intentA = v2Var.a()) == null || (cj2Var = (cj2) intentA.getSerializableExtra("language")) == null) {
            return;
        }
        if (intentA.getBooleanExtra("side", true)) {
            ej2.n0(cj2Var);
            this.L = cj2Var;
            this.F.setText(cj2Var.getName());
        } else {
            ej2.m0(cj2Var);
            this.M = cj2Var;
            this.G.setText(cj2Var.getName());
        }
    }

    public final /* synthetic */ void h1(String str) {
        this.K.setVisibility(0);
        this.H.setText(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void i1(String str) {
        String strE = this.O.e(this.L.getTranslateCode(), this.M.getTranslateCode(), str);
        if (TextUtils.isEmpty(strE)) {
            return;
        }
        W0();
        runOnUiThread(new sx4(this, strE));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m1(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(this.I.getWindowToken(), 0);
            this.I.clearFocus();
            k1();
            new Thread(new by4(this, str)).start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e61.a(this);
        setContentView(R.layout.V);
        va5.o0(findViewById(R.id.m5), new qx4());
        Y0();
        j1();
        X0();
    }
}
