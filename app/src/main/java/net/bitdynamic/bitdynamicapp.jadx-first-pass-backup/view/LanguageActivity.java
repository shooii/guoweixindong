package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.bj2;
import defpackage.cj2;
import defpackage.fy1;
import defpackage.gj2;
import defpackage.m42;
import defpackage.oo;
import defpackage.p91;
import defpackage.pw3;
import defpackage.si2;
import defpackage.ti2;
import defpackage.ui2;
import defpackage.vi2;
import defpackage.wi2;
import defpackage.xg4;
import defpackage.xi2;
import defpackage.yi2;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import net.bitdynamic.bitdynamicapp.R.drawable;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class LanguageActivity extends oo {
    public RecyclerView F;
    public RecyclerView G;
    public bj2 H;
    public bj2 I;
    public EditText K;
    public LinearLayout L;
    public ImageView M;
    public cj2 N;
    public List J = new ArrayList();
    public boolean O = false;
    public boolean P = false;
    public boolean Q = false;
    public boolean R = false;
    public boolean S = false;
    public boolean T = false;

    public static /* synthetic */ boolean J0(List list, cj2 cj2Var) {
        return list.contains(cj2Var.getTranslateCode());
    }

    public static /* synthetic */ void K0(LanguageActivity languageActivity) {
        languageActivity.a1();
    }

    public static /* synthetic */ void L0(LanguageActivity languageActivity, int i, cj2 cj2Var) {
        languageActivity.b1(i, cj2Var);
    }

    public static /* synthetic */ void M0(LanguageActivity languageActivity, int i, cj2 cj2Var) {
        languageActivity.c1(i, cj2Var);
    }

    public static /* synthetic */ boolean N0(cj2 cj2Var) {
        return gj2.r.containsKey(cj2Var.getTranslateCode().toLowerCase());
    }

    public static /* synthetic */ boolean O0(List list, cj2 cj2Var) {
        return list.contains(cj2Var.getTranslateCode()) && !"jv-ID".equals(cj2Var.getSpeechCode());
    }

    public static /* synthetic */ void P0(LanguageActivity languageActivity, View view) {
        languageActivity.d1(view);
    }

    public static /* bridge */ /* synthetic */ boolean Q0(LanguageActivity languageActivity) {
        return languageActivity.P;
    }

    public static /* bridge */ /* synthetic */ boolean R0(LanguageActivity languageActivity) {
        return languageActivity.S;
    }

    public static /* bridge */ /* synthetic */ boolean S0(LanguageActivity languageActivity) {
        return languageActivity.Q;
    }

    public static /* bridge */ /* synthetic */ boolean T0(LanguageActivity languageActivity) {
        return languageActivity.R;
    }

    public static /* bridge */ /* synthetic */ boolean U0(LanguageActivity languageActivity) {
        return languageActivity.T;
    }

    public static /* bridge */ /* synthetic */ LinearLayout V0(LanguageActivity languageActivity) {
        return languageActivity.L;
    }

    public static /* bridge */ /* synthetic */ void W0(LanguageActivity languageActivity, String str) {
        languageActivity.e1(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Z0() {
        ArrayList arrayList;
        this.F = findViewById(R.id.N5);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.F.setLayoutManager(linearLayoutManager);
        om0 om0Var = new om0(this.F.getContext(), linearLayoutManager.l2());
        Drawable drawable = getDrawable(R.drawable.D);
        if (drawable != null) {
            om0Var.k(drawable);
        }
        this.F.g(om0Var);
        this.J.clear();
        if (this.P) {
            List list = this.J;
            ArrayList arrayList2 = gj2.a;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            list.addAll(arrayList2);
        } else if (this.R) {
            this.J.addAll(gj2.d.stream().filter(new si2(gj2.o())).collect(Collectors.toList()));
        } else if (this.S) {
            this.J.addAll(gj2.d.stream().filter(new ti2()).collect(Collectors.toList()));
        } else if (this.T) {
            this.J.addAll(gj2.c.stream().filter(new ui2(gj2.q())).collect(Collectors.toList()));
        } else {
            if (this.Q) {
                arrayList = gj2.d;
            } else {
                arrayList = fy1.F ? gj2.e : gj2.c;
            }
            List list2 = this.J;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            list2.addAll(arrayList);
        }
        bj2 bj2Var = new bj2(this, this.J);
        this.H = bj2Var;
        this.F.setAdapter(bj2Var);
        this.H.F(new vi2(this));
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.H4);
        this.L = linearLayout;
        if (this.P || fy1.F || this.Q || this.R || this.S || this.T) {
            linearLayout.setVisibility(8);
        } else {
            this.G = findViewById(R.id.L5);
            this.G.setLayoutManager(new LinearLayoutManager(this));
            this.G.g(om0Var);
            ArrayList arrayList3 = gj2.b;
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
            }
            bj2 bj2Var2 = new bj2(this, arrayList3);
            this.I = bj2Var2;
            this.G.setAdapter(bj2Var2);
            this.I.F(new wi2(this));
        }
        EditText editText = (EditText) findViewById(R.id.o);
        this.K = editText;
        editText.addTextChangedListener(new LanguageActivity$a(this));
        ImageView imageView = (ImageView) findViewById(R.id.y2);
        this.M = imageView;
        imageView.setOnClickListener(new xi2(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void d1(View view) {
        finish();
    }

    public final void X0() {
        new m42().m(pw3.d(), pw3.w(), new LanguageActivity$b(this));
    }

    public final void Y0() {
        new Handler().postDelayed(new yi2(this), 100L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void a1() {
        if (this.N != null) {
            Intent intent = new Intent();
            intent.putExtra("side", this.O);
            if (this.R) {
                intent.putExtra("isQwenLive", true);
            }
            intent.putExtra("language", this.N);
            setResult(-1, intent);
            try {
                boolean z = this.O;
                cj2 cj2Var = this.N;
                if (z) {
                    p91.f(cj2Var, null);
                } else {
                    p91.f(null, cj2Var);
                }
                if (this.P) {
                    xg4.f().J(true);
                    pw3.J(this.N.getSpeechCode());
                    gj2.p();
                    gj2.n = null;
                    fy1.r = true;
                    fy1.A.clear();
                    fy1.z.clear();
                    fy1.B.clear();
                    fy1.J = true;
                    xg4.f().G(true);
                    X0();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        finish();
    }

    public final /* synthetic */ void b1(int i, cj2 cj2Var) {
        if (!this.P && !fy1.F) {
            f1(-1);
        }
        g1(i);
        this.N = cj2Var;
        Y0();
    }

    public final /* synthetic */ void c1(int i, cj2 cj2Var) {
        try {
            g1(-1);
            f1(i);
            this.N = cj2Var;
            Y0();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void e1(String str) {
        ArrayList arrayList = new ArrayList();
        for (cj2 cj2Var : this.J) {
            if (cj2Var.getName().toUpperCase().contains(str) || cj2Var.getEnName().toUpperCase().contains(str)) {
                arrayList.add(cj2Var);
            }
        }
        this.H.B(arrayList);
        this.H.l();
    }

    public final void f1(int i) {
        try {
            bj2 bj2Var = this.I;
            if (bj2Var != null) {
                bj2Var.E(i);
                this.I.l();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void g1(int i) {
        try {
            bj2 bj2Var = this.H;
            if (bj2Var != null) {
                bj2Var.E(i);
                this.H.l();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        F0();
        setContentView(R.layout.B);
        this.O = getIntent().getBooleanExtra("side", true);
        this.P = getIntent().getBooleanExtra("locale", false);
        this.Q = getIntent().getBooleanExtra("isPhoto", false);
        this.R = getIntent().getBooleanExtra("isQwenLive", false);
        this.S = getIntent().getBooleanExtra("isOffline", false);
        this.T = getIntent().getBooleanExtra("isTencent", false);
        Z0();
    }
}
