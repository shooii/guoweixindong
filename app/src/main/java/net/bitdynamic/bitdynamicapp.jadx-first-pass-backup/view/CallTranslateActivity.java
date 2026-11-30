package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.R.color;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.telecom.PhoneAccountHandle;
import android.telecom.TelecomManager;
import android.telephony.TelephonyManager;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.microsoft.cognitiveservices.speech.SpeechSynthesizer;
import com.microsoft.cognitiveservices.speech.audio.PushAudioInputStream;
import defpackage.ar3;
import defpackage.ax;
import defpackage.ay;
import defpackage.b04;
import defpackage.bx;
import defpackage.cj2;
import defpackage.cl4;
import defpackage.cx;
import defpackage.cy;
import defpackage.dx;
import defpackage.dy;
import defpackage.ej2;
import defpackage.ex;
import defpackage.ey;
import defpackage.fx;
import defpackage.gx;
import defpackage.h11;
import defpackage.hx;
import defpackage.ix;
import defpackage.jx;
import defpackage.k11;
import defpackage.kx;
import defpackage.lx;
import defpackage.m42;
import defpackage.mm0;
import defpackage.mx;
import defpackage.n35;
import defpackage.nx;
import defpackage.oo;
import defpackage.or2;
import defpackage.ox;
import defpackage.px;
import defpackage.qx;
import defpackage.r05;
import defpackage.rx;
import defpackage.rz2;
import defpackage.sx;
import defpackage.tw;
import defpackage.tx;
import defpackage.ug2;
import defpackage.us;
import defpackage.uw;
import defpackage.ux;
import defpackage.vd1;
import defpackage.vn3;
import defpackage.vw;
import defpackage.vx;
import defpackage.ww;
import defpackage.wx;
import defpackage.xw;
import defpackage.xx;
import defpackage.yo3;
import defpackage.yw;
import defpackage.yx;
import defpackage.zo3;
import defpackage.zw;
import defpackage.zx;
import io.netty.handler.codec.dns.DnsRecord;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.bitdynamic.bitdynamicapp.BleServices;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.mipmap;
import net.bitdynamic.bitdynamicapp.R.string;
import net.bitdynamic.bitdynamicapp.db.dao.DialRecentDao;
import net.bitdynamic.bitdynamicapp.db.dao.FaceDialogueDao;
import net.bitdynamic.bitdynamicapp.model.AudioHistoryModel;
import net.bitdynamic.bitdynamicapp.model.DialRecentModel;
import net.bitdynamic.bitdynamicapp.model.FaceDialogueModel;
import net.bitdynamic.bitdynamicapp.model.PackageUsageModel;
import okio.Segment;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CallTranslateActivity extends oo {
    public static Handler c1;
    public Timer D0;
    public TimerTask E0;
    public ImageView F;
    public ImageView G;
    public LinearLayout H;
    public LinearLayout I;
    public LinearLayout J;
    public RelativeLayout K;
    public rz2 K0;
    public TextView L;
    public rz2 L0;
    public TextView M;
    public TextView N;
    public TextView O;
    public TextView P;
    public SpeechSynthesizer P0;
    public TextView Q;
    public TextView R;
    public vn3 R0;
    public d3 S;
    public FaceDialogueModel S0;
    public d3 T;
    public FaceDialogueModel T0;
    public cj2 U;
    public cj2 V;
    public RecyclerView c0;
    public vd1 d0;
    public FaceDialogueDao f0;
    public DialRecentDao h0;
    public k11 j0;
    public LinearLayout l0;
    public LinearLayout m0;
    public GridView n0;
    public ImageView o0;
    public ImageView p0;
    public TextView q0;
    public TextView r0;
    public EditText s0;
    public RecyclerView t0;
    public final PackageUsageModel W = new PackageUsageModel();
    public final m42 X = new m42();
    public boolean Y = false;
    public boolean Z = false;
    public final List e0 = new ArrayList();
    public final int g0 = Segment.SHARE_MINIMUM;
    public final List i0 = new ArrayList();
    public final BroadcastReceiver k0 = new CallTranslateActivity$a(this);
    public mm0 u0 = null;
    public TelephonyManager v0 = null;
    public boolean w0 = false;
    public boolean x0 = false;
    public boolean y0 = false;
    public boolean z0 = false;
    public boolean A0 = false;
    public final ExecutorService B0 = Executors.newSingleThreadExecutor();
    public final Handler C0 = new Handler();
    public int F0 = 0;
    public int G0 = 0;
    public int H0 = 0;
    public Runnable I0 = new CallTranslateActivity$f(this);
    public AudioManager J0 = null;
    public int M0 = 16000;
    public int N0 = 16;
    public int O0 = 2;
    public final n35 Q0 = new n35();
    public boolean U0 = false;
    public final Queue V0 = new LinkedList();
    public File W0 = null;
    public FileOutputStream X0 = null;
    public AudioHistoryModel Y0 = null;
    public long Z0 = 0;
    public File a1 = null;
    public ByteArrayOutputStream b1 = null;

    public static /* bridge */ /* synthetic */ void A1(CallTranslateActivity callTranslateActivity, boolean z) {
        callTranslateActivity.w0 = z;
    }

    private /* synthetic */ void A2(View view) {
        Q2(true);
        P2();
        X1(this.n0);
        this.j0.B(this.i0);
        this.j0.l();
    }

    public static /* bridge */ /* synthetic */ void B1(CallTranslateActivity callTranslateActivity, boolean z) {
        callTranslateActivity.x0 = z;
    }

    private /* synthetic */ void B2(View view) {
        N1();
    }

    public static /* bridge */ /* synthetic */ void C1(CallTranslateActivity callTranslateActivity, boolean z) {
        callTranslateActivity.y0 = z;
    }

    public static /* bridge */ /* synthetic */ void D1(CallTranslateActivity callTranslateActivity, boolean z) {
        callTranslateActivity.z0 = z;
    }

    public static /* bridge */ /* synthetic */ void E1(CallTranslateActivity callTranslateActivity, boolean z) {
        callTranslateActivity.Y = z;
    }

    public static /* bridge */ /* synthetic */ void F1(CallTranslateActivity callTranslateActivity, int i) {
        callTranslateActivity.G0 = i;
    }

    public static /* bridge */ /* synthetic */ void G1(CallTranslateActivity callTranslateActivity, String str, String str2) {
        callTranslateActivity.R2(str, str2);
    }

    public static /* bridge */ /* synthetic */ void H1(CallTranslateActivity callTranslateActivity, String str, String str2) {
        callTranslateActivity.S2(str, str2);
    }

    public static /* bridge */ /* synthetic */ void I1(CallTranslateActivity callTranslateActivity, String str, String str2) {
        callTranslateActivity.T2(str, str2);
    }

    public static /* synthetic */ void J0(CallTranslateActivity callTranslateActivity) {
        callTranslateActivity.g2();
    }

    public static /* bridge */ /* synthetic */ void J1(CallTranslateActivity callTranslateActivity, String str, String str2) {
        callTranslateActivity.U2(str, str2);
    }

    public static /* synthetic */ void K0(CallTranslateActivity callTranslateActivity, View view) {
        callTranslateActivity.w2(view);
    }

    public static /* bridge */ /* synthetic */ void K1(CallTranslateActivity callTranslateActivity) {
        callTranslateActivity.d3();
    }

    public static /* synthetic */ boolean L0(CallTranslateActivity callTranslateActivity, AdapterView adapterView, View view, int i, long j) {
        return callTranslateActivity.j2(adapterView, view, i, j);
    }

    public static /* bridge */ /* synthetic */ void L1(CallTranslateActivity callTranslateActivity) {
        callTranslateActivity.e3();
    }

    public static /* synthetic */ void M0(CallTranslateActivity callTranslateActivity, View view) {
        callTranslateActivity.q2(view);
    }

    public static /* bridge */ /* synthetic */ void M1(int i) {
        T1(i);
    }

    public static /* synthetic */ void N0(CallTranslateActivity callTranslateActivity, View view) {
        callTranslateActivity.x2(view);
    }

    public static /* synthetic */ void O0(CallTranslateActivity callTranslateActivity) {
        callTranslateActivity.D2();
    }

    private void O2() {
        this.S = V(new c3(), new cx(this));
        this.T = V(new c3(), new dx(this));
    }

    public static /* synthetic */ void P0(CallTranslateActivity callTranslateActivity, View view) {
        callTranslateActivity.s2(view);
    }

    public static /* synthetic */ void Q0(CallTranslateActivity callTranslateActivity, int i, DialRecentModel dialRecentModel) {
        callTranslateActivity.r2(i, dialRecentModel);
    }

    public static /* synthetic */ void R0(CallTranslateActivity callTranslateActivity, FaceDialogueModel faceDialogueModel) {
        callTranslateActivity.I2(faceDialogueModel);
    }

    public static /* synthetic */ void S0(CallTranslateActivity callTranslateActivity, View view) {
        callTranslateActivity.u2(view);
    }

    public static /* synthetic */ void T0(CallTranslateActivity callTranslateActivity, String str) {
        callTranslateActivity.d2(str);
    }

    public static /* synthetic */ void U0(CallTranslateActivity callTranslateActivity, View view) {
        callTranslateActivity.A2(view);
    }

    private void U1() {
        new Thread(new fx(this)).start();
    }

    public static /* synthetic */ void V0(CallTranslateActivity callTranslateActivity, View view) {
        callTranslateActivity.v2(view);
    }

    public static /* synthetic */ void W0(CallTranslateActivity callTranslateActivity, View view) {
        callTranslateActivity.c2(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void W1() {
        try {
            if (this.W0 == null) {
                this.W0 = new File(getExternalCacheDir(), "call_" + new Date().getTime() + ".pcm");
                this.X0 = new FileOutputStream(this.W0);
                this.Z0 = new Date().getTime();
                this.Y0 = new AudioHistoryModel(this.W0.getName(), this.Z0, 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void X0(CallTranslateActivity callTranslateActivity, View view) {
        callTranslateActivity.m2(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void X2(boolean z) {
        Intent intent = new Intent((Context) this, (Class<?>) LanguageActivity.class);
        intent.putExtra("side", z);
        this.S.a(intent);
    }

    public static /* synthetic */ void Y0(CallTranslateActivity callTranslateActivity, FaceDialogueModel faceDialogueModel) {
        callTranslateActivity.G2(faceDialogueModel);
    }

    public static /* synthetic */ void Z0(CallTranslateActivity callTranslateActivity, View view, float[] fArr, FaceDialogueModel faceDialogueModel) {
        callTranslateActivity.k2(view, fArr, faceDialogueModel);
    }

    private void Z1() {
        try {
            PackageUsageModel packageUsageModelD = zo3.d();
            if (packageUsageModelD != null && packageUsageModelD.getUsedTranslateDuration() > 0) {
                this.X.P(packageUsageModelD);
            }
            this.W.setServiceType(yo3.i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void a1(CallTranslateActivity callTranslateActivity, View view) {
        callTranslateActivity.t2(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a2() {
        this.c0 = findViewById(R.id.A5);
        this.c0.setLayoutManager(new LinearLayoutManager(this));
        vd1 vd1Var = new vd1(this, this.e0);
        this.d0 = vd1Var;
        this.c0.setAdapter(vd1Var);
        this.d0.J(new tw(this));
    }

    public static /* synthetic */ void b1(CallTranslateActivity callTranslateActivity, FaceDialogueModel faceDialogueModel) {
        callTranslateActivity.H2(faceDialogueModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b2() {
        ImageView imageView = (ImageView) findViewById(R.id.s1);
        this.G = imageView;
        imageView.setVisibility(0);
        this.G.setOnClickListener(new ex(this));
        findViewById(R.id.S0).setOnClickListener(new dy(this));
        findViewById(R.id.l1).setOnClickListener(new ey(this));
        this.H = (LinearLayout) findViewById(R.id.P3);
        this.I = (LinearLayout) findViewById(R.id.z4);
        this.L = (TextView) findViewById(R.id.R7);
        this.M = (TextView) findViewById(R.id.G8);
        this.H.setOnClickListener(new uw(this));
        this.I.setOnClickListener(new vw(this));
        findViewById(R.id.m3).setOnClickListener(new ww(this));
        findViewById(R.id.n3).setOnClickListener(new xw(this));
        this.q0 = (TextView) findViewById(R.id.W6);
        this.r0 = (TextView) findViewById(R.id.X6);
        try {
            this.U = ej2.c();
            this.V = ej2.e();
            P2();
        } catch (Exception e) {
            e.printStackTrace();
        }
        ((ImageView) findViewById(R.id.h1)).setOnClickListener(new yw(this));
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.j);
        this.K = relativeLayout;
        relativeLayout.setOnClickListener(new zw(this));
        this.F = (ImageView) findViewById(R.id.i);
        TextView textView = (TextView) findViewById(R.id.k);
        this.N = textView;
        textView.setText(R.string.r2);
        this.F.setImageResource(R.mipmap.p0);
        TextView textView2 = (TextView) findViewById(R.id.v8);
        this.R = textView2;
        textView2.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.M2);
        this.J = linearLayout;
        linearLayout.setVisibility(8);
        this.P = (TextView) findViewById(R.id.w6);
        this.Q = (TextView) findViewById(R.id.B6);
        TextView textView3 = (TextView) findViewById(R.id.J6);
        this.O = textView3;
        textView3.setVisibility(8);
        this.P.setOnClickListener(new ax(this));
        this.Q.setOnClickListener(new px(this));
        this.O.setOnClickListener(new xx(this));
        RecyclerView recyclerViewFindViewById = findViewById(R.id.C5);
        this.t0 = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(this));
        k11 k11Var = new k11(this);
        this.j0 = k11Var;
        this.t0.setAdapter(k11Var);
        this.j0.E(new yx(this));
        this.l0 = (LinearLayout) findViewById(R.id.l3);
        this.n0 = (GridView) findViewById(R.id.I);
        ImageView imageView2 = (ImageView) findViewById(R.id.g1);
        this.p0 = imageView2;
        imageView2.setVisibility(8);
        EditText editText = (EditText) findViewById(R.id.n);
        this.s0 = editText;
        editText.setShowSoftInputOnFocus(false);
        this.s0.setVisibility(8);
        this.m0 = (LinearLayout) findViewById(R.id.q4);
        ImageView imageView3 = (ImageView) findViewById(R.id.f1);
        this.o0 = imageView3;
        imageView3.setVisibility(8);
        this.o0.setOnClickListener(new zx(this));
        this.p0.setOnClickListener(new ay(this));
        findViewById(R.id.e1).setOnClickListener(new cy(this));
    }

    private void b3() {
        float x = this.H.getX();
        float x2 = this.I.getX();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.H, "x", x, x2);
        objectAnimatorOfFloat.setDuration(1000L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.I, "x", x2, x);
        objectAnimatorOfFloat2.setDuration(1000L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
    }

    public static /* synthetic */ void c1(CallTranslateActivity callTranslateActivity, FaceDialogueModel faceDialogueModel) {
        callTranslateActivity.J2(faceDialogueModel);
    }

    private void c3() {
        this.D0 = new Timer();
        CallTranslateActivity$g callTranslateActivity.g = new CallTranslateActivity$g(this);
        this.E0 = callTranslateActivity.g;
        this.D0.schedule(callTranslateActivity.g, 0L, 1000L);
    }

    public static /* synthetic */ void d1(CallTranslateActivity callTranslateActivity, View view) {
        callTranslateActivity.B2(view);
    }

    public static /* synthetic */ void e1(CallTranslateActivity callTranslateActivity, View view) {
        callTranslateActivity.l2(view);
    }

    public static /* synthetic */ void f1(CallTranslateActivity callTranslateActivity, v2 v2Var) {
        callTranslateActivity.F2(v2Var);
    }

    public static void f3() {
        if (c1 != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            c1.sendMessage(messageObtain);
        }
    }

    public static /* synthetic */ void g1(CallTranslateActivity callTranslateActivity) {
        callTranslateActivity.h2();
    }

    public static /* synthetic */ void h1(CallTranslateActivity callTranslateActivity) {
        callTranslateActivity.C2();
    }

    private void h3() {
        Timer timer = this.D0;
        if (timer != null) {
            timer.cancel();
            this.E0.cancel();
            this.D0 = null;
            this.E0 = null;
        }
    }

    public static /* synthetic */ void i1(CallTranslateActivity callTranslateActivity, v2 v2Var) {
        callTranslateActivity.E2(v2Var);
    }

    public static /* synthetic */ void j1(CallTranslateActivity callTranslateActivity) {
        callTranslateActivity.K2();
    }

    public static /* synthetic */ void k1(CallTranslateActivity callTranslateActivity, View view) {
        callTranslateActivity.o2(view);
    }

    public static /* synthetic */ void l1(CallTranslateActivity callTranslateActivity) {
        callTranslateActivity.e2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void l2(View view) {
        startActivity(new Intent((Context) this, (Class<?>) AudioHistoryActivity.class));
    }

    public static /* synthetic */ void m1(CallTranslateActivity callTranslateActivity, View view) {
        callTranslateActivity.z2(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void m2(View view) {
        finish();
    }

    public static /* synthetic */ void n1(CallTranslateActivity callTranslateActivity) {
        callTranslateActivity.f2();
    }

    public static /* synthetic */ void o1(CallTranslateActivity callTranslateActivity, List list) {
        callTranslateActivity.n2(list);
    }

    private /* synthetic */ void o2(View view) {
        new Thread(new kx(this, this.d0.F())).start();
    }

    public static /* synthetic */ void p1(CallTranslateActivity callTranslateActivity) throws Throwable {
        callTranslateActivity.M2();
    }

    private /* synthetic */ void p2(View view) {
        this.d0.L();
    }

    public static /* synthetic */ void q1(CallTranslateActivity callTranslateActivity, View view) {
        callTranslateActivity.y2(view);
    }

    private /* synthetic */ void q2(View view) {
        this.J.setVisibility(8);
        this.K.setVisibility(0);
        this.O.setVisibility(8);
        this.G.setVisibility(0);
        vd1 vd1Var = this.d0;
        if (vd1Var != null) {
            vd1Var.N(false);
            this.d0.E();
        }
    }

    public static /* synthetic */ void r1(CallTranslateActivity callTranslateActivity) {
        callTranslateActivity.L2();
    }

    public static /* synthetic */ void s1(CallTranslateActivity callTranslateActivity, View view) {
        callTranslateActivity.p2(view);
    }

    public static /* synthetic */ void t1(CallTranslateActivity callTranslateActivity, AdapterView adapterView, View view, int i, long j) {
        callTranslateActivity.i2(adapterView, view, i, j);
    }

    public static /* bridge */ /* synthetic */ AudioManager u1(CallTranslateActivity callTranslateActivity) {
        return callTranslateActivity.J0;
    }

    public static /* bridge */ /* synthetic */ Handler v1(CallTranslateActivity callTranslateActivity) {
        return callTranslateActivity.C0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void v2(View view) {
        if (this.Y) {
            r05.g(getString(R.string.E2));
            return;
        }
        this.Z = !this.Z;
        b3();
        cj2 cj2Var = this.U;
        cj2 cj2Var2 = this.V;
        this.U = cj2Var2;
        this.V = cj2Var;
        ej2.V(cj2Var2);
        ej2.X(this.V);
        PackageUsageModel packageUsageModel = this.W;
        if (packageUsageModel != null) {
            packageUsageModel.setSourceLanguage(this.V.getTranslateCode());
            this.W.setTargetLanguage(this.U.getTranslateCode());
        }
    }

    public static /* bridge */ /* synthetic */ int w1(CallTranslateActivity callTranslateActivity) {
        return callTranslateActivity.F0;
    }

    private /* synthetic */ void w2(View view) {
        X2(true);
    }

    public static /* bridge */ /* synthetic */ PackageUsageModel x1(CallTranslateActivity callTranslateActivity) {
        return callTranslateActivity.W;
    }

    private /* synthetic */ void x2(View view) {
        X2(false);
    }

    public static /* bridge */ /* synthetic */ int y1(CallTranslateActivity callTranslateActivity) {
        return callTranslateActivity.G0;
    }

    private /* synthetic */ void y2(View view) {
        X2(true);
    }

    public static /* bridge */ /* synthetic */ void z1(CallTranslateActivity callTranslateActivity, AudioManager audioManager) {
        callTranslateActivity.J0 = audioManager;
    }

    private /* synthetic */ void z2(View view) {
        X2(false);
    }

    public final /* synthetic */ void C2() {
        this.J.setVisibility(8);
        this.K.setVisibility(0);
        this.O.setVisibility(8);
        this.G.setVisibility(0);
    }

    public final /* synthetic */ void D2() {
        this.d0.l();
        if (this.e0.size() > 1) {
            this.c0.x1(this.e0.size() - 1);
        }
    }

    public final /* synthetic */ void E2(v2 v2Var) {
        Intent intentA;
        cj2 cj2Var;
        if (v2Var.b() != -1 || (intentA = v2Var.a()) == null || (cj2Var = (cj2) intentA.getSerializableExtra("language")) == null) {
            return;
        }
        boolean booleanExtra = intentA.getBooleanExtra("side", true);
        if (this.Z) {
            booleanExtra = !booleanExtra;
        }
        if (booleanExtra) {
            ej2.V(cj2Var);
            this.U = cj2Var;
            if (this.Z) {
                this.M.setText(cj2Var.getName());
            } else {
                this.L.setText(cj2Var.getName());
            }
            this.q0.setText(cj2Var.getName());
            PackageUsageModel packageUsageModel = this.W;
            if (packageUsageModel != null) {
                packageUsageModel.setTargetLanguage(this.U.getTranslateCode());
                return;
            }
            return;
        }
        ej2.X(cj2Var);
        this.V = cj2Var;
        if (this.Z) {
            this.L.setText(cj2Var.getName());
        } else {
            this.M.setText(cj2Var.getName());
        }
        this.r0.setText(cj2Var.getName());
        PackageUsageModel packageUsageModel2 = this.W;
        if (packageUsageModel2 != null) {
            packageUsageModel2.setSourceLanguage(this.V.getTranslateCode());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void F2(v2 v2Var) {
        if (v2Var.b() == 0 && Settings.canDrawOverlays(this)) {
            W2();
        }
    }

    public final /* synthetic */ void G2(FaceDialogueModel faceDialogueModel) {
        this.f0.insert(faceDialogueModel);
    }

    public final /* synthetic */ void H2(FaceDialogueModel faceDialogueModel) {
        this.f0.insert(faceDialogueModel);
    }

    public final /* synthetic */ void I2(FaceDialogueModel faceDialogueModel) {
        this.f0.insert(faceDialogueModel);
    }

    public final /* synthetic */ void J2(FaceDialogueModel faceDialogueModel) {
        this.f0.insert(faceDialogueModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void K2() {
        if (us.m == 1) {
            us.m = 0;
            this.Y = false;
            d3();
            r05.f(this, getString(R.string.q2));
        }
    }

    public final /* synthetic */ void L2() {
        this.N.setText(R.string.r2);
        this.F.setImageResource(R.mipmap.p0);
        TextView textView = this.R;
        if (textView == null || textView.getVisibility() != 0) {
            return;
        }
        this.R.setVisibility(8);
    }

    public final /* synthetic */ void M2() throws Throwable {
        d3();
        FileOutputStream fileOutputStream = this.X0;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.X0 = null;
        }
        us.n = null;
        File file = this.W0;
        if (file != null) {
            long length = file.length();
            String strQ1 = Q1(this.W0);
            this.W0.delete();
            this.W0 = null;
            AudioHistoryModel audioHistoryModel = this.Y0;
            if (audioHistoryModel != null && strQ1 != null) {
                audioHistoryModel.setFileName(strQ1);
                this.Y0.setDuration((int) (length / ((long) (this.M0 * 4))));
                MyApplication.e.audioHistoryDao().insert(this.Y0);
                this.Y0 = null;
                this.Z0 = 0L;
            }
        }
        us.l(0);
        int i = this.G0;
        if (i > 0) {
            try {
                PackageUsageModel packageUsageModel = this.W;
                if (packageUsageModel != null) {
                    packageUsageModel.setUsedTranslateDuration(i);
                    this.X.P(this.W);
                } else {
                    this.X.N(i, 0, 0);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N1() {
        if (!ar3.o(this)) {
            ar3.x(this);
        } else if (Settings.canDrawOverlays(this)) {
            W2();
        } else {
            ar3.C(this, new lx(this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N2() {
        BleServices.V();
        runOnUiThread(new ux(this));
    }

    public final void O1(String str) {
        int iMax = Math.max(this.s0.getSelectionStart(), 0);
        int iMax2 = Math.max(this.s0.getSelectionEnd(), 0);
        this.s0.getText().replace(Math.min(iMax, iMax2), Math.max(iMax, iMax2), str);
        this.s0.setSelection(iMax + str.length());
        P1();
    }

    public final void P1() {
        boolean zIsEmpty = this.s0.getText().toString().isEmpty();
        LinearLayout linearLayout = this.m0;
        if (zIsEmpty) {
            linearLayout.setVisibility(0);
            this.s0.setVisibility(8);
            this.p0.setVisibility(8);
        } else {
            linearLayout.setVisibility(8);
            this.s0.setVisibility(0);
            this.p0.setVisibility(0);
        }
    }

    public final void P2() {
        cj2 cj2Var;
        cj2 cj2Var2 = this.U;
        if (cj2Var2 == null || (cj2Var = this.V) == null) {
            return;
        }
        this.L.setText(this.Z ? cj2Var.getName() : cj2Var2.getName());
        this.M.setText((this.Z ? this.U : this.V).getName());
        this.q0.setText(this.U.getName());
        this.r0.setText(this.V.getName());
        PackageUsageModel packageUsageModel = this.W;
        if (packageUsageModel != null) {
            packageUsageModel.setSourceLanguage(this.V.getTranslateCode());
            this.W.setTargetLanguage(this.U.getTranslateCode());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String Q1(File file) throws Throwable {
        Throwable th;
        String str = null;
        if (file == null) {
            return str;
        }
        String strReplace = file.getName().replace(".pcm", ".wav");
        File file2 = new File(getExternalCacheDir(), strReplace);
        try {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        try {
                            long length = file.length() + 36;
                            int i = this.M0;
                            long j = i * 4;
                            byte b = (byte) (length & 255);
                            byte b2 = (byte) ((length >> 8) & 255);
                            byte b3 = (byte) ((length >> 16) & 255);
                            byte b4 = (byte) ((length >> 24) & 255);
                            byte b5 = (byte) (i & DnsRecord.CLASS_ANY);
                            byte b6 = (byte) ((i >> 8) & DnsRecord.CLASS_ANY);
                            byte b7 = (byte) ((i >> 16) & DnsRecord.CLASS_ANY);
                            byte b8 = (byte) ((i >> 24) & DnsRecord.CLASS_ANY);
                            byte b9 = (byte) (j & 255);
                            byte b10 = (byte) ((j >> 8) & 255);
                            byte b11 = (byte) ((j >> 16) & 255);
                            byte b12 = (byte) ((j >> 24) & 255);
                            try {
                                long length2 = file.length();
                                fileOutputStream.write(new byte[]{82, 73, 70, 70, b, b2, b3, b4, 87, 65, 86, 69, 102, 109, 116, 32, 16, 0, 0, 0, 1, 0, 2, 0, b5, b6, b7, b8, b9, b10, b11, b12, 4, 0, 16, 0, 100, 97, 116, 97, (byte) (length2 & 255), (byte) ((length2 >> 8) & 255), (byte) ((length2 >> 16) & 255), (byte) ((length2 >> 24) & 255)});
                                byte[] bArr = new byte[Segment.SHARE_MINIMUM];
                                while (true) {
                                    int i2 = fileInputStream.read(bArr);
                                    if (i2 <= 0) {
                                        fileOutputStream.close();
                                        fileInputStream.close();
                                        return strReplace;
                                    }
                                    fileOutputStream.write(bArr, 0, i2);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                Throwable th3 = th;
                                try {
                                    fileOutputStream.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        th = th;
                        try {
                            fileInputStream.close();
                            throw th;
                        } catch (Throwable th7) {
                            th.addSuppressed(th7);
                            throw th;
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                    str = str;
                    th = th;
                    fileInputStream.close();
                    throw th;
                }
            } catch (IOException e) {
                e = e;
                str = str;
                e.printStackTrace();
                return str;
            }
        } catch (IOException e2) {
            e = e2;
            e.printStackTrace();
            return str;
        }
    }

    public final void Q2(boolean z) {
        this.l0.setVisibility(z ? 0 : 8);
        this.o0.setVisibility(z ? 0 : 8);
        this.G.setVisibility(z ? 8 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R1(String str) {
        if (mk0.a(this, "android.permission.CALL_PHONE") != 0) {
            s2.l(this, new String[]{"android.permission.CALL_PHONE"}, 1);
            return;
        }
        if (mk0.a(this, "android.permission.READ_PHONE_STATE") != 0) {
            s2.l(this, new String[]{"android.permission.READ_PHONE_STATE"}, 1);
            return;
        }
        Z2();
        Intent intent = new Intent("android.intent.action.CALL");
        intent.setData(Uri.parse("tel:" + str));
        PhoneAccountHandle phoneAccountHandleS1 = S1();
        Bundle bundle = new Bundle();
        bundle.putParcelable("android.telecom.extra.PHONE_ACCOUNT_HANDLE", phoneAccountHandleS1);
        intent.putExtras(bundle);
        startActivity(intent);
        new Thread(new mx(this, str)).start();
        this.s0.setText("");
        P1();
        runOnUiThread(new nx(this));
    }

    /* JADX WARN: Code duplicated, block: B:5:0x000c  */
    public final void R2(String str, String str2) {
        if (str == null) {
            if (str2 != null) {
                return;
            } else {
                return;
            }
        }
        try {
            if (str.trim().isEmpty()) {
                if (str2 != null || str2.trim().isEmpty()) {
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }
        if (this.S0 == null) {
            FaceDialogueModel faceDialogueModel = new FaceDialogueModel();
            this.S0 = faceDialogueModel;
            faceDialogueModel.setMode(3);
            this.S0.setSide(1);
            this.e0.add(this.S0);
            BleServices.x(this.S0);
        }
        if (!TextUtils.isEmpty(str)) {
            this.S0.setOriginText(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            this.S0.setTranslateText(str2);
        }
        N2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final PhoneAccountHandle S1() {
        List<PhoneAccountHandle> callCapablePhoneAccounts = ((TelecomManager) getSystemService("telecom")).getCallCapablePhoneAccounts();
        if (callCapablePhoneAccounts.isEmpty()) {
            return null;
        }
        return callCapablePhoneAccounts.get(0);
    }

    /* JADX WARN: Code duplicated, block: B:5:0x000c  */
    public final void S2(String str, String str2) {
        if (str == null) {
            if (str2 != null) {
                return;
            } else {
                return;
            }
        }
        try {
            if (str.trim().isEmpty()) {
                if (str2 != null || str2.trim().isEmpty()) {
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }
        if (this.T0 == null) {
            FaceDialogueModel faceDialogueModel = new FaceDialogueModel();
            this.T0 = faceDialogueModel;
            faceDialogueModel.setMode(3);
            this.T0.setSide(0);
            this.e0.add(this.T0);
            BleServices.x(this.T0);
        }
        if (!TextUtils.isEmpty(str)) {
            this.T0.setOriginText(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            this.T0.setTranslateText(str2);
        }
        N2();
    }

    public final void T2(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                boolean z = this.x0;
                FaceDialogueModel faceDialogueModel = this.S0;
                if (z) {
                    if (faceDialogueModel == null) {
                        return;
                    }
                    this.S0 = null;
                    this.x0 = false;
                    this.w0 = false;
                    faceDialogueModel.setOriginText(str);
                    N2();
                    new Thread(new vx(this, faceDialogueModel)).start();
                } else {
                    if (faceDialogueModel == null) {
                        return;
                    }
                    faceDialogueModel.setOriginText(str);
                    N2();
                }
            }
            if (TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str)) {
                return;
            }
            boolean z2 = this.w0;
            FaceDialogueModel faceDialogueModel2 = this.S0;
            if (!z2) {
                if (faceDialogueModel2 == null) {
                    return;
                }
                faceDialogueModel2.setTranslateText(str2);
                N2();
                return;
            }
            if (faceDialogueModel2 == null) {
                return;
            }
            this.S0 = null;
            this.x0 = false;
            this.w0 = false;
            faceDialogueModel2.setTranslateText(str2);
            N2();
            new Thread(new wx(this, faceDialogueModel2)).start();
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
    }

    public final void U2(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                boolean z = this.z0;
                FaceDialogueModel faceDialogueModel = this.T0;
                if (z) {
                    if (faceDialogueModel == null) {
                        return;
                    }
                    this.T0 = null;
                    this.y0 = false;
                    this.z0 = false;
                    faceDialogueModel.setOriginText(str);
                    N2();
                    new Thread(new sx(this, faceDialogueModel)).start();
                } else {
                    if (faceDialogueModel == null) {
                        return;
                    }
                    faceDialogueModel.setOriginText(str);
                    N2();
                }
            }
            if (TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str)) {
                return;
            }
            boolean z2 = this.y0;
            FaceDialogueModel faceDialogueModel2 = this.T0;
            if (!z2) {
                if (faceDialogueModel2 == null) {
                    return;
                }
                faceDialogueModel2.setTranslateText(str2);
                N2();
                return;
            }
            if (faceDialogueModel2 == null) {
                return;
            }
            this.T0 = null;
            this.y0 = false;
            this.z0 = false;
            faceDialogueModel2.setTranslateText(str2);
            N2();
            new Thread(new tx(this, faceDialogueModel2)).start();
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
    }

    public final void V1() {
        new Thread(new bx(this)).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V2() {
        if (!cl4.w(this)) {
            this.Y = false;
            return;
        }
        BleServices.f0();
        this.N.setText(R.string.W);
        this.F.setImageResource(R.mipmap.m);
        if (us.g == null) {
            us.g = new ug2();
        }
        Y2();
        cl4.y(this, true);
        a3();
        c3();
        this.C0.post(this.I0);
    }

    public final void W2() {
        boolean z = this.Y;
        this.Y = !z;
        if (z) {
            e3();
        } else {
            V2();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X1(GridView gridView) {
        gridView.setSelector(R.color.transparent);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cj2("1", "", "", ""));
        arrayList.add(new cj2("2", "A B C", "", ""));
        arrayList.add(new cj2("3", "D E F", "", ""));
        arrayList.add(new cj2("4", "G H I", "", ""));
        arrayList.add(new cj2("5", "J K L", "", ""));
        arrayList.add(new cj2("6", "M N O", "", ""));
        arrayList.add(new cj2("7", "P Q R S", "", ""));
        arrayList.add(new cj2("8", "T U V", "", ""));
        arrayList.add(new cj2("9", "W X Y Z", "", ""));
        arrayList.add(new cj2("*", "", "", ""));
        arrayList.add(new cj2("0", or2.ANY_NON_NULL_MARKER, "", ""));
        arrayList.add(new cj2("#", "", "", ""));
        gridView.setAdapter((ListAdapter) new h11(this, arrayList));
        gridView.setOnItemClickListener(new gx(this));
        gridView.setOnItemLongClickListener(new hx(this));
    }

    public final void Y1() {
        c1 = new CallTranslateActivity$b(this, Looper.getMainLooper());
    }

    public final void Y2() {
        try {
            us.l(1);
            us.m = 1;
            W1();
            us.n = this.X0;
            this.C0.postDelayed(new ix(this), 6000L);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z2() {
        this.v0 = (TelephonyManager) getSystemService("phone");
        this.v0.listen(new CallTranslateActivity$c(this, mk0.g(this)), 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a3() {
        b04 b04Var = new b04(this);
        us.i = b04Var;
        b04Var.u(0);
        us.i.t(this.V.getTranslateCode(), this.U.getTranslateCode());
        us.i.v(new CallTranslateActivity$d(this));
        us.i.l();
        b04 b04Var2 = new b04(this);
        us.j = b04Var2;
        b04Var2.u(1);
        us.j.t(this.U.getTranslateCode(), this.V.getTranslateCode());
        us.j.v(new CallTranslateActivity$e(this));
        us.j.l();
        vn3 vn3Var = new vn3(us.i.n(), us.j.n());
        this.R0 = vn3Var;
        vn3Var.h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void c2(View view) {
        this.T.a(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + getPackageName())));
    }

    public final /* synthetic */ void d2(String str) {
        List<DialRecentModel> list = this.h0.get(str);
        if (list.isEmpty()) {
            DialRecentModel dialRecentModel = new DialRecentModel();
            dialRecentModel.setPhone(str);
            dialRecentModel.setRecordTime(new Date().getTime());
            this.h0.insert(dialRecentModel);
        } else {
            DialRecentModel dialRecentModel2 = list.get(0);
            dialRecentModel2.setRecordTime(new Date().getTime());
            this.h0.update(dialRecentModel2);
        }
        V1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d3() {
        this.V0.clear();
        runOnUiThread(new rx(this));
        ug2 ug2Var = us.g;
        if (ug2Var != null) {
            ug2Var.o();
            us.g.p();
            us.g = null;
        }
        cl4.y(this, false);
        g3();
        BleServices.D();
    }

    public final /* synthetic */ void e2() {
        Q2(false);
    }

    public final void e3() {
        new Thread(new ox(this)).start();
    }

    public final /* synthetic */ void f2() {
        this.d0.l();
        if (this.e0.size() > 1) {
            this.c0.o1(this.e0.size() - 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void g2() {
        try {
            this.e0.clear();
            List<FaceDialogueModel> byMode = this.f0.getByMode(3);
            if (byMode != null && !byMode.isEmpty()) {
                this.e0.addAll(byMode);
            }
            runOnUiThread(new jx(this));
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void g3() {
        try {
            h3();
            this.C0.removeCallbacks(this.I0);
            vn3 vn3Var = this.R0;
            if (vn3Var != null) {
                vn3Var.i();
                this.R0 = null;
            }
            b04 b04Var = us.i;
            if (b04Var != null) {
                b04Var.k();
                us.i = null;
            }
            b04 b04Var2 = us.j;
            if (b04Var2 != null) {
                b04Var2.k();
                us.j = null;
            }
            PushAudioInputStream pushAudioInputStream = us.k;
            if (pushAudioInputStream != null) {
                pushAudioInputStream.close();
                us.k = null;
            }
            PushAudioInputStream pushAudioInputStream2 = us.l;
            if (pushAudioInputStream2 != null) {
                pushAudioInputStream2.close();
                us.l = null;
            }
            rz2 rz2Var = this.K0;
            if (rz2Var != null) {
                rz2Var.N();
                this.K0.O();
            }
            rz2 rz2Var2 = this.L0;
            if (rz2Var2 != null) {
                rz2Var2.N();
                this.L0.O();
            }
            SpeechSynthesizer speechSynthesizer = this.P0;
            if (speechSynthesizer != null) {
                speechSynthesizer.close();
                this.P0 = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void h2() {
        this.i0.clear();
        this.i0.addAll(this.h0.getAll());
    }

    public final /* synthetic */ void i2(AdapterView adapterView, View view, int i, long j) {
        cj2 cj2Var = (cj2) adapterView.getItemAtPosition(i);
        if (TextUtils.isEmpty(cj2Var.getName())) {
            return;
        }
        O1(cj2Var.getName());
    }

    public final /* synthetic */ boolean j2(AdapterView adapterView, View view, int i, long j) {
        if (!((cj2) adapterView.getItemAtPosition(i)).getName().equals("0")) {
            return false;
        }
        O1(or2.ANY_NON_NULL_MARKER);
        return true;
    }

    public final /* synthetic */ void k2(View view, float[] fArr, FaceDialogueModel faceDialogueModel) {
        this.d0.N(true);
        this.d0.l();
        this.K.setVisibility(8);
        this.J.setVisibility(0);
        this.O.setVisibility(0);
        this.G.setVisibility(8);
        this.o0.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void n2(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f0.delete((FaceDialogueModel) it.next());
        }
        this.d0.N(false);
        U1();
        runOnUiThread(new qx(this));
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.m);
        b2();
        O2();
        a2();
        this.f0 = MyApplication.e.faceDialogueDao();
        this.h0 = MyApplication.e.dialRecentDao();
        V1();
        Y1();
        Z1();
        U1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.k0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        super/*bt1*/.onResume();
        IntentFilter intentFilter = new IntentFilter("CALL_ANSWERED_ACTION");
        int i = Build.VERSION.SDK_INT;
        BroadcastReceiver broadcastReceiver = this.k0;
        if (i >= 33) {
            registerReceiver(broadcastReceiver, intentFilter, 4);
        } else {
            registerReceiver(broadcastReceiver, intentFilter);
        }
    }

    public final /* synthetic */ void r2(int i, DialRecentModel dialRecentModel) {
        R1(dialRecentModel.getPhone());
    }

    public final /* synthetic */ void s2(View view) {
        Q2(false);
    }

    public final /* synthetic */ void t2(View view) {
        Editable text = this.s0.getText();
        int selectionStart = this.s0.getSelectionStart();
        int selectionEnd = this.s0.getSelectionEnd();
        if (selectionStart != selectionEnd) {
            text.delete(selectionStart, selectionEnd);
        } else if (selectionStart > 0) {
            text.delete(selectionStart - 1, selectionStart);
        }
        P1();
    }

    public final /* synthetic */ void u2(View view) {
        R1(this.s0.getText().toString());
    }

    public static void T1(int i) {
    }
}
