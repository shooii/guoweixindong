package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.app.DatePickerDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.af5;
import defpackage.bf5;
import defpackage.cf5;
import defpackage.df5;
import defpackage.ef5;
import defpackage.ff5;
import defpackage.g85;
import defpackage.gh5.l;
import defpackage.kt3;
import defpackage.m42;
import defpackage.n61;
import defpackage.oo;
import defpackage.r05;
import defpackage.re5;
import defpackage.se5;
import defpackage.te5;
import defpackage.ue5;
import defpackage.ve5;
import defpackage.we5;
import defpackage.xe5;
import defpackage.ye5;
import defpackage.ze5;
import java.util.Calendar;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.mipmap;
import net.bitdynamic.bitdynamicapp.R.string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WarrantyOrderActivity extends oo {
    public ImageView F;
    public ImageView G;
    public ImageView H;
    public ImageView I;
    public ImageView J;
    public EditText K;
    public EditText L;
    public TextView M;
    public LinearLayout N;
    public FrameLayout O;
    public ImageView P;
    public ImageView Q;
    public d3 S;
    public kt3 T;
    public String R = "Amazon";
    public long U = 0;
    public String V = "";

    public static /* synthetic */ void J0(WarrantyOrderActivity warrantyOrderActivity, View view) {
        warrantyOrderActivity.k1(view);
    }

    public static /* synthetic */ void K0(WarrantyOrderActivity warrantyOrderActivity, View view) {
        warrantyOrderActivity.p1(view);
    }

    public static /* synthetic */ void L0(WarrantyOrderActivity warrantyOrderActivity, View view) {
        warrantyOrderActivity.j1(view);
    }

    public static /* synthetic */ void M0(WarrantyOrderActivity warrantyOrderActivity, View view) {
        warrantyOrderActivity.n1(view);
    }

    public static /* synthetic */ void N0(WarrantyOrderActivity warrantyOrderActivity, View view) {
        warrantyOrderActivity.v1(view);
    }

    public static /* synthetic */ void O0(WarrantyOrderActivity warrantyOrderActivity, Uri uri) {
        warrantyOrderActivity.i1(uri);
    }

    public static /* synthetic */ gh5 P0(View view, gh5 gh5Var) {
        s92 s92VarF = gh5Var.f(gh5.l.c());
        view.setPadding(s92VarF.a, s92VarF.b, s92VarF.c, s92VarF.d);
        return gh5Var;
    }

    public static /* synthetic */ void Q0(WarrantyOrderActivity warrantyOrderActivity, View view) {
        warrantyOrderActivity.o1(view);
    }

    public static /* synthetic */ void R0(WarrantyOrderActivity warrantyOrderActivity, View view) {
        warrantyOrderActivity.t1(view);
    }

    public static /* synthetic */ void S0(WarrantyOrderActivity warrantyOrderActivity, View view) {
        warrantyOrderActivity.l1(view);
    }

    public static /* synthetic */ void T0(WarrantyOrderActivity warrantyOrderActivity, View view) {
        warrantyOrderActivity.r1(view);
    }

    public static /* synthetic */ void U0(WarrantyOrderActivity warrantyOrderActivity, View view) {
        warrantyOrderActivity.m1(view);
    }

    public static /* synthetic */ void V0(WarrantyOrderActivity warrantyOrderActivity, DatePicker datePicker, int i, int i2, int i3) {
        warrantyOrderActivity.u1(datePicker, i, i2, i3);
    }

    public static /* synthetic */ void W0(WarrantyOrderActivity warrantyOrderActivity, View view) {
        warrantyOrderActivity.s1(view);
    }

    public static /* synthetic */ void X0(WarrantyOrderActivity warrantyOrderActivity, View view) {
        warrantyOrderActivity.q1(view);
    }

    public static /* bridge */ /* synthetic */ FrameLayout Y0(WarrantyOrderActivity warrantyOrderActivity) {
        return warrantyOrderActivity.O;
    }

    public static /* bridge */ /* synthetic */ ImageView Z0(WarrantyOrderActivity warrantyOrderActivity) {
        return warrantyOrderActivity.P;
    }

    public static /* bridge */ /* synthetic */ LinearLayout a1(WarrantyOrderActivity warrantyOrderActivity) {
        return warrantyOrderActivity.N;
    }

    public static /* bridge */ /* synthetic */ void b1(WarrantyOrderActivity warrantyOrderActivity, long j) {
        warrantyOrderActivity.U = j;
    }

    public static /* bridge */ /* synthetic */ void c1(WarrantyOrderActivity warrantyOrderActivity, String str) {
        warrantyOrderActivity.V = str;
    }

    private void f1() {
        this.S = V(new a3(), new ve5(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void h1() {
        findViewById(R.id.S0).setOnClickListener(new xe5(this));
        w1(R.id.I7, getString(R.string.l1));
        w1(R.id.J7, getString(R.string.m1));
        w1(R.id.K7, getString(R.string.n1));
        w1(R.id.L7, getString(R.string.o1));
        this.K = (EditText) findViewById(R.id.r);
        this.M = (TextView) findViewById(R.id.r8);
        this.L = (EditText) findViewById(R.id.t);
        this.F = (ImageView) findViewById(R.id.P0);
        this.G = (ImageView) findViewById(R.id.x2);
        this.H = (ImageView) findViewById(R.id.k2);
        this.I = (ImageView) findViewById(R.id.m2);
        this.J = (ImageView) findViewById(R.id.G1);
        this.F.setOnClickListener(new af5(this));
        this.G.setOnClickListener(new bf5(this));
        this.H.setOnClickListener(new cf5(this));
        this.I.setOnClickListener(new df5(this));
        this.J.setOnClickListener(new ef5(this));
        findViewById(R.id.H1).setOnClickListener(new ff5(this));
        findViewById(R.id.p4).setOnClickListener(new se5(this));
        this.O = (FrameLayout) findViewById(R.id.F);
        this.Q = (ImageView) findViewById(R.id.Z0);
        this.P = (ImageView) findViewById(R.id.E1);
        this.N = (LinearLayout) findViewById(R.id.G4);
        this.O.setVisibility(8);
        this.N.setVisibility(0);
        this.N.setOnClickListener(new te5(this));
        findViewById(R.id.Z0).setOnClickListener(new ue5(this));
        this.P.setOnClickListener(new ye5(this));
        findViewById(R.id.S8).setOnClickListener(new ze5(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void j1(View view) {
        finish();
    }

    private /* synthetic */ void k1(View view) {
        if (this.T == null) {
            g1();
        }
        this.T.c();
    }

    private /* synthetic */ void l1(View view) {
        this.O.setVisibility(8);
        this.N.setVisibility(0);
        this.U = 0L;
        this.V = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void m1(View view) {
        try {
            Intent intent = new Intent((Context) this, (Class<?>) ImagePreviewActivity.class);
            intent.putExtra("image_url", this.V);
            startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private /* synthetic */ void n1(View view) {
        x1();
    }

    private /* synthetic */ void o1(View view) {
        e1();
        this.R = "Amazon";
        this.F.setImageResource(R.mipmap.l);
    }

    private /* synthetic */ void p1(View view) {
        e1();
        this.R = "Walmart";
        this.G.setImageResource(R.mipmap.l);
    }

    private /* synthetic */ void q1(View view) {
        e1();
        this.R = "Temu";
        this.H.setImageResource(R.mipmap.l);
    }

    private /* synthetic */ void r1(View view) {
        e1();
        this.R = "TikTok";
        this.I.setImageResource(R.mipmap.l);
    }

    private /* synthetic */ void s1(View view) {
        e1();
        this.R = "";
        this.J.setImageResource(R.mipmap.l);
    }

    private /* synthetic */ void t1(View view) {
        this.K.setText(d1());
        this.K.clearFocus();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void v1(View view) {
        Calendar calendar = Calendar.getInstance();
        new DatePickerDialog(this, new we5(this), calendar.get(1), calendar.get(2), calendar.get(5)).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String d1() {
        ClipData primaryClip;
        try {
            ClipboardManager clipboardManager = (ClipboardManager) getSystemService("clipboard");
            return (clipboardManager == null || !clipboardManager.hasPrimaryClip() || (primaryClip = clipboardManager.getPrimaryClip()) == null || primaryClip.getItemCount() <= 0) ? "" : primaryClip.getItemAt(0).coerceToText(this).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public final void e1() {
        this.F.setImageResource(0);
        this.G.setImageResource(0);
        this.H.setImageResource(0);
        this.I.setImageResource(0);
        this.J.setImageResource(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g1() {
        kt3 kt3Var = new kt3(this, this.S);
        this.T = kt3Var;
        kt3Var.e(new WarrantyOrderActivity$b(this));
    }

    public final /* synthetic */ void i1(Uri uri) {
        if (uri != null) {
            try {
                this.T.f(uri);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e61.a(this);
        setContentView(R.layout.b0);
        va5.o0(findViewById(R.id.m5), new re5());
        h1();
        f1();
        g1();
    }

    public final /* synthetic */ void u1(DatePicker datePicker, int i, int i2, int i3) {
        this.M.setText(i + "-" + g85.h(i2 + 1) + "-" + g85.h(i3));
    }

    public final void w1(int i, String str) {
        SpannableString spannableString = new SpannableString(str);
        int iIndexOf = str.indexOf("*");
        if (iIndexOf != -1) {
            spannableString.setSpan(new ForegroundColorSpan(-65536), iIndexOf, iIndexOf + 1, 33);
        }
        ((TextView) findViewById(i)).setText(spannableString);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x1() {
        String strTrim = this.K.getText().toString().trim();
        if (strTrim.isEmpty()) {
            n61.b(this, this.K);
            return;
        }
        String strTrim2 = this.M.getText().toString().trim();
        if (strTrim2.isEmpty()) {
            r05.f(this, getString(R.string.m1));
            return;
        }
        if (this.R.isEmpty()) {
            String strTrim3 = this.L.getText().toString().trim();
            this.R = strTrim3;
            if (TextUtils.isEmpty(strTrim3)) {
                n61.b(this, this.L);
                return;
            }
        }
        if (this.U <= 0) {
            r05.f(this, getString(R.string.o1));
        } else {
            new m42().z(strTrim, strTrim2, this.R, this.U, new WarrantyOrderActivity$a(this));
        }
    }
}
