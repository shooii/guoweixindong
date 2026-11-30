package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.media.AudioManager;
import android.media.AudioManager.OnAudioFocusChangeListener;
import android.media.AudioRecord;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.a;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.microsoft.cognitiveservices.speech.audio.PushAudioInputStream;
import defpackage.ae1;
import defpackage.af1;
import defpackage.ar3;
import defpackage.be1;
import defpackage.bf1;
import defpackage.ca;
import defpackage.ce1;
import defpackage.cf1;
import defpackage.cj2;
import defpackage.cl4;
import defpackage.de1;
import defpackage.df1;
import defpackage.ee1;
import defpackage.ef1;
import defpackage.ej2;
import defpackage.fe1;
import defpackage.ff1;
import defpackage.g85;
import defpackage.ge1;
import defpackage.gf1;
import defpackage.he1;
import defpackage.hf1;
import defpackage.ie1;
import defpackage.if1;
import defpackage.je1;
import defpackage.jf1;
import defpackage.ke1;
import defpackage.kf1;
import defpackage.le1;
import defpackage.m42;
import defpackage.me1;
import defpackage.mv4;
import defpackage.n35;
import defpackage.ne1;
import defpackage.oe1;
import defpackage.oo;
import defpackage.p11;
import defpackage.pe1;
import defpackage.qe1;
import defpackage.r05;
import defpackage.re1;
import defpackage.rz2;
import defpackage.se1;
import defpackage.te1;
import defpackage.ue1;
import defpackage.us;
import defpackage.vd1;
import defpackage.ve1;
import defpackage.we1;
import defpackage.xe1;
import defpackage.ye1;
import defpackage.yh;
import defpackage.yo3;
import defpackage.ze1;
import defpackage.zo3;
import io.netty.handler.codec.rtsp.RtspHeaders.Values;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.mipmap;
import net.bitdynamic.bitdynamicapp.R.string;
import net.bitdynamic.bitdynamicapp.component.SoundWaveView;
import net.bitdynamic.bitdynamicapp.db.dao.FaceDialogueDao;
import net.bitdynamic.bitdynamicapp.model.FaceDialogueModel;
import net.bitdynamic.bitdynamicapp.model.PackageUsageModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class FaceToFace2Activity extends oo implements AudioManager.OnAudioFocusChangeListener {
    public int A0;
    public rz2 B0;
    public PushAudioInputStream C0;
    public int F;
    public ImageView G;
    public Thread G0;
    public ImageView H;
    public ImageView I;
    public ImageView J;
    public ImageView K;
    public ImageView L;
    public ImageView M;
    public SoundWaveView N;
    public LinearLayout O;
    public LinearLayout P;
    public LinearLayout Q;
    public LinearLayout R;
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
    public TextView e0;
    public d3 f0;
    public RecyclerView g0;
    public vd1 h0;
    public cj2 m0;
    public cj2 n0;
    public FaceDialogueDao o0;
    public Timer p0;
    public TimerTask q0;
    public AudioRecord w0;
    public final List i0 = new ArrayList();
    public boolean j0 = false;
    public boolean k0 = false;
    public boolean l0 = true;
    public int r0 = 0;
    public int s0 = 0;
    public final PackageUsageModel t0 = new PackageUsageModel();
    public Handler u0 = new Handler();
    public Runnable v0 = new FaceToFace2Activity$a(this);
    public int x0 = 16000;
    public int y0 = 16;
    public int z0 = 2;
    public boolean D0 = false;
    public boolean E0 = false;
    public FaceDialogueModel F0 = null;
    public boolean H0 = false;
    public mv4 I0 = new mv4();
    public boolean J0 = true;
    public int K0 = -1;

    public static /* bridge */ /* synthetic */ int A1(FaceToFace2Activity faceToFace2Activity) {
        return faceToFace2Activity.F;
    }

    public static /* bridge */ /* synthetic */ PackageUsageModel B1(FaceToFace2Activity faceToFace2Activity) {
        return faceToFace2Activity.t0;
    }

    public static /* bridge */ /* synthetic */ cj2 C1(FaceToFace2Activity faceToFace2Activity) {
        return faceToFace2Activity.n0;
    }

    public static /* bridge */ /* synthetic */ SoundWaveView D1(FaceToFace2Activity faceToFace2Activity) {
        return faceToFace2Activity.N;
    }

    public static /* bridge */ /* synthetic */ int E1(FaceToFace2Activity faceToFace2Activity) {
        return faceToFace2Activity.r0;
    }

    public static /* bridge */ /* synthetic */ void F1(FaceToFace2Activity faceToFace2Activity, boolean z) {
        faceToFace2Activity.D0 = z;
    }

    public static /* bridge */ /* synthetic */ void G1(FaceToFace2Activity faceToFace2Activity, boolean z) {
        faceToFace2Activity.E0 = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void G2() {
        runOnUiThread(new we1(this));
    }

    public static /* bridge */ /* synthetic */ void H1(FaceToFace2Activity faceToFace2Activity, int i) {
        faceToFace2Activity.r0 = i;
    }

    public static /* bridge */ /* synthetic */ void I1(FaceToFace2Activity faceToFace2Activity, int i, String str) {
        faceToFace2Activity.M1(i, str);
    }

    private void I2() {
        AudioRecord audioRecord;
        try {
            try {
                Process.setThreadPriority(-16);
                byte[] bArr = new byte[this.A0];
                while (this.D0 && this.w0 != null) {
                    synchronized (this) {
                        audioRecord = this.w0;
                    }
                    if (audioRecord == null) {
                        break;
                    }
                    if (audioRecord.getRecordingState() != 3) {
                        SystemClock.sleep(10L);
                    } else {
                        int i = audioRecord.read(bArr, 0, this.A0);
                        if (i > 0) {
                            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, i);
                            this.C0.write(bArrCopyOfRange);
                            new Handler(Looper.getMainLooper()).post(new se1(this, yh.e(bArrCopyOfRange)));
                        } else {
                            SystemClock.sleep(10L);
                        }
                    }
                }
                R2();
            } catch (Exception e) {
                e.printStackTrace();
                R2();
            }
        } catch (Throwable th) {
            R2();
            throw th;
        }
    }

    public static /* synthetic */ void J0(FaceToFace2Activity faceToFace2Activity, View view) {
        faceToFace2Activity.C2(view);
    }

    public static /* bridge */ /* synthetic */ void J1(FaceToFace2Activity faceToFace2Activity) {
        faceToFace2Activity.V1();
    }

    private void J2() {
        this.f0 = V(new c3(), new gf1(this));
    }

    public static /* synthetic */ void K0(FaceToFace2Activity faceToFace2Activity, View view) {
        faceToFace2Activity.j2(view);
    }

    public static /* bridge */ /* synthetic */ void K1(FaceToFace2Activity faceToFace2Activity) {
        faceToFace2Activity.K2();
    }

    public static /* synthetic */ void L0(FaceToFace2Activity faceToFace2Activity) {
        faceToFace2Activity.x2();
    }

    public static /* bridge */ /* synthetic */ void L1(FaceToFace2Activity faceToFace2Activity, FaceDialogueModel faceDialogueModel, cj2 cj2Var, cj2 cj2Var2) {
        faceToFace2Activity.T2(faceDialogueModel, cj2Var, cj2Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void L2(boolean z) {
        Intent intent = new Intent((Context) this, (Class<?>) LanguageActivity.class);
        intent.putExtra("side", z);
        this.f0.a(intent);
    }

    public static /* synthetic */ void M0(FaceToFace2Activity faceToFace2Activity, View view) {
        faceToFace2Activity.q2(view);
    }

    public static /* synthetic */ void N0(FaceToFace2Activity faceToFace2Activity, String str, FaceDialogueModel faceDialogueModel) {
        faceToFace2Activity.D2(str, faceDialogueModel);
    }

    private void N2() {
        try {
            Thread thread = this.G0;
            if (thread != null) {
                this.G0 = null;
                try {
                    thread.join(200L);
                } catch (InterruptedException unused) {
                }
            }
            Thread thread2 = new Thread(new qe1(this), "AudioRecordThread");
            this.G0 = thread2;
            thread2.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void O0(FaceToFace2Activity faceToFace2Activity, int i) {
        faceToFace2Activity.g2(i);
    }

    private void O1() {
        try {
            a aVar = p11.a;
            if (aVar != null && aVar.isShowing()) {
                p11.a.dismiss();
                p11.a = null;
            }
            int i = this.r0;
            int i2 = i - this.s0;
            this.s0 = i;
            if (i2 > 0) {
                PackageUsageModel packageUsageModel = this.t0;
                if (packageUsageModel == null) {
                    new m42().N(i2, 0, 0);
                    return;
                }
                packageUsageModel.setUsedTranslateDuration(0);
                PackageUsageModel packageUsageModel2 = new PackageUsageModel();
                packageUsageModel2.setSourceLanguage(this.t0.getSourceLanguage());
                packageUsageModel2.setTargetLanguage(this.t0.getTargetLanguage());
                packageUsageModel2.setUsedTranslateDuration(i2);
                packageUsageModel2.setServiceType(this.F == 2 ? yo3.a : yo3.b);
                new m42().P(packageUsageModel2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void O2() {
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

    public static /* synthetic */ void P0(FaceToFace2Activity faceToFace2Activity) {
        faceToFace2Activity.e2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void P1() {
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

    private void P2() {
        this.u0.post(this.v0);
        this.p0 = new Timer();
        FaceToFace2Activity$b faceToFace2Activity.b = new FaceToFace2Activity$b(this);
        this.q0 = faceToFace2Activity.b;
        this.p0.schedule(faceToFace2Activity.b, 0L, 1000L);
    }

    public static /* synthetic */ void Q0(FaceToFace2Activity faceToFace2Activity, float f) {
        faceToFace2Activity.z2(f);
    }

    public static /* synthetic */ void R0(FaceToFace2Activity faceToFace2Activity, View view) {
        faceToFace2Activity.s2(view);
    }

    private void R1() {
        try {
            R2();
            this.A0 = AudioRecord.getMinBufferSize(this.x0, this.y0, this.z0) * 4;
            this.w0 = new AudioRecord(1, this.x0, this.y0, this.z0, this.A0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void S0(FaceToFace2Activity faceToFace2Activity) {
        faceToFace2Activity.d2();
    }

    private void S2() {
        try {
            this.u0.removeCallbacks(this.v0);
            Timer timer = this.p0;
            if (timer != null) {
                timer.cancel();
                this.q0.cancel();
                this.p0 = null;
                this.q0 = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void T0(FaceToFace2Activity faceToFace2Activity, View view) {
        faceToFace2Activity.p2(view);
    }

    private void T1() {
        new Thread(new je1(this)).start();
    }

    public static /* synthetic */ void U0(FaceToFace2Activity faceToFace2Activity, String str, cj2 cj2Var) {
        faceToFace2Activity.F2(str, cj2Var);
    }

    private void U1() {
        PackageUsageModel packageUsageModelG;
        try {
            if (this.F == 2) {
                packageUsageModelG = zo3.f();
                this.t0.setServiceType(yo3.a);
            } else {
                packageUsageModelG = zo3.g();
                this.t0.setServiceType(yo3.b);
            }
            if (packageUsageModelG == null || packageUsageModelG.getUsedTranslateDuration() <= 0) {
                return;
            }
            new m42().P(packageUsageModelG);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void V0(FaceToFace2Activity faceToFace2Activity, int i) {
        faceToFace2Activity.w2(i);
    }

    public static /* synthetic */ void W0(FaceToFace2Activity faceToFace2Activity, View view) {
        faceToFace2Activity.t2(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void W1() {
        this.g0 = findViewById(R.id.h);
        this.g0.setLayoutManager(new LinearLayoutManager(this));
        vd1 vd1Var = new vd1(this, this.i0);
        this.h0 = vd1Var;
        this.g0.setAdapter(vd1Var);
        this.h0.J(new ae1(this));
        this.h0.K(new le1(this));
    }

    public static /* synthetic */ void X0(FaceToFace2Activity faceToFace2Activity, View view) {
        faceToFace2Activity.i2(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void X1() {
        this.F = getIntent().getIntExtra(RtspHeaders.Values.MODE, 2);
        this.m0 = (cj2) getIntent().getSerializableExtra("left");
        this.n0 = (cj2) getIntent().getSerializableExtra("right");
        if (this.m0 == null) {
            this.m0 = ej2.T();
        }
        cj2 cj2VarQ = this.n0;
        if (cj2VarQ == null) {
            cj2VarQ = ej2.q();
            this.n0 = cj2VarQ;
        }
        PackageUsageModel packageUsageModel = this.t0;
        if (packageUsageModel != null) {
            packageUsageModel.setSourceLanguage(cj2VarQ.getTranslateCode());
            this.t0.setTargetLanguage(this.m0.getTranslateCode());
        }
        ImageView imageView = (ImageView) findViewById(R.id.z);
        this.J = (ImageView) findViewById(R.id.G6);
        this.Z = (TextView) findViewById(R.id.J6);
        this.G = (ImageView) findViewById(R.id.y1);
        this.H = (ImageView) findViewById(R.id.Q1);
        ImageView imageView2 = (ImageView) findViewById(R.id.l1);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.j4);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.Y3);
        this.S = (TextView) findViewById(R.id.O7);
        this.T = (TextView) findViewById(R.id.N7);
        this.U = (TextView) findViewById(R.id.Z8);
        this.R = (LinearLayout) findViewById(R.id.M3);
        this.Q = (LinearLayout) findViewById(R.id.Y4);
        this.e0 = (TextView) findViewById(R.id.h9);
        this.c0 = (TextView) findViewById(R.id.c9);
        this.d0 = (TextView) findViewById(R.id.f9);
        this.L = (ImageView) findViewById(R.id.o2);
        this.M = (ImageView) findViewById(R.id.p2);
        this.Q.setOnClickListener(new hf1(this));
        this.e0.setOnClickListener(new kf1(this));
        this.P = (LinearLayout) findViewById(R.id.O2);
        this.V = (TextView) findViewById(R.id.B8);
        this.W = (TextView) findViewById(R.id.C8);
        LinearLayout linearLayout3 = (LinearLayout) findViewById(R.id.i4);
        LinearLayout linearLayout4 = (LinearLayout) findViewById(R.id.a5);
        this.X = (TextView) findViewById(R.id.j8);
        this.Y = (TextView) findViewById(R.id.j9);
        this.I = (ImageView) findViewById(R.id.F1);
        this.K = (ImageView) findViewById(R.id.q2);
        this.N = (SoundWaveView) findViewById(R.id.Z5);
        V1();
        linearLayout3.setOnClickListener(new be1(this));
        linearLayout4.setOnClickListener(new ce1(this));
        LinearLayout linearLayout5 = (LinearLayout) findViewById(R.id.M2);
        this.O = linearLayout5;
        linearLayout5.setVisibility(8);
        TextView textView = (TextView) findViewById(R.id.w6);
        TextView textView2 = (TextView) findViewById(R.id.B6);
        textView.setOnClickListener(new de1(this));
        textView2.setOnClickListener(new ee1(this));
        this.Z.setOnClickListener(new fe1(this));
        this.S.setText(this.m0.getName());
        this.T.setText(this.n0.getName());
        this.X.setText(this.m0.getName());
        this.Y.setText(this.n0.getName());
        this.c0.setText(g85.k(this.m0.getName()));
        this.d0.setText(g85.k(this.n0.getName()));
        int i = this.F;
        ImageView imageView3 = this.G;
        if (i == 2) {
            imageView3.setImageResource(R.mipmap.u);
            this.H.setImageResource(R.mipmap.v);
            this.L.setImageResource(R.mipmap.u);
            this.M.setImageResource(R.mipmap.v);
            this.U.setText(getResources().getString(R.string.f0));
        } else {
            imageView3.setImageResource(R.mipmap.w);
            this.H.setImageResource(R.mipmap.t);
            this.L.setImageResource(R.mipmap.w);
            this.M.setImageResource(R.mipmap.t);
            this.U.setText(getResources().getString(R.string.e0));
        }
        linearLayout.setOnClickListener(new ge1(this));
        linearLayout2.setOnClickListener(new he1(this));
        imageView.setOnClickListener(new ie1(this));
        imageView2.setOnClickListener(new if1(this));
        this.J.setOnClickListener(new jf1(this));
    }

    public static /* synthetic */ void Y0(FaceToFace2Activity faceToFace2Activity, View view) {
        faceToFace2Activity.o2(view);
    }

    public static /* synthetic */ void Z0(FaceToFace2Activity faceToFace2Activity) {
        faceToFace2Activity.b2();
    }

    public static /* synthetic */ void a1(FaceToFace2Activity faceToFace2Activity) {
        faceToFace2Activity.Z1();
    }

    public static /* synthetic */ void b1(FaceToFace2Activity faceToFace2Activity) {
        faceToFace2Activity.h2();
    }

    private /* synthetic */ void b2() {
        this.g0.o1(this.i0.size() - 1);
    }

    public static /* synthetic */ void c1(FaceToFace2Activity faceToFace2Activity, View view) {
        faceToFace2Activity.r2(view);
    }

    private /* synthetic */ void c2() {
        this.h0.l();
        if (this.i0.size() > 1) {
            this.g0.post(new ue1(this));
        }
    }

    public static /* synthetic */ void d1(FaceToFace2Activity faceToFace2Activity) {
        faceToFace2Activity.E2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void d2() {
        try {
            this.i0.clear();
            List<FaceDialogueModel> all = this.o0.getAll();
            if (all != null && !all.isEmpty()) {
                this.i0.addAll(all);
            }
            runOnUiThread(new oe1(this));
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public static /* synthetic */ void e1(FaceToFace2Activity faceToFace2Activity) {
        faceToFace2Activity.Q1();
    }

    public static /* synthetic */ void f1(FaceToFace2Activity faceToFace2Activity, View view) {
        faceToFace2Activity.m2(view);
    }

    public static /* synthetic */ void g1(FaceToFace2Activity faceToFace2Activity, List list) {
        faceToFace2Activity.v2(list);
    }

    public static /* synthetic */ void h1(FaceToFace2Activity faceToFace2Activity, View view) {
        faceToFace2Activity.n2(view);
    }

    public static /* synthetic */ void i1(FaceToFace2Activity faceToFace2Activity, View view) {
        faceToFace2Activity.l2(view);
    }

    private /* synthetic */ void i2(View view) {
        new Thread(new ke1(this, this.h0.F())).start();
    }

    public static /* synthetic */ void j1(FaceToFace2Activity faceToFace2Activity) {
        faceToFace2Activity.I2();
    }

    private /* synthetic */ void j2(View view) {
        this.h0.L();
    }

    public static /* synthetic */ void k1(FaceToFace2Activity faceToFace2Activity) {
        faceToFace2Activity.y2();
    }

    private /* synthetic */ void k2(View view) {
        this.O.setVisibility(8);
        this.P.setVisibility(0);
        this.Z.setVisibility(8);
        this.J.setVisibility(0);
        vd1 vd1Var = this.h0;
        if (vd1Var != null) {
            vd1Var.N(false);
            this.h0.E();
        }
    }

    public static /* synthetic */ void l1(FaceToFace2Activity faceToFace2Activity, int i) {
        faceToFace2Activity.Y1(i);
    }

    private /* synthetic */ void l2(View view) {
        L2(true);
    }

    public static /* synthetic */ void m1(FaceToFace2Activity faceToFace2Activity) {
        faceToFace2Activity.u2();
    }

    public static /* synthetic */ void n1(FaceToFace2Activity faceToFace2Activity) {
        faceToFace2Activity.P1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void n2(View view) {
        finish();
    }

    public static /* synthetic */ void o1(FaceToFace2Activity faceToFace2Activity, v2 v2Var) {
        faceToFace2Activity.A2(v2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void o2(View view) {
        if (this.j0) {
            r05.g(getString(R.string.E2));
            return;
        }
        this.k0 = !this.k0;
        O2();
        boolean z = this.k0;
        int i = this.F;
        if (!z) {
            ImageView imageView = this.L;
            if (i == 2) {
                imageView.setImageResource(R.mipmap.u);
                this.M.setImageResource(R.mipmap.v);
            } else {
                imageView.setImageResource(R.mipmap.w);
                this.M.setImageResource(R.mipmap.t);
            }
        } else if (i == 2) {
            this.L.setImageResource(R.mipmap.v);
            this.M.setImageResource(R.mipmap.u);
        } else {
            this.M.setImageResource(R.mipmap.w);
            this.L.setImageResource(R.mipmap.t);
        }
        new Handler().postDelayed(new ne1(this), 600L);
    }

    public static /* synthetic */ void p1(FaceToFace2Activity faceToFace2Activity) {
        faceToFace2Activity.c2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void p2(View view) {
        if (this.D0 || this.E0) {
            return;
        }
        Intent intent = new Intent((Context) this, (Class<?>) FaceToFaceActivity.class);
        intent.putExtra("left", this.m0);
        intent.putExtra("right", this.n0);
        intent.putExtra(RtspHeaders.Values.MODE, this.F);
        startActivity(intent);
        finish();
    }

    public static /* synthetic */ void q1(FaceToFace2Activity faceToFace2Activity) {
        faceToFace2Activity.a2();
    }

    private /* synthetic */ void q2(View view) {
        N1(true);
    }

    public static /* synthetic */ void r1(FaceToFace2Activity faceToFace2Activity, View view) {
        faceToFace2Activity.k2(view);
    }

    private /* synthetic */ void r2(View view) {
        N1(false);
    }

    public static /* synthetic */ void s1(FaceToFace2Activity faceToFace2Activity, View view, float[] fArr, FaceDialogueModel faceDialogueModel) {
        faceToFace2Activity.f2(view, fArr, faceDialogueModel);
    }

    private /* synthetic */ void s2(View view) {
        M2(0);
    }

    public static /* synthetic */ void t1(FaceToFace2Activity faceToFace2Activity, View view) {
        faceToFace2Activity.B2(view);
    }

    private /* synthetic */ void t2(View view) {
        M2(1);
    }

    public static /* bridge */ /* synthetic */ FaceDialogueModel u1(FaceToFace2Activity faceToFace2Activity) {
        return faceToFace2Activity.F0;
    }

    public static /* bridge */ /* synthetic */ int v1(FaceToFace2Activity faceToFace2Activity) {
        return faceToFace2Activity.s0;
    }

    public static /* bridge */ /* synthetic */ boolean w1(FaceToFace2Activity faceToFace2Activity) {
        return faceToFace2Activity.D0;
    }

    public static /* bridge */ /* synthetic */ boolean x1(FaceToFace2Activity faceToFace2Activity) {
        return faceToFace2Activity.E0;
    }

    public static /* bridge */ /* synthetic */ cj2 y1(FaceToFace2Activity faceToFace2Activity) {
        return faceToFace2Activity.m0;
    }

    public static /* bridge */ /* synthetic */ List z1(FaceToFace2Activity faceToFace2Activity) {
        return faceToFace2Activity.i0;
    }

    public final /* synthetic */ void A2(v2 v2Var) {
        Intent intentA;
        cj2 cj2Var;
        if (v2Var.b() != -1 || (intentA = v2Var.a()) == null || (cj2Var = (cj2) intentA.getSerializableExtra("language")) == null) {
            return;
        }
        if (intentA.getBooleanExtra("side", true)) {
            ej2.o0(cj2Var);
            this.m0 = cj2Var;
            this.S.setText(cj2Var.getName());
            this.X.setText(cj2Var.getName());
            this.c0.setText(g85.k(cj2Var.getName()));
            PackageUsageModel packageUsageModel = this.t0;
            if (packageUsageModel != null) {
                packageUsageModel.setTargetLanguage(this.m0.getTranslateCode());
                return;
            }
            return;
        }
        ej2.h0(cj2Var);
        this.n0 = cj2Var;
        this.T.setText(cj2Var.getName());
        this.Y.setText(cj2Var.getName());
        this.d0.setText(g85.k(cj2Var.getName()));
        PackageUsageModel packageUsageModel2 = this.t0;
        if (packageUsageModel2 != null) {
            packageUsageModel2.setSourceLanguage(this.n0.getTranslateCode());
        }
    }

    public final /* synthetic */ void B2(View view) {
        O1();
    }

    public final /* synthetic */ void C2(View view) {
        P1();
    }

    public final /* synthetic */ void D2(String str, FaceDialogueModel faceDialogueModel) {
        us.o(str, faceDialogueModel.getSide());
        this.o0.insert(faceDialogueModel);
    }

    public final /* synthetic */ void E2() {
        V1();
    }

    public final /* synthetic */ void F2(String str, cj2 cj2Var) {
        ByteBuffer byteBufferQ = this.B0.Q(str, cj2Var.getSpeechCode());
        if (byteBufferQ == null || !this.E0) {
            return;
        }
        this.I0.b(this.K0, byteBufferQ.array(), 16000, new df1(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean H2() {
        mv4 mv4Var;
        try {
            if (!cl4.w(this)) {
                return false;
            }
            if (this.D0) {
                V1();
                return false;
            }
            if (this.E0 && (mv4Var = this.I0) != null) {
                mv4Var.d();
                V1();
                return false;
            }
            if (!this.H0) {
                cl4.E(this);
                this.H0 = true;
            }
            this.F0 = null;
            this.D0 = true;
            this.N.setVisibility(0);
            this.V.setVisibility(0);
            this.W.setVisibility(0);
            AudioRecord audioRecord = this.w0;
            if (audioRecord == null || audioRecord.getState() != 1) {
                R1();
                AudioRecord audioRecord2 = this.w0;
                if (audioRecord2 != null) {
                    if (audioRecord2.getState() != 1) {
                    }
                }
                return false;
            }
            this.w0.startRecording();
            P2();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K2() {
        try {
            if (this.r0 > p11.b) {
                p11.i(this, new af1(this), new bf1(this));
                this.u0.postDelayed(new cf1(this), 5000L);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void M1(int i, String str) {
        FaceDialogueModel faceDialogueModel = this.F0;
        if (faceDialogueModel == null) {
            FaceDialogueModel faceDialogueModel2 = new FaceDialogueModel();
            this.F0 = faceDialogueModel2;
            faceDialogueModel2.setMode(this.F);
            this.F0.setOriginText(str);
            this.F0.setSide(i);
            this.i0.add(this.F0);
        } else {
            faceDialogueModel.setOriginText(str);
        }
        G2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void M2(int i) {
        try {
            if (!ar3.o(this)) {
                ar3.x(this);
                return;
            }
            if (H2()) {
                cl4.y(this, true);
                if (this.l0) {
                    N1(false);
                }
                String name = "";
                if (i == 1) {
                    this.K.setImageResource(R.mipmap.m);
                    TextView textView = this.W;
                    StringBuilder sb = new StringBuilder();
                    sb.append(getString(R.string.S1));
                    cj2 cj2Var = this.n0;
                    if (cj2Var != null) {
                        name = cj2Var.getName();
                    }
                    sb.append(name);
                    textView.setText(sb.toString());
                    this.B0 = new rz2(new String[]{this.n0.getSpeechCode()});
                } else {
                    this.I.setImageResource(R.mipmap.m);
                    TextView textView2 = this.W;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(getString(R.string.S1));
                    cj2 cj2Var2 = this.m0;
                    if (cj2Var2 != null) {
                        name = cj2Var2.getName();
                    }
                    sb2.append(name);
                    textView2.setText(sb2.toString());
                    this.B0 = new rz2(new String[]{this.m0.getSpeechCode()});
                }
                PushAudioInputStream pushAudioInputStreamCreate = PushAudioInputStream.create();
                this.C0 = pushAudioInputStreamCreate;
                this.B0.K(pushAudioInputStreamCreate, new FaceToFace2Activity$c(this, i));
                N2();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N1(boolean z) {
        this.l0 = z;
        if (z) {
            ca.c(this.Q);
            ca.d(this.R);
        } else {
            ca.c(this.R);
            ca.d(this.Q);
        }
        runOnUiThread(new pe1(this));
    }

    public final void Q1() {
        int i;
        TextView textView = this.U;
        Resources resources = getResources();
        int i2 = this.F;
        boolean z = this.k0;
        if (i2 == 2) {
            i = z ? R.string.h0 : R.string.f0;
        } else {
            i = z ? R.string.g0 : R.string.e0;
        }
        textView.setText(resources.getString(i));
    }

    public void Q2() {
        S2();
        this.D0 = false;
        Thread thread = this.G0;
        if (thread != null) {
            try {
                thread.join(500L);
            } catch (InterruptedException unused) {
            }
            this.G0 = null;
        }
        PushAudioInputStream pushAudioInputStream = this.C0;
        if (pushAudioInputStream != null) {
            pushAudioInputStream.close();
            this.C0 = null;
        }
    }

    public final synchronized void R2() {
        AudioRecord audioRecord = this.w0;
        if (audioRecord != null) {
            try {
                audioRecord.stop();
            } catch (Exception unused) {
            }
            try {
                this.w0.release();
            } catch (Exception unused2) {
            }
            this.w0 = null;
        }
    }

    public final void S1() {
        if (this.F == 2) {
            new Thread(new ef1(this)).start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T2(FaceDialogueModel faceDialogueModel, cj2 cj2Var, cj2 cj2Var2) {
        try {
            String strB = new n35().b(faceDialogueModel.getOriginText(), cj2Var.getTranslateCode(), cj2Var2.getTranslateCode());
            if (strB == null || strB.trim().isEmpty()) {
                return;
            }
            faceDialogueModel.setTranslateText(strB);
            new Thread(new ye1(this, strB, faceDialogueModel)).start();
            G2();
            boolean zEqualsIgnoreCase = this.m0.getTranslateCode().equalsIgnoreCase(cj2Var.getTranslateCode());
            if (this.F == 2) {
                boolean z = this.k0;
                if (zEqualsIgnoreCase) {
                    this.K0 = z ? 1 : 2;
                } else {
                    this.K0 = z ? 2 : 1;
                }
            } else {
                this.K0 = -1;
                boolean z2 = this.k0;
                if (zEqualsIgnoreCase) {
                    boolean z3 = this.J0;
                    if (z2) {
                        if (z3) {
                            this.J0 = false;
                            cl4.I(this);
                        }
                    } else if (!z3) {
                        this.J0 = true;
                        cl4.H(this);
                    }
                } else {
                    boolean z4 = this.J0;
                    if (z2) {
                        if (!z4) {
                            this.J0 = true;
                            cl4.H(this);
                        }
                    } else if (z4) {
                        this.J0 = false;
                        cl4.I(this);
                    }
                }
            }
            new Thread(new ze1(this, strB, cj2Var2)).start();
        } catch (Exception e) {
            e.toString();
            V1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V1() {
        runOnUiThread(new me1(this));
        this.D0 = false;
        this.E0 = false;
        Q2();
    }

    public final /* synthetic */ void Y1(int i) {
        this.g0.x1(i);
    }

    public final /* synthetic */ void Z1() {
        int size = this.i0.size() - 1;
        if (size >= 0) {
            this.g0.post(new ve1(this, size));
        } else {
            this.h0.l();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void a2() {
        try {
            AudioManager audioManager = (AudioManager) getSystemService("audio");
            audioManager.stopBluetoothSco();
            audioManager.setBluetoothScoOn(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void e2() {
        this.I.setImageResource(R.mipmap.p0);
        this.K.setImageResource(R.mipmap.p0);
        this.N.setVisibility(8);
        this.V.setVisibility(8);
        this.W.setVisibility(8);
    }

    public final /* synthetic */ void f2(View view, float[] fArr, FaceDialogueModel faceDialogueModel) {
        this.h0.N(true);
        this.h0.l();
        this.P.setVisibility(8);
        this.O.setVisibility(0);
        this.J.setVisibility(8);
        this.Z.setVisibility(0);
        if (this.l0) {
            return;
        }
        N1(true);
    }

    public final /* synthetic */ void g2(int i) {
        this.g0.x1(i);
    }

    public final /* synthetic */ void h2() {
        int size = this.i0.size() - 1;
        if (size >= 0) {
            this.g0.post(new xe1(this, size));
        }
    }

    public final /* synthetic */ void m2(View view) {
        L2(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        F0();
        setContentView(R.layout.v);
        X1();
        U1();
        W1();
        this.o0 = MyApplication.e.faceDialogueDao();
        T1();
        G2();
        J2();
        getWindow().addFlags(128);
        S1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onDestroy() {
        super.onDestroy();
        getWindow().clearFlags(128);
        new Thread(new ff1(this)).start();
        Q2();
        cl4.y(this, false);
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super/*bt1*/.onRequestPermissionsResult(i, strArr, iArr);
        ar3.v(i, strArr, iArr);
    }

    public final /* synthetic */ void u2() {
        this.O.setVisibility(8);
        this.P.setVisibility(0);
        this.Z.setVisibility(8);
        this.J.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void v2(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.o0.delete((FaceDialogueModel) it.next());
        }
        this.h0.N(false);
        T1();
        runOnUiThread(new te1(this));
    }

    public final /* synthetic */ void w2(int i) {
        this.g0.x1(i);
    }

    public final /* synthetic */ void x2() {
        int size = this.i0.size() - 1;
        vd1 vd1Var = this.h0;
        if (size < 0) {
            vd1Var.l();
        } else {
            vd1Var.G(size);
            this.g0.post(new re1(this, size));
        }
    }

    public final /* synthetic */ void y2() {
        int i = this.r0;
        if (i > 0) {
            PackageUsageModel packageUsageModel = this.t0;
            if (packageUsageModel == null) {
                new m42().N(this.r0, 0, 0);
            } else {
                packageUsageModel.setUsedTranslateDuration(i - this.s0);
                new m42().P(this.t0);
            }
        }
    }

    public final /* synthetic */ void z2(float f) {
        this.N.a(f);
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i) {
    }
}
