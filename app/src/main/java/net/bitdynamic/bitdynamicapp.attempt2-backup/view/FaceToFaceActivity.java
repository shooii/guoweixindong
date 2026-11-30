package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.media.AudioManager;
import android.media.AudioManager.OnAudioFocusChangeListener;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.a;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bluetrum.devicemanager.cmd.Request;
import com.bluetrum.devicemanager.cmd.request.GestureSpecificRequest;
import defpackage.ag1;
import defpackage.ah1;
import defpackage.ar3;
import defpackage.bg1;
import defpackage.bh1;
import defpackage.ca;
import defpackage.cg1;
import defpackage.ch1;
import defpackage.cj2;
import defpackage.cl4;
import defpackage.dg1;
import defpackage.eg1;
import defpackage.ej2;
import defpackage.es3;
import defpackage.fg1;
import defpackage.fy1;
import defpackage.g85;
import defpackage.gg1;
import defpackage.hf4;
import defpackage.hg1;
import defpackage.ig1;
import defpackage.jg1;
import defpackage.k43;
import defpackage.kg1;
import defpackage.l35;
import defpackage.lg1;
import defpackage.m42;
import defpackage.mg1;
import defpackage.mm0;
import defpackage.ng1;
import defpackage.nl3;
import defpackage.og1;
import defpackage.ol3;
import defpackage.oo;
import defpackage.p11;
import defpackage.pf1;
import defpackage.pg1;
import defpackage.pl3;
import defpackage.qf1;
import defpackage.qg1;
import defpackage.r05;
import defpackage.rf1;
import defpackage.rg1;
import defpackage.rz2;
import defpackage.sf1;
import defpackage.sg1;
import defpackage.tf1;
import defpackage.tg1;
import defpackage.uf1;
import defpackage.ug1;
import defpackage.us;
import defpackage.vd1;
import defpackage.vf1;
import defpackage.vg1;
import defpackage.wf1;
import defpackage.wg1;
import defpackage.xf1;
import defpackage.xg1;
import defpackage.yf1;
import defpackage.yg1;
import defpackage.yo3;
import defpackage.zf1;
import defpackage.zg1;
import defpackage.zo3;
import io.netty.handler.codec.rtsp.RtspHeaders.Values;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Timer;
import java.util.TimerTask;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.mipmap;
import net.bitdynamic.bitdynamicapp.R.string;
import net.bitdynamic.bitdynamicapp.db.dao.FaceDialogueDao;
import net.bitdynamic.bitdynamicapp.model.FaceDialogueModel;
import net.bitdynamic.bitdynamicapp.model.NodeInfoModel;
import net.bitdynamic.bitdynamicapp.model.PackageUsageModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class FaceToFaceActivity extends oo implements AudioManager.OnAudioFocusChangeListener {
    public nl3 A0;
    public TextView E0;
    public int F;
    public hf4 F0;
    public ImageView G;
    public ImageView H;
    public ImageView I;
    public ImageView J;
    public ImageView K;
    public ImageView L;
    public LinearLayout M;
    public LinearLayout N;
    public LinearLayout O;
    public LinearLayout P;
    public LinearLayout Q;
    public RelativeLayout R;
    public TextView S;
    public TextView T;
    public TextView U;
    public TextView V;
    public TextView W;
    public TextView X;
    public TextView Y;
    public TextView Z;
    public TextView c0;
    public TextView d0;
    public d3 e0;
    public RecyclerView f0;
    public vd1 g0;
    public rz2 p0;
    public cj2 q0;
    public cj2 r0;
    public FaceDialogueDao s0;
    public Timer t0;
    public TimerTask u0;
    public List h0 = new ArrayList();
    public boolean i0 = false;
    public boolean j0 = false;
    public boolean k0 = false;
    public boolean l0 = false;
    public boolean m0 = false;
    public boolean n0 = true;
    public boolean o0 = false;
    public int v0 = 0;
    public int w0 = 0;
    public int x0 = -1;
    public int y0 = 0;
    public PackageUsageModel z0 = new PackageUsageModel();
    public final Handler B0 = new Handler();
    public Runnable C0 = new FaceToFaceActivity$a(this);
    public mm0 D0 = null;
    public FaceDialogueModel G0 = null;
    public Queue H0 = new LinkedList();
    public es3 I0 = new es3();
    public boolean J0 = true;

    public static /* bridge */ /* synthetic */ Handler A1(FaceToFaceActivity faceToFaceActivity) {
        return faceToFaceActivity.B0;
    }

    private /* synthetic */ void A2(View view) {
        T1();
    }

    public static /* bridge */ /* synthetic */ int B1(FaceToFaceActivity faceToFaceActivity) {
        return faceToFaceActivity.F;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void B2(View view) {
        if (this.i0) {
            r05.g(getString(R.string.E2));
            return;
        }
        this.j0 = !this.j0;
        e3();
        boolean z = this.j0;
        int i = this.F;
        if (!z) {
            ImageView imageView = this.I;
            if (i == 2) {
                imageView.setImageResource(R.mipmap.u);
                this.J.setImageResource(R.mipmap.v);
            } else {
                imageView.setImageResource(R.mipmap.w);
                this.J.setImageResource(R.mipmap.t);
            }
        } else if (i == 2) {
            this.I.setImageResource(R.mipmap.v);
            this.J.setImageResource(R.mipmap.u);
        } else {
            this.J.setImageResource(R.mipmap.w);
            this.I.setImageResource(R.mipmap.t);
        }
        new Handler().postDelayed(new jg1(this), 600L);
    }

    public static /* bridge */ /* synthetic */ PackageUsageModel C1(FaceToFaceActivity faceToFaceActivity) {
        return faceToFaceActivity.z0;
    }

    public static /* bridge */ /* synthetic */ boolean D1(FaceToFaceActivity faceToFaceActivity) {
        return faceToFaceActivity.m0;
    }

    private /* synthetic */ void D2(View view) {
        U1(true);
    }

    public static /* bridge */ /* synthetic */ es3 E1(FaceToFaceActivity faceToFaceActivity) {
        return faceToFaceActivity.I0;
    }

    private /* synthetic */ void E2(View view) {
        U1(false);
    }

    public static /* bridge */ /* synthetic */ TextView F1(FaceToFaceActivity faceToFaceActivity) {
        return faceToFaceActivity.E0;
    }

    private /* synthetic */ void F2() {
        this.O.setVisibility(8);
        this.R.setVisibility(0);
        this.Y.setVisibility(8);
        this.L.setVisibility(0);
    }

    public static /* bridge */ /* synthetic */ int G1(FaceToFaceActivity faceToFaceActivity) {
        return faceToFaceActivity.v0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void G2(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.s0.delete((FaceDialogueModel) it.next());
        }
        this.g0.N(false);
        c2();
        runOnUiThread(new ng1(this));
    }

    public static /* bridge */ /* synthetic */ void H1(FaceToFaceActivity faceToFaceActivity, int i) {
        faceToFaceActivity.w0 = i;
    }

    public static /* bridge */ /* synthetic */ void I1(FaceToFaceActivity faceToFaceActivity, mm0 mm0Var) {
        faceToFaceActivity.D0 = mm0Var;
    }

    public static /* synthetic */ void J0(FaceToFaceActivity faceToFaceActivity) {
        faceToFaceActivity.F2();
    }

    public static /* bridge */ /* synthetic */ void J1(FaceToFaceActivity faceToFaceActivity, boolean z) {
        faceToFaceActivity.i0 = z;
    }

    public static /* synthetic */ void K0(FaceToFaceActivity faceToFaceActivity, View view) {
        faceToFaceActivity.D2(view);
    }

    public static /* bridge */ /* synthetic */ void K1(FaceToFaceActivity faceToFaceActivity, boolean z) {
        faceToFaceActivity.m0 = z;
    }

    public static /* synthetic */ void L0(FaceToFaceActivity faceToFaceActivity, v2 v2Var) {
        faceToFaceActivity.K2(v2Var);
    }

    public static /* bridge */ /* synthetic */ void L1(FaceToFaceActivity faceToFaceActivity, es3 es3Var) {
        faceToFaceActivity.I0 = es3Var;
    }

    public static /* synthetic */ void M0(FaceToFaceActivity faceToFaceActivity) {
        faceToFaceActivity.Q2();
    }

    public static /* bridge */ /* synthetic */ void M1(FaceToFaceActivity faceToFaceActivity, int i) {
        faceToFaceActivity.v0 = i;
    }

    public static /* synthetic */ void N0(FaceToFaceActivity faceToFaceActivity, int i) {
        faceToFaceActivity.H2(i);
    }

    public static /* bridge */ /* synthetic */ void N1(FaceToFaceActivity faceToFaceActivity, boolean z) {
        faceToFaceActivity.U1(z);
    }

    public static /* synthetic */ void O0(FaceToFaceActivity faceToFaceActivity, View view) {
        faceToFaceActivity.u2(view);
    }

    public static /* bridge */ /* synthetic */ void O1(FaceToFaceActivity faceToFaceActivity) {
        faceToFaceActivity.Y2();
    }

    public static /* synthetic */ void P0(FaceToFaceActivity faceToFaceActivity) {
        faceToFaceActivity.b3();
    }

    public static /* bridge */ /* synthetic */ void P1(FaceToFaceActivity faceToFaceActivity, String str) {
        faceToFaceActivity.a3(str);
    }

    public static /* synthetic */ void Q0(FaceToFaceActivity faceToFaceActivity, boolean z, String str, String str2, cj2 cj2Var) {
        faceToFaceActivity.R2(z, str, str2, cj2Var);
    }

    public static /* bridge */ /* synthetic */ void Q1(FaceToFaceActivity faceToFaceActivity) {
        faceToFaceActivity.g3();
    }

    public static /* synthetic */ void R0(FaceToFaceActivity faceToFaceActivity, int i) {
        faceToFaceActivity.j2(i);
    }

    public static /* bridge */ /* synthetic */ void R1(FaceToFaceActivity faceToFaceActivity, String str, String str2) {
        faceToFaceActivity.j3(str, str2);
    }

    public static /* synthetic */ void S0(FaceToFaceActivity faceToFaceActivity) {
        faceToFaceActivity.m2();
    }

    public static /* bridge */ /* synthetic */ void S1(FaceToFaceActivity faceToFaceActivity, String str, String str2) {
        faceToFaceActivity.m3(str, str2);
    }

    public static /* synthetic */ void T0(FaceToFaceActivity faceToFaceActivity, List list) {
        faceToFaceActivity.G2(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void T1() {
        if (!ar3.o(this)) {
            ar3.x(this);
            return;
        }
        boolean z = this.i0;
        this.i0 = !z;
        if (z) {
            U1(true);
            g3();
        } else {
            cl4.E(this);
            b3();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void T2() {
        runOnUiThread(new ag1(this));
    }

    public static /* synthetic */ void U0(FaceToFaceActivity faceToFaceActivity, View view) {
        faceToFaceActivity.x2(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void U1(boolean z) {
        this.n0 = z;
        if (z) {
            ca.c(this.P);
            ca.d(this.Q);
        } else {
            ca.c(this.Q);
            ca.d(this.P);
        }
        runOnUiThread(new gg1(this));
    }

    private void U2() {
        this.e0 = V(new c3(), new lg1(this));
    }

    public static /* synthetic */ void V0(FaceToFaceActivity faceToFaceActivity, View view) {
        faceToFaceActivity.y2(view);
    }

    private void V1() {
        try {
            a aVar = p11.a;
            if (aVar != null && aVar.isShowing()) {
                p11.a.dismiss();
                p11.a = null;
            }
            int i = this.v0;
            int i2 = i - this.y0;
            this.y0 = i;
            if (i2 > 0) {
                PackageUsageModel packageUsageModel = this.z0;
                if (packageUsageModel == null) {
                    new m42().N(i2, 0, 0);
                    return;
                }
                packageUsageModel.setUsedTranslateDuration(0);
                PackageUsageModel packageUsageModel2 = new PackageUsageModel();
                packageUsageModel2.setSourceLanguage(this.z0.getSourceLanguage());
                packageUsageModel2.setTargetLanguage(this.z0.getTargetLanguage());
                packageUsageModel2.setUsedTranslateDuration(i2);
                packageUsageModel2.setServiceType(this.F == 2 ? yo3.a : yo3.b);
                new m42().P(packageUsageModel2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void W0(FaceToFaceActivity faceToFaceActivity, View view) {
        faceToFaceActivity.E2(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void W1() {
        try {
            a aVar = p11.a;
            if (aVar == null || !aVar.isShowing()) {
                return;
            }
            p11.a.dismiss();
            p11.a = null;
            finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void X0(FaceToFaceActivity faceToFaceActivity, View view) {
        faceToFaceActivity.C2(view);
    }

    private void X1() {
        int i;
        TextView textView = this.U;
        Resources resources = getResources();
        int i2 = this.F;
        boolean z = this.j0;
        if (i2 == 2) {
            i = z ? R.string.h0 : R.string.f0;
        } else {
            i = z ? R.string.g0 : R.string.e0;
        }
        textView.setText(resources.getString(i));
    }

    public static /* synthetic */ void Y0(FaceToFaceActivity faceToFaceActivity, boolean z, String str, String str2) {
        faceToFaceActivity.S2(z, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Y2() {
        try {
            if (this.v0 > p11.b) {
                p11.i(this, new pg1(this), new qg1(this));
                this.B0.postDelayed(new rg1(this), 5000L);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void Z0(FaceToFaceActivity faceToFaceActivity, View view) {
        faceToFaceActivity.w2(view);
    }

    public static /* synthetic */ void a1(FaceToFaceActivity faceToFaceActivity, int i) {
        faceToFaceActivity.s2(i);
    }

    public static /* synthetic */ void b1(FaceToFaceActivity faceToFaceActivity, Request request) {
        faceToFaceActivity.L2(request);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b3() {
        if (!cl4.w(this)) {
            this.i0 = false;
            return;
        }
        this.K.setImageResource(R.mipmap.m);
        this.V.setText(getText(R.string.C));
        cl4.y(this, true);
        this.m0 = false;
        this.w0 = 4;
        Z2();
        d3();
        f3();
        this.B0.post(this.C0);
    }

    public static /* synthetic */ void c1(FaceToFaceActivity faceToFaceActivity) {
        faceToFaceActivity.X1();
    }

    private void c2() {
        new Thread(new ah1(this)).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c3(boolean z) {
        Intent intent = new Intent((Context) this, (Class<?>) LanguageActivity.class);
        intent.putExtra("side", z);
        this.e0.a(intent);
    }

    public static /* synthetic */ void d1(FaceToFaceActivity faceToFaceActivity, String str, FaceDialogueModel faceDialogueModel) {
        faceToFaceActivity.l2(str, faceDialogueModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void d2() {
        try {
            if (!ol3.a() && this.A0 == null) {
                nl3 nl3Var = new nl3(this);
                this.A0 = nl3Var;
                nl3Var.l(new yg1(this));
                this.H.post(new zg1(this));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void e1(FaceToFaceActivity faceToFaceActivity) {
        faceToFaceActivity.J2();
    }

    private void e3() {
        float x = this.G.getX();
        float x2 = this.H.getX();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.G, "x", x, x2);
        objectAnimatorOfFloat.setDuration(1000L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.H, "x", x2, x);
        objectAnimatorOfFloat2.setDuration(1000L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
    }

    public static /* synthetic */ void f1(FaceToFaceActivity faceToFaceActivity, View view) {
        faceToFaceActivity.O2(view);
    }

    private void f2() {
        PackageUsageModel packageUsageModelG;
        try {
            if (this.F == 2) {
                packageUsageModelG = zo3.f();
                this.z0.setServiceType(yo3.a);
            } else {
                packageUsageModelG = zo3.g();
                this.z0.setServiceType(yo3.b);
            }
            if (packageUsageModelG == null || packageUsageModelG.getUsedTranslateDuration() <= 0) {
                return;
            }
            new m42().P(packageUsageModelG);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void f3() {
        p11.b = 10800;
        this.t0 = new Timer();
        FaceToFaceActivity$b faceToFaceActivity$b = new FaceToFaceActivity$b(this);
        this.u0 = faceToFaceActivity$b;
        this.t0.schedule(faceToFaceActivity$b, 0L, 1000L);
    }

    public static /* synthetic */ void g1(FaceToFaceActivity faceToFaceActivity) {
        faceToFaceActivity.p2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void g2() {
        this.f0 = findViewById(R.id.h);
        this.f0.setLayoutManager(new LinearLayoutManager(this));
        vd1 vd1Var = new vd1(this, this.h0);
        this.g0 = vd1Var;
        this.f0.setAdapter(vd1Var);
        this.g0.J(new wg1(this));
        this.g0.K(new xg1(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void g3() {
        runOnUiThread(new dg1(this));
    }

    public static /* synthetic */ void h1(FaceToFaceActivity faceToFaceActivity, View view) {
        faceToFaceActivity.v2(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void h2() {
        this.F = getIntent().getIntExtra(RtspHeaders.Values.MODE, 2);
        this.q0 = (cj2) getIntent().getSerializableExtra("left");
        this.r0 = (cj2) getIntent().getSerializableExtra("right");
        if (this.q0 == null) {
            this.q0 = ej2.T();
        }
        cj2 cj2VarQ = this.r0;
        if (cj2VarQ == null) {
            cj2VarQ = ej2.q();
            this.r0 = cj2VarQ;
        }
        PackageUsageModel packageUsageModel = this.z0;
        if (packageUsageModel != null) {
            packageUsageModel.setSourceLanguage(cj2VarQ.getTranslateCode());
            this.z0.setTargetLanguage(this.q0.getTranslateCode());
        }
        ImageView imageView = (ImageView) findViewById(R.id.z);
        this.L = (ImageView) findViewById(R.id.G6);
        this.Y = (TextView) findViewById(R.id.J6);
        i2();
        this.Q = (LinearLayout) findViewById(R.id.M3);
        this.P = (LinearLayout) findViewById(R.id.Y4);
        this.Z = (TextView) findViewById(R.id.h9);
        this.c0 = (TextView) findViewById(R.id.c9);
        this.d0 = (TextView) findViewById(R.id.f9);
        this.P.setOnClickListener(new bh1(this));
        this.Z.setOnClickListener(new qf1(this));
        this.G = (ImageView) findViewById(R.id.y1);
        this.H = (ImageView) findViewById(R.id.Q1);
        this.I = (ImageView) findViewById(R.id.o2);
        this.J = (ImageView) findViewById(R.id.p2);
        ImageView imageView2 = (ImageView) findViewById(R.id.l1);
        this.M = (LinearLayout) findViewById(R.id.j4);
        this.N = (LinearLayout) findViewById(R.id.Y3);
        this.S = (TextView) findViewById(R.id.O7);
        this.T = (TextView) findViewById(R.id.N7);
        this.U = (TextView) findViewById(R.id.Z8);
        this.R = (RelativeLayout) findViewById(R.id.j);
        this.K = (ImageView) findViewById(R.id.i);
        this.V = (TextView) findViewById(R.id.k);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.M2);
        this.O = linearLayout;
        linearLayout.setVisibility(8);
        this.W = (TextView) findViewById(R.id.w6);
        this.X = (TextView) findViewById(R.id.B6);
        this.W.setOnClickListener(new rf1(this));
        this.X.setOnClickListener(new sf1(this));
        this.Y.setOnClickListener(new tf1(this));
        this.S.setText(this.q0.getName());
        this.T.setText(this.r0.getName());
        this.c0.setText(g85.k(this.q0.getName()));
        this.d0.setText(g85.k(this.r0.getName()));
        int i = this.F;
        ImageView imageView3 = this.G;
        if (i == 2) {
            imageView3.setImageResource(R.mipmap.u);
            this.H.setImageResource(R.mipmap.v);
            this.I.setImageResource(R.mipmap.u);
            this.J.setImageResource(R.mipmap.v);
            this.U.setText(getResources().getString(R.string.f0));
        } else {
            imageView3.setImageResource(R.mipmap.w);
            this.H.setImageResource(R.mipmap.t);
            this.I.setImageResource(R.mipmap.w);
            this.J.setImageResource(R.mipmap.t);
            this.U.setText(getResources().getString(R.string.e0));
        }
        this.M.setOnClickListener(new uf1(this));
        this.N.setOnClickListener(new vf1(this));
        imageView.setOnClickListener(new wf1(this));
        this.R.setOnClickListener(new xf1(this));
        imageView2.setOnClickListener(new yf1(this));
        this.L.setOnClickListener(new ch1(this));
        ((TextView) findViewById(R.id.M6)).setVisibility(8);
    }

    public static /* synthetic */ void i1(FaceToFaceActivity faceToFaceActivity) {
        faceToFaceActivity.n2();
    }

    private void i2() {
        this.L.setVisibility(0);
        if (fy1.E.isEmpty()) {
            return;
        }
        cl4.o(((NodeInfoModel) fy1.E.get(0)).getAsrService());
        if (fy1.F) {
            this.L.setVisibility(4);
        }
    }

    private void i3() {
        Timer timer = this.t0;
        if (timer != null) {
            timer.cancel();
            this.u0.cancel();
            this.t0 = null;
            this.u0 = null;
        }
    }

    public static /* synthetic */ void j1(FaceToFaceActivity faceToFaceActivity, View view) {
        faceToFaceActivity.A2(view);
    }

    public static /* synthetic */ void k1(FaceToFaceActivity faceToFaceActivity, View view) {
        faceToFaceActivity.B2(view);
    }

    public static /* synthetic */ void l1(FaceToFaceActivity faceToFaceActivity) {
        faceToFaceActivity.o2();
    }

    public static /* synthetic */ void m1(FaceToFaceActivity faceToFaceActivity, View view) {
        faceToFaceActivity.M2(view);
    }

    private /* synthetic */ void m2() {
        this.f0.o1(this.h0.size() - 1);
    }

    public static /* synthetic */ void n1(Request request) {
        if (fy1.L == 3) {
            us.m(request);
        }
    }

    private /* synthetic */ void n2() {
        this.g0.l();
        if (this.h0.size() > 1) {
            this.f0.post(new kg1(this));
        }
    }

    public static /* synthetic */ void o1(FaceToFaceActivity faceToFaceActivity) {
        faceToFaceActivity.I2();
    }

    public static /* synthetic */ void p1(FaceToFaceActivity faceToFaceActivity) {
        faceToFaceActivity.t2();
    }

    public static /* synthetic */ void q1(FaceToFaceActivity faceToFaceActivity) {
        faceToFaceActivity.W1();
    }

    public static /* synthetic */ void r1(FaceToFaceActivity faceToFaceActivity) {
        faceToFaceActivity.q2();
    }

    public static /* synthetic */ void s1(FaceToFaceActivity faceToFaceActivity, View view) {
        faceToFaceActivity.N2(view);
    }

    public static /* synthetic */ void t1(FaceToFaceActivity faceToFaceActivity) {
        faceToFaceActivity.k2();
    }

    public static /* synthetic */ void u1(FaceToFaceActivity faceToFaceActivity) {
        faceToFaceActivity.P2();
    }

    private /* synthetic */ void u2(View view) {
        new Thread(new ig1(this, this.g0.F())).start();
    }

    public static /* synthetic */ void v1(FaceToFaceActivity faceToFaceActivity, View view, float[] fArr, FaceDialogueModel faceDialogueModel) {
        faceToFaceActivity.r2(view, fArr, faceDialogueModel);
    }

    private /* synthetic */ void v2(View view) {
        this.g0.L();
    }

    public static /* synthetic */ void w1(FaceToFaceActivity faceToFaceActivity, View view) {
        faceToFaceActivity.z2(view);
    }

    private /* synthetic */ void w2(View view) {
        this.O.setVisibility(8);
        this.R.setVisibility(0);
        this.Y.setVisibility(8);
        this.L.setVisibility(0);
        vd1 vd1Var = this.g0;
        if (vd1Var != null) {
            vd1Var.N(false);
            this.g0.E();
        }
    }

    public static /* bridge */ /* synthetic */ int x1(FaceToFaceActivity faceToFaceActivity) {
        return faceToFaceActivity.w0;
    }

    private /* synthetic */ void x2(View view) {
        c3(true);
    }

    public static /* bridge */ /* synthetic */ mm0 y1(FaceToFaceActivity faceToFaceActivity) {
        return faceToFaceActivity.D0;
    }

    private /* synthetic */ void y2(View view) {
        c3(false);
    }

    public static /* bridge */ /* synthetic */ int z1(FaceToFaceActivity faceToFaceActivity) {
        return faceToFaceActivity.y0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void z2(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void C2(View view) {
        if (this.i0) {
            return;
        }
        Intent intent = new Intent((Context) this, (Class<?>) FaceToFace2Activity.class);
        intent.putExtra(RtspHeaders.Values.MODE, this.F);
        intent.putExtra("left", this.q0);
        intent.putExtra("right", this.r0);
        startActivity(intent);
        finish();
    }

    public final /* synthetic */ void H2(int i) {
        this.f0.x1(i);
    }

    public final /* synthetic */ void I2() {
        Integer num;
        try {
            int size = this.h0.size() - 1;
            int iG = this.g0.g();
            if (!this.H0.isEmpty() && (num = (Integer) this.H0.poll()) != null && num.intValue() != size && num.intValue() >= 0 && num.intValue() < iG) {
                this.g0.G(num.intValue());
            }
            if (size < 0 || size >= iG) {
                this.g0.l();
            } else {
                this.g0.G(size);
                this.f0.post(new zf1(this, size));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void J2() {
        X2(this.v0 - this.y0);
        h3();
    }

    public final /* synthetic */ void K2(v2 v2Var) {
        Intent intentA;
        cj2 cj2Var;
        if (v2Var.b() != -1 || (intentA = v2Var.a()) == null || (cj2Var = (cj2) intentA.getSerializableExtra("language")) == null) {
            return;
        }
        if (intentA.getBooleanExtra("side", true)) {
            ej2.o0(cj2Var);
            this.q0 = cj2Var;
            this.S.setText(cj2Var.getName());
            this.c0.setText(g85.k(cj2Var.getName()));
            PackageUsageModel packageUsageModel = this.z0;
            if (packageUsageModel != null) {
                packageUsageModel.setTargetLanguage(this.q0.getTranslateCode());
            }
        } else {
            ej2.h0(cj2Var);
            this.r0 = cj2Var;
            this.T.setText(cj2Var.getName());
            this.d0.setText(g85.k(cj2Var.getName()));
            PackageUsageModel packageUsageModel2 = this.z0;
            if (packageUsageModel2 != null) {
                packageUsageModel2.setSourceLanguage(this.r0.getTranslateCode());
            }
        }
        if (!this.i0) {
            e2();
            return;
        }
        h3();
        e2();
        i2();
        this.i0 = true;
        new Handler().postDelayed(new hg1(this), 500L);
    }

    public final /* synthetic */ void L2(Request request) {
        if (fy1.L == 3) {
            us.m(request);
            this.B0.postDelayed(new mg1(request), 2000L);
        }
    }

    public final /* synthetic */ void M2(View view) {
        V1();
    }

    public final /* synthetic */ void N2(View view) {
        W1();
    }

    public final /* synthetic */ void O2(View view) {
        this.D0.dismiss();
        this.D0 = null;
        this.i0 = false;
        g3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void P2() {
        try {
            AudioManager audioManager = (AudioManager) getSystemService("audio");
            audioManager.stopBluetoothSco();
            audioManager.setBluetoothScoOn(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void Q2() {
        this.K.setImageResource(R.mipmap.p0);
        this.V.setText(getText(R.string.B));
        try {
            if (this.G0 != null && !this.h0.isEmpty()) {
                List list = this.h0;
                FaceDialogueModel faceDialogueModel = (FaceDialogueModel) list.get(list.size() - 1);
                if (faceDialogueModel != null && faceDialogueModel.getOriginText().equalsIgnoreCase(this.G0.getOriginText())) {
                    this.h0.remove(faceDialogueModel);
                    this.g0.l();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        h3();
    }

    public final /* synthetic */ void R2(boolean z, String str, String str2, cj2 cj2Var) {
        boolean z2 = cl4.p;
        hf4 hf4Var = this.F0;
        if (z2) {
            if (hf4Var == null || hf4Var.p == null) {
                return;
            }
            this.F0.p.i(this.x0, Y1(z), str2, a2(str));
            return;
        }
        if (hf4Var == null || hf4Var.k(this.x0, cj2Var.getTranslateCode(), str2) || this.F0.i == null) {
            return;
        }
        this.F0.i.E(this.x0, str2, Z1(z));
    }

    public final /* synthetic */ void S2(boolean z, String str, String str2) {
        boolean z2 = cl4.p;
        hf4 hf4Var = this.F0;
        if (z2) {
            if (hf4Var == null || hf4Var.p == null) {
                return;
            }
            this.F0.p.i(this.x0, Y1(z), str, str2);
            return;
        }
        if (hf4Var == null || hf4Var.i == null) {
            return;
        }
        this.F0.i.E(this.x0, str, Z1(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V2(boolean z) {
        if (this.F == 2) {
            boolean z2 = this.j0;
            if (z) {
                this.x0 = z2 ? 1 : 2;
                return;
            } else {
                this.x0 = z2 ? 2 : 1;
                return;
            }
        }
        this.x0 = -1;
        boolean z3 = this.j0;
        if (z) {
            boolean z4 = this.J0;
            if (z3) {
                if (z4) {
                    this.J0 = false;
                    cl4.I(this);
                    return;
                }
                return;
            }
            if (z4) {
                return;
            }
            this.J0 = true;
            cl4.H(this);
            return;
        }
        boolean z5 = this.J0;
        if (z3) {
            if (z5) {
                return;
            }
            this.J0 = true;
            cl4.H(this);
            return;
        }
        if (z5) {
            this.J0 = false;
            cl4.I(this);
        }
    }

    public final void W2() {
        GestureSpecificRequest gestureSpecificRequest = new GestureSpecificRequest((byte) 0);
        us.m(gestureSpecificRequest);
        fy1.L = 3;
        this.B0.postDelayed(new fg1(this, gestureSpecificRequest), 2000L);
    }

    public final void X2(int i) {
        if (i > 0) {
            try {
                PackageUsageModel packageUsageModel = this.z0;
                if (packageUsageModel == null) {
                    new m42().N(i, 0, 0);
                } else {
                    packageUsageModel.setUsedTranslateDuration(i);
                    new m42().P(this.z0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final int Y1(boolean z) {
        if (this.F != 2) {
            this.x0 = 0;
            boolean z2 = this.j0;
            if (z) {
                return z2 ? 1 : 2;
            }
            return z2 ? 2 : 1;
        }
        boolean z3 = this.j0;
        if (z) {
            this.x0 = z3 ? 1 : 2;
        } else {
            this.x0 = z3 ? 2 : 1;
        }
        return 0;
    }

    public final String Z1(boolean z) {
        return (z ? this.r0 : this.q0).getSpeechCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z2() {
        if (this.D0 == null) {
            View viewInflate = getLayoutInflater().inflate(R.layout.i0, (ViewGroup) null);
            this.E0 = (TextView) viewInflate.findViewById(R.id.L6);
            this.D0 = new mm0(this, viewInflate);
            ((ImageView) viewInflate.findViewById(R.id.i1)).setOnClickListener(new bg1(this));
            this.D0.show();
        }
    }

    public final String a2(String str) {
        if (this.q0.getTranslateCode().equals(str) || this.r0.getTranslateCode().equals(str)) {
            boolean zEquals = this.q0.getTranslateCode().equals(str);
            cj2 cj2Var = this.r0;
            if (zEquals) {
                return cj2Var.getTranslateCode().startsWith("zh") ? "cn" : this.r0.getTranslateCode();
            }
            return (!cj2Var.getTranslateCode().equals(str) || this.q0.getTranslateCode().startsWith("zh")) ? "cn" : this.q0.getTranslateCode();
        }
        if (this.q0.getTranslateCode().startsWith("zh") && str.equals("zh")) {
            return this.r0.getTranslateCode();
        }
        if (this.r0.getTranslateCode().startsWith("zh") && str.equals("zh")) {
            return this.q0.getTranslateCode();
        }
        return this.r0.getTranslateCode().startsWith("zh") ? "cn" : this.r0.getTranslateCode();
    }

    public final void a3(String str) {
        if (str == null || str.trim().isEmpty()) {
            return;
        }
        if (this.G0 == null) {
            FaceDialogueModel faceDialogueModel = new FaceDialogueModel();
            this.G0 = faceDialogueModel;
            faceDialogueModel.setMode(this.F);
            this.G0.setSide(0);
            this.h0.add(this.G0);
        }
        this.G0.setOriginText(str);
        T2();
    }

    public final void b2(String str, FaceDialogueModel faceDialogueModel) {
        try {
            faceDialogueModel.setTranslateText(str);
            new Thread(new ug1(this, str, faceDialogueModel)).start();
            T2();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d3() {
        try {
            if (this.F == 2) {
                new Thread(new eg1(this)).start();
            }
            if (this.F0 == null) {
                hf4 hf4Var = new hf4(this);
                this.F0 = hf4Var;
                hf4Var.p(0);
                this.F0.o(this.q0, this.r0);
                this.F0.q(new FaceToFaceActivity$c(this));
            }
            this.F0.u();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void e2() {
        this.p0 = new rz2(new String[]{this.q0.getSpeechCode(), this.r0.getSpeechCode()});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void h3() {
        try {
            cl4.y(this, false);
            k43.e().g();
            i3();
            this.B0.removeCallbacks(this.C0);
            this.m0 = false;
            this.i0 = false;
            hf4 hf4Var = this.F0;
            if (hf4Var != null) {
                hf4Var.x();
                this.F0 = null;
            }
            es3 es3Var = this.I0;
            if (es3Var != null) {
                es3Var.n();
                this.I0 = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void j2(int i) {
        this.f0.x1(i);
    }

    public final void j3(String str, String str2) {
        FaceToFaceActivity faceToFaceActivity;
        Exception exc;
        l35 l35Var;
        String strE;
        if (str2 != null) {
            try {
                if (str2.trim().isEmpty()) {
                    return;
                }
                FaceDialogueModel faceDialogueModel = this.G0;
                if (faceDialogueModel == null) {
                    try {
                        faceDialogueModel = new FaceDialogueModel();
                        faceDialogueModel.setMode(this.F);
                        this.h0.add(faceDialogueModel);
                    } catch (Exception e) {
                        exc = e;
                        faceToFaceActivity = this;
                    }
                }
                this.G0 = null;
                hf4 hf4Var = this.F0;
                if (hf4Var != null && hf4Var.m != null) {
                    if (TextUtils.isEmpty(str)) {
                        str = this.F0.m.a(str2);
                    }
                    String str3 = str;
                    if (TextUtils.isEmpty(str3) || !this.i0) {
                        return;
                    }
                    if (!k3(str3)) {
                        this.q0.getTranslateCode();
                        this.r0.getTranslateCode();
                        return;
                    }
                    cj2 cj2Var = this.q0;
                    faceDialogueModel.setOriginText(str2);
                    String translateCode = this.r0.getTranslateCode();
                    if (l3(str3)) {
                        faceDialogueModel.setSide(0);
                        cj2Var = this.r0;
                        translateCode = this.q0.getTranslateCode();
                    } else {
                        faceDialogueModel.setSide(1);
                    }
                    cj2 cj2Var2 = cj2Var;
                    T2();
                    hf4 hf4Var2 = this.F0;
                    if (hf4Var2 == null || (l35Var = hf4Var2.m) == null || (strE = l35Var.e(translateCode, cj2Var2.getTranslateCode(), str2)) == null || strE.trim().isEmpty()) {
                        return;
                    }
                    b2(strE, faceDialogueModel);
                    boolean zEqualsIgnoreCase = this.q0.getTranslateCode().equalsIgnoreCase(translateCode);
                    V2(zEqualsIgnoreCase);
                    faceToFaceActivity = this;
                    try {
                        new Thread(new tg1(faceToFaceActivity, zEqualsIgnoreCase, str3, strE, cj2Var2)).start();
                        return;
                    } catch (Exception e2) {
                        e = e2;
                    }
                }
                return;
            } catch (Exception e3) {
                e = e3;
                faceToFaceActivity = this;
            }
            exc = e;
            exc.toString();
            faceToFaceActivity.k0 = false;
        }
    }

    public final /* synthetic */ void k2() {
        int size = this.h0.size() - 1;
        if (size >= 0) {
            this.f0.post(new og1(this, size));
        } else {
            this.g0.l();
        }
    }

    public final boolean k3(String str) {
        boolean zStartsWith = str.startsWith("zh");
        cj2 cj2Var = this.q0;
        if (zStartsWith) {
            return cj2Var.getTranslateCode().startsWith("zh") || this.r0.getTranslateCode().startsWith("zh");
        }
        return cj2Var.getTranslateCode().equalsIgnoreCase(str) || this.r0.getTranslateCode().equalsIgnoreCase(str) || this.q0.getSpeechCode().equalsIgnoreCase(str) || this.r0.getSpeechCode().equalsIgnoreCase(str);
    }

    public final /* synthetic */ void l2(String str, FaceDialogueModel faceDialogueModel) {
        us.o(str, faceDialogueModel.getSide());
        this.s0.insert(faceDialogueModel);
    }

    public final boolean l3(String str) {
        boolean zStartsWith = str.startsWith("zh");
        cj2 cj2Var = this.q0;
        if (zStartsWith) {
            return cj2Var.getTranslateCode().startsWith("zh");
        }
        return cj2Var.getTranslateCode().equalsIgnoreCase(str) || this.q0.getSpeechCode().equalsIgnoreCase(str);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00af  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b6  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void m3(String str, String str2) {
        String translateCode;
        boolean z = true;
        z = 1;
        z = 1;
        boolean z2 = 1;
        boolean z3 = true;
        String translateCode2 = "cn";
        if (this.q0.getTranslateCode().equals(str2) || this.r0.getTranslateCode().equals(str2)) {
            if (this.q0.getTranslateCode().equals(str2)) {
                if (!this.r0.getTranslateCode().startsWith("zh")) {
                    translateCode = this.r0.getTranslateCode();
                }
                if (this.r0.getTranslateCode().equals(str2)) {
                    if (!this.q0.getTranslateCode().startsWith("zh")) {
                        translateCode2 = this.q0.getTranslateCode();
                    }
                    z2 = 0;
                } else {
                    translateCode2 = translateCode;
                    z2 = z3;
                }
            } else {
                z = false;
            }
            translateCode = "cn";
            z3 = z;
            if (this.r0.getTranslateCode().equals(str2)) {
                if (!this.q0.getTranslateCode().startsWith("zh")) {
                    translateCode2 = this.q0.getTranslateCode();
                }
                z2 = 0;
            } else {
                translateCode2 = translateCode;
                z2 = z3;
            }
        } else if (this.q0.getTranslateCode().startsWith("zh") && str2.equals("zh")) {
            translateCode2 = this.r0.getTranslateCode();
            str2 = "cn";
        } else if (this.r0.getTranslateCode().startsWith("zh") && str2.equals("zh")) {
            translateCode2 = this.q0.getTranslateCode();
            str2 = "cn";
            z2 = 0;
        } else {
            if (str2.equals("zh")) {
                str2 = "cn";
            }
            if (!this.r0.getTranslateCode().startsWith("zh")) {
                translateCode2 = this.r0.getTranslateCode();
            }
        }
        try {
            V2(z2);
            FaceDialogueModel faceDialogueModel = new FaceDialogueModel();
            faceDialogueModel.setMode(this.F);
            faceDialogueModel.setOriginText(str);
            faceDialogueModel.setSide(!z2);
            this.h0.add(faceDialogueModel);
            T2();
            String strC = this.F0.o.c(str2, translateCode2, str);
            if (strC != null) {
                V2(z2);
                b2(strC, faceDialogueModel);
                new Thread(new vg1(this, z2, strC, translateCode2)).start();
            }
        } catch (Exception e) {
            e.toString();
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void o2() {
        try {
            this.h0.clear();
            List<FaceDialogueModel> all = this.s0.getAll();
            if (all != null && !all.isEmpty()) {
                this.h0.addAll(all);
            }
            runOnUiThread(new cg1(this));
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        ArrayList<String> stringArrayListExtra;
        super/*bt1*/.onActivityResult(i, i2, intent);
        if (i != 11 || i2 != -1 || intent == null || (stringArrayListExtra = intent.getStringArrayListExtra("android.speech.extra.RESULTS")) == null || stringArrayListExtra.size() <= 0) {
            return;
        }
        stringArrayListExtra.get(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.u);
        h2();
        f2();
        g2();
        this.s0 = MyApplication.e.faceDialogueDao();
        c2();
        T2();
        U2();
        e2();
        getWindow().addFlags(128);
        d2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onDestroy() {
        super.onDestroy();
        try {
            W2();
            getWindow().clearFlags(128);
            new Thread(new pf1(this)).start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onPause() {
        super/*bt1*/.onPause();
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super/*bt1*/.onRequestPermissionsResult(i, strArr, iArr);
        ar3.v(i, strArr, iArr);
    }

    public final /* synthetic */ void p2() {
        this.A0.p(false);
        this.A0 = null;
        ol3.c(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void q2() {
        this.A0.o(new pl3(this.H, this.N, getString(R.string.b0), new pl3(this.G, this.M, getString(R.string.c0), new pl3(this.R, null, getString(R.string.d0), null))));
    }

    public final /* synthetic */ void r2(View view, float[] fArr, FaceDialogueModel faceDialogueModel) {
        this.g0.N(true);
        this.g0.l();
        this.R.setVisibility(8);
        this.O.setVisibility(0);
        this.L.setVisibility(8);
        this.Y.setVisibility(0);
        if (this.n0) {
            return;
        }
        U1(true);
    }

    public final /* synthetic */ void s2(int i) {
        this.f0.x1(i);
    }

    public final /* synthetic */ void t2() {
        int size = this.h0.size() - 1;
        if (size >= 0) {
            this.f0.post(new sg1(this, size));
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i) {
    }
}
