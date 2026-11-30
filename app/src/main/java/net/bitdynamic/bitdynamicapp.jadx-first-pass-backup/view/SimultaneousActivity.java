package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.ar3;
import defpackage.cb2;
import defpackage.ci4;
import defpackage.cj2;
import defpackage.cl4;
import defpackage.di4;
import defpackage.ei4;
import defpackage.ej2;
import defpackage.fi4;
import defpackage.fy1;
import defpackage.gi4;
import defpackage.hi4;
import defpackage.ii4;
import defpackage.ji4;
import defpackage.ki4;
import defpackage.li4;
import defpackage.mi4;
import defpackage.nl3;
import defpackage.ol3;
import defpackage.oo;
import defpackage.pl3;
import java.util.List;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.R.color;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.string;
import net.bitdynamic.bitdynamicapp.db.dao.InterpretationDao;
import net.bitdynamic.bitdynamicapp.model.NodeInfoModel;
import net.bitdynamic.bitdynamicapp.model.NodeServiceModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SimultaneousActivity extends oo {
    public LinearLayout F;
    public LinearLayout G;
    public LinearLayout H;
    public ImageView I;
    public TextView J;
    public TextView K;
    public RecyclerView L;
    public cb2 M;
    public cj2 N;
    public cj2 O;
    public d3 P;
    public InterpretationDao Q;
    public nl3 T;
    public boolean R = false;
    public boolean S = false;
    public boolean U = false;

    public static /* synthetic */ void J0(SimultaneousActivity simultaneousActivity) {
        simultaneousActivity.e1();
    }

    public static /* synthetic */ void K0(SimultaneousActivity simultaneousActivity, View view) {
        simultaneousActivity.h1(view);
    }

    public static /* synthetic */ void L0(SimultaneousActivity simultaneousActivity, View view) {
        simultaneousActivity.j1(view);
    }

    public static /* synthetic */ void M0(SimultaneousActivity simultaneousActivity) {
        simultaneousActivity.d1();
    }

    public static /* synthetic */ void N0(SimultaneousActivity simultaneousActivity) {
        simultaneousActivity.f1();
    }

    public static /* synthetic */ void O0(SimultaneousActivity simultaneousActivity, v2 v2Var) {
        simultaneousActivity.m1(v2Var);
    }

    public static /* synthetic */ void P0(SimultaneousActivity simultaneousActivity, View view) {
        simultaneousActivity.g1(view);
    }

    public static /* synthetic */ void Q0(SimultaneousActivity simultaneousActivity, View view) {
        simultaneousActivity.i1(view);
    }

    public static /* synthetic */ void R0(SimultaneousActivity simultaneousActivity, View view) {
        simultaneousActivity.k1(view);
    }

    public static /* synthetic */ void S0(SimultaneousActivity simultaneousActivity, List list) {
        simultaneousActivity.c1(list);
    }

    public static /* synthetic */ void T0(SimultaneousActivity simultaneousActivity) {
        simultaneousActivity.l1();
    }

    public static /* bridge */ /* synthetic */ InterpretationDao U0(SimultaneousActivity simultaneousActivity) {
        return simultaneousActivity.Q;
    }

    public static /* bridge */ /* synthetic */ boolean V0(SimultaneousActivity simultaneousActivity) {
        return simultaneousActivity.S;
    }

    public static /* bridge */ /* synthetic */ void W0(SimultaneousActivity simultaneousActivity, boolean z) {
        simultaneousActivity.S = z;
    }

    public static /* bridge */ /* synthetic */ void X0(SimultaneousActivity simultaneousActivity) {
        simultaneousActivity.Y0();
    }

    private void Y0() {
        new Thread(new ji4(this)).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Z0() {
        try {
            if (!ol3.b() && this.T == null) {
                nl3 nl3Var = new nl3(this);
                this.T = nl3Var;
                nl3Var.l(new ki4(this));
                this.G.post(new li4(this));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a1() {
        this.L = findViewById(R.id.A5);
        this.L.setLayoutManager(new LinearLayoutManager(this));
        cb2 cb2Var = new cb2(this);
        this.M = cb2Var;
        this.L.setAdapter(cb2Var);
        this.L.k(new SimultaneousActivity$a(this));
        this.M.I(new SimultaneousActivity$b(this));
    }

    private void b1() {
        NodeInfoModel nodeInfoModel;
        ((ImageView) findViewById(R.id.S0)).setOnClickListener(new ci4(this));
        this.I = (ImageView) findViewById(R.id.h2);
        this.J = (TextView) findViewById(R.id.R7);
        this.K = (TextView) findViewById(R.id.G8);
        this.F = (LinearLayout) findViewById(R.id.P3);
        this.G = (LinearLayout) findViewById(R.id.z4);
        this.H = (LinearLayout) findViewById(R.id.f4);
        ImageView imageView = (ImageView) findViewById(R.id.l1);
        this.F.setOnClickListener(new ei4(this));
        this.G.setOnClickListener(new fi4(this));
        imageView.setOnClickListener(new gi4(this));
        this.I.setOnClickListener(new hi4(this));
        this.N = ej2.j();
        this.O = ej2.i();
        cj2 cj2Var = this.N;
        if (cj2Var != null) {
            this.J.setText(cj2Var.getName());
        }
        cj2 cj2Var2 = this.O;
        if (cj2Var2 != null) {
            this.K.setText(cj2Var2.getName());
        }
        if (fy1.E.isEmpty() || (nodeInfoModel = (NodeInfoModel) fy1.E.get(0)) == null) {
            return;
        }
        if (NodeServiceModel.SERVICE_TENCENT.equals(nodeInfoModel.getAsrService().getServiceNode()) && fy1.E.size() == 1) {
            this.U = true;
        }
        cl4.o(nodeInfoModel.getAsrService());
    }

    private /* synthetic */ void c1(List list) {
        if (list == null || list.size() <= 0) {
            this.L.setVisibility(8);
            this.H.setVisibility(0);
        } else {
            this.H.setVisibility(8);
            this.L.setVisibility(0);
            this.M.E(list);
            this.M.l();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void d1() {
        try {
            runOnUiThread(new di4(this, this.Q.getAll()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private /* synthetic */ void e1() {
        this.T.p(false);
        this.T = null;
        ol3.d(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void f1() {
        this.T.o(new pl3(this.G, null, getString(R.string.y0), new pl3(this.F, null, getString(R.string.z0), new pl3(this.I, null, getString(R.string.A0), null))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void g1(View view) {
        finish();
    }

    private /* synthetic */ void h1(View view) {
        p1(true);
    }

    private /* synthetic */ void i1(View view) {
        p1(false);
    }

    private /* synthetic */ void j1(View view) {
        this.R = !this.R;
        q1();
    }

    private /* synthetic */ void k1(View view) {
        o1();
    }

    private /* synthetic */ void m1(v2 v2Var) {
        Intent intentA;
        if (v2Var.b() != -1 || (intentA = v2Var.a()) == null) {
            return;
        }
        cj2 cj2Var = (cj2) intentA.getSerializableExtra("language");
        if (intentA.getBooleanExtra("side", true)) {
            ej2.c0(cj2Var);
            this.N = cj2Var;
            this.J.setText(cj2Var.getName());
        } else {
            ej2.b0(cj2Var);
            this.O = cj2Var;
            this.K.setText(cj2Var.getName());
        }
    }

    private void n1() {
        this.P = V(new c3(), new ii4(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void p1(boolean z) {
        Intent intent = new Intent((Context) this, (Class<?>) LanguageActivity.class);
        intent.putExtra("side", z);
        intent.putExtra("isTencent", this.U);
        this.P.a(intent);
    }

    private void q1() {
        float x = this.F.getX();
        float x2 = this.G.getX();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.F, "x", x, x2);
        objectAnimatorOfFloat.setDuration(1000L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.G, "x", x2, x);
        objectAnimatorOfFloat2.setDuration(1000L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
    }

    public final /* synthetic */ void l1() {
        Y0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o1() {
        if (this.N == null || this.O == null || !cl4.w(this)) {
            return;
        }
        if (!ar3.o(this)) {
            ar3.x(this);
            return;
        }
        Intent intent = new Intent((Context) this, (Class<?>) InterpretationMainActivity.class);
        intent.putExtra("origin", this.R ? this.O : this.N);
        intent.putExtra("translate", this.R ? this.N : this.O);
        startActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        MyApplication.e(getApplicationContext());
        setContentView(R.layout.R);
        try {
            getWindow().setNavigationBarColor(mk0.b(this, R.color.c));
        } catch (Exception e) {
            e.printStackTrace();
        }
        b1();
        a1();
        this.Q = MyApplication.e.interpretationDao();
        Y0();
        n1();
        getWindow().addFlags(128);
        Z0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onDestroy() {
        super.onDestroy();
        getWindow().clearFlags(128);
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super/*bt1*/.onRequestPermissionsResult(i, strArr, iArr);
        ar3.v(i, strArr, iArr);
    }

    public void onResume() {
        super/*bt1*/.onResume();
        new Handler().postDelayed(new mi4(this), 1000L);
    }
}
