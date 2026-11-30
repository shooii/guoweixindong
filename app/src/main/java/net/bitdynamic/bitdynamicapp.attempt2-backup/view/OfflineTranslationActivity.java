package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.media.AudioAttributes.Builder;
import android.media.AudioFormat.Builder;
import android.media.AudioRecord;
import android.media.AudioTrack;
import android.media.AudioTrack.Builder;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout.LayoutParams;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.m;
import defpackage.ak3;
import defpackage.ar3;
import defpackage.bk3;
import defpackage.cj2;
import defpackage.ck3;
import defpackage.cl4;
import defpackage.dk3;
import defpackage.ej2;
import defpackage.ek3;
import defpackage.fj3;
import defpackage.fk3;
import defpackage.gh5$l;
import defpackage.gj2;
import defpackage.gj3;
import defpackage.gk3;
import defpackage.hj3;
import defpackage.hk3;
import defpackage.ih4;
import defpackage.ij3;
import defpackage.ik3;
import defpackage.jj3;
import defpackage.jk3;
import defpackage.kj3;
import defpackage.kk3;
import defpackage.lj3;
import defpackage.lk3;
import defpackage.mj3;
import defpackage.mk3;
import defpackage.nj3;
import defpackage.nk3;
import defpackage.oj3;
import defpackage.ok3;
import defpackage.oo;
import defpackage.p11;
import defpackage.pj3;
import defpackage.pk3;
import defpackage.qj3;
import defpackage.qk3;
import defpackage.r05;
import defpackage.rj3;
import defpackage.rk3;
import defpackage.sj3;
import defpackage.sk3;
import defpackage.tj3;
import defpackage.tk3;
import defpackage.uj3;
import defpackage.vd1;
import defpackage.vj3;
import defpackage.wj3;
import defpackage.xj3;
import defpackage.yj3;
import defpackage.zj3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.bitdynamic.bitdynamicapp.BleServices;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.MyMediaProjectionService;
import net.bitdynamic.bitdynamicapp.R.drawable;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.mipmap;
import net.bitdynamic.bitdynamicapp.R.string;
import net.bitdynamic.bitdynamicapp.component.VoiceWaveView;
import net.bitdynamic.bitdynamicapp.db.dao.FaceDialogueDao;
import net.bitdynamic.bitdynamicapp.model.FaceDialogueModel;
import net.bitdynamic.bitdynamicapp.model.SherpaModelInfo;
import net.bitdynamic.bitdynamicapp.translate.OfflineTranslation;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class OfflineTranslationActivity extends oo {
    public static Handler D0;
    public d3 F;
    public RecyclerView G;
    public vd1 H;
    public LinearLayout J;
    public LinearLayout K;
    public LinearLayout L;
    public LinearLayout M;
    public LinearLayout N;
    public LinearLayout O;
    public int P;
    public int Q;
    public ImageView S;
    public ImageView T;
    public TextView U;
    public TextView V;
    public TextView W;
    public TextView X;
    public LinearLayout Y;
    public LinearLayout Z;
    public cj2 c0;
    public cj2 d0;
    public TextView e0;
    public TextView f0;
    public VoiceWaveView g0;
    public View h0;
    public View i0;
    public FaceDialogueDao o0;
    public volatile AudioRecord r0;
    public int v0;
    public Thread w0;
    public final List I = new ArrayList();
    public boolean R = false;
    public Dialog j0 = null;
    public volatile boolean k0 = false;
    public int l0 = 0;
    public final int m0 = 4;
    public volatile boolean n0 = false;
    public final Handler p0 = new Handler(Looper.getMainLooper());
    public final ExecutorService q0 = Executors.newSingleThreadExecutor();
    public final int s0 = 16000;
    public final int t0 = 16;
    public final int u0 = 2;
    public volatile boolean x0 = false;
    public zz3 y0 = null;
    public volatile OfflineTranslationActivity$c z0 = null;
    public volatile SherpaModelInfo A0 = null;
    public volatile boolean B0 = false;
    public int C0 = -1;

    /* JADX WARN: Multi-variable type inference failed */
    private void F2() {
        runOnUiThread(new rj3(this));
    }

    private void I2() {
        AudioRecord audioRecord;
        synchronized (this) {
            audioRecord = this.r0;
        }
        try {
            try {
                Process.setThreadPriority(-16);
                short[] sArr = new short[1600];
                while (this.x0 && audioRecord != null && audioRecord == this.r0) {
                    try {
                        if (audioRecord.getRecordingState() == 3) {
                            int i = audioRecord.read(sArr, 0, 1600);
                            if (!this.x0 || audioRecord != this.r0) {
                                break;
                                break;
                            }
                            if (i <= 0) {
                                SystemClock.sleep(10L);
                            } else if (this.n0 && this.y0 != null) {
                                float[] fArr = new float[i];
                                for (int i2 = 0; i2 < i; i2++) {
                                    fArr[i2] = sArr[i2] / 32768.0f;
                                }
                                this.y0.c(fArr);
                                this.g0.b(sArr, i);
                            }
                        } else {
                            SystemClock.sleep(10L);
                        }
                    } catch (Exception e) {
                        e.getMessage();
                        e.printStackTrace();
                    }
                }
                if (audioRecord == null || audioRecord != this.r0) {
                    return;
                }
            } catch (Throwable th) {
                if (audioRecord != null && audioRecord == this.r0) {
                    W2();
                }
                throw th;
            }
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            if (audioRecord == null || audioRecord != this.r0) {
                return;
            }
        }
        W2();
    }

    public static /* synthetic */ void J0(OfflineTranslationActivity offlineTranslationActivity, int i) {
        offlineTranslationActivity.v2(i);
    }

    private void J2() {
        this.F = V(new c3(), new nk3(this));
    }

    public static /* synthetic */ gh5 K0(View view, gh5 gh5Var) {
        s92 s92VarF = gh5Var.f(gh5$l.c());
        view.setPadding(s92VarF.a, s92VarF.b, s92VarF.c, s92VarF.d);
        return gh5Var;
    }

    public static /* synthetic */ void L0(OfflineTranslationActivity offlineTranslationActivity) {
        offlineTranslationActivity.g2();
    }

    public static /* synthetic */ void M0(OfflineTranslationActivity offlineTranslationActivity, List list) {
        offlineTranslationActivity.e2(list);
    }

    private void M1() {
        try {
            W2();
            int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
            this.v0 = minBufferSize;
            int i = minBufferSize * 4;
            this.r0 = new AudioRecord(7, 16000, 16, 2, i);
            if (this.r0.getState() != 1) {
                this.r0 = new AudioRecord(1, 16000, 16, 2, i);
            }
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void N0(OfflineTranslationActivity offlineTranslationActivity, OfflineTranslationActivity$c offlineTranslationActivity$c) {
        offlineTranslationActivity.b2(offlineTranslationActivity$c);
    }

    private void N1() {
        new Thread(new ck3(this)).start();
    }

    public static /* synthetic */ void O0(OfflineTranslationActivity offlineTranslationActivity) {
        offlineTranslationActivity.C2();
    }

    private void O1() {
        D0 = new OfflineTranslationActivity$b(this, Looper.getMainLooper());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void O2(boolean z) {
        Intent intent = new Intent((Context) this, (Class<?>) LanguageActivity.class);
        intent.putExtra("side", z);
        intent.putExtra("isOffline", true);
        this.F.a(intent);
    }

    public static /* synthetic */ void P0(OfflineTranslationActivity offlineTranslationActivity) {
        offlineTranslationActivity.r2();
    }

    public static /* synthetic */ void Q0(OfflineTranslationActivity offlineTranslationActivity, boolean z) {
        offlineTranslationActivity.a2(z);
    }

    private void Q2() {
        try {
            Thread thread = this.w0;
            if (thread != null) {
                this.w0 = null;
                try {
                    thread.join(200L);
                } catch (InterruptedException unused) {
                }
            }
            Thread thread2 = new Thread(new gk3(this), "AudioRecordThread");
            this.w0 = thread2;
            thread2.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void R0(OfflineTranslationActivity offlineTranslationActivity, View view) {
        offlineTranslationActivity.o2(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void R1() {
        runOnUiThread(new nj3(this));
    }

    public static /* synthetic */ void S0(OfflineTranslationActivity offlineTranslationActivity) {
        offlineTranslationActivity.f2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void S1() {
        RecyclerView recyclerViewFindViewById = findViewById(R.id.A5);
        this.G = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(this));
        vd1 vd1Var = new vd1(this, this.I);
        this.H = vd1Var;
        this.G.setAdapter(vd1Var);
        this.G.setItemAnimator((RecyclerView.m) null);
        this.G.k(new OfflineTranslationActivity$a(this));
        this.H.K(new ok3(this));
        this.H.J(new pk3(this));
        this.G.addOnLayoutChangeListener(new qk3(this));
    }

    public static /* synthetic */ void T0(OfflineTranslationActivity offlineTranslationActivity, View view) {
        offlineTranslationActivity.p2(view);
    }

    public static /* synthetic */ boolean U0(OfflineTranslationActivity offlineTranslationActivity, int i, View view, MotionEvent motionEvent) {
        return offlineTranslationActivity.A2(i, view, motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void U2() {
        Intent intent = new Intent((Context) this, (Class<?>) BleServices.class);
        intent.setAction("ACTION_STOP_RECORD");
        startService(intent);
    }

    public static /* synthetic */ void V0(OfflineTranslationActivity offlineTranslationActivity, int i) {
        offlineTranslationActivity.h2(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void V1() {
        findViewById(R.id.S0).setOnClickListener(new rk3(this));
        this.M = (LinearLayout) findViewById(R.id.X4);
        this.L = (LinearLayout) findViewById(R.id.w3);
        this.W = (TextView) findViewById(R.id.U7);
        this.X = (TextView) findViewById(R.id.J8);
        this.U = (TextView) findViewById(R.id.R7);
        this.V = (TextView) findViewById(R.id.G8);
        this.Y = (LinearLayout) findViewById(R.id.P3);
        this.Z = (LinearLayout) findViewById(R.id.z4);
        this.Y.setOnClickListener(new sk3(this));
        this.Z.setOnClickListener(new tk3(this));
        this.c0 = ej2.p();
        this.d0 = ej2.o();
        cj2 cj2Var = this.c0;
        if (cj2Var != null) {
            this.U.setText(cj2Var.getName());
            this.W.setText(this.c0.getName());
        }
        cj2 cj2Var2 = this.d0;
        if (cj2Var2 != null) {
            this.V.setText(cj2Var2.getName());
            this.X.setText(this.d0.getName());
        }
        P1();
        this.S = (ImageView) findViewById(R.id.x1);
        this.T = (ImageView) findViewById(R.id.P1);
        this.e0 = (TextView) findViewById(R.id.B8);
        this.f0 = (TextView) findViewById(R.id.C8);
        this.g0 = (VoiceWaveView) findViewById(R.id.Z5);
        this.N = (LinearLayout) findViewById(R.id.K2);
        this.O = (LinearLayout) findViewById(R.id.r4);
        R1();
        C1();
        this.h0 = D1();
        this.i0 = D1();
        K2(findViewById(R.id.S3), 0);
        K2(findViewById(R.id.C4), 1);
        this.K = (LinearLayout) findViewById(R.id.O2);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.M2);
        this.J = linearLayout;
        linearLayout.setVisibility(8);
        findViewById(R.id.w6).setOnClickListener(new hj3(this));
        findViewById(R.id.B6).setOnClickListener(new ij3(this));
        findViewById(R.id.J6).setOnClickListener(new jj3(this));
        cl4.y(this, true);
    }

    public static /* synthetic */ void W0(OfflineTranslationActivity offlineTranslationActivity, View view) {
        offlineTranslationActivity.B2(view);
    }

    public static boolean W1(boolean z, int i) {
        return z ^ (i == 1);
    }

    private synchronized void W2() {
        if (this.r0 != null) {
            try {
                this.r0.stop();
            } catch (Exception unused) {
            }
            try {
                this.r0.release();
            } catch (Exception unused2) {
            }
            this.r0 = null;
        }
    }

    public static /* synthetic */ void X0(OfflineTranslationActivity offlineTranslationActivity) {
        offlineTranslationActivity.w2();
    }

    public static /* synthetic */ void Y0(OfflineTranslationActivity offlineTranslationActivity, String str, OfflineTranslationActivity$c offlineTranslationActivity$c) {
        offlineTranslationActivity.Z1(str, offlineTranslationActivity$c);
    }

    public static /* synthetic */ void Z0(OfflineTranslationActivity offlineTranslationActivity, v2 v2Var) {
        offlineTranslationActivity.z2(v2Var);
    }

    public static /* synthetic */ void a1(OfflineTranslationActivity offlineTranslationActivity) {
        offlineTranslationActivity.i2();
    }

    public static /* synthetic */ void b1(OfflineTranslationActivity offlineTranslationActivity, OfflineTranslationActivity$c offlineTranslationActivity$c, String str) {
        offlineTranslationActivity.D2(offlineTranslationActivity$c, str);
    }

    public static /* synthetic */ void c1(OfflineTranslationActivity offlineTranslationActivity, int i, int i2, String str, FaceDialogueModel faceDialogueModel) {
        offlineTranslationActivity.d2(i, i2, str, faceDialogueModel);
    }

    public static /* synthetic */ void d1(OfflineTranslationActivity offlineTranslationActivity) {
        offlineTranslationActivity.I2();
    }

    public static /* synthetic */ void e1(OfflineTranslationActivity offlineTranslationActivity) {
        offlineTranslationActivity.L1();
    }

    public static /* synthetic */ void f1(OfflineTranslationActivity offlineTranslationActivity, int i) {
        offlineTranslationActivity.y2(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void f2() {
        try {
            runOnUiThread(new qj3(this, this.o0.getByMode(4)));
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public static /* synthetic */ void g1(OfflineTranslationActivity offlineTranslationActivity, View view) {
        offlineTranslationActivity.Y1(view);
    }

    public static /* synthetic */ void h1(OfflineTranslationActivity offlineTranslationActivity, SherpaModelInfo sherpaModelInfo) {
        offlineTranslationActivity.m2(sherpaModelInfo);
    }

    public static /* synthetic */ void i1(OfflineTranslationActivity offlineTranslationActivity, int i) {
        offlineTranslationActivity.x2(i);
    }

    private /* synthetic */ void i2() {
        int size = this.I.size() - 1;
        if (size >= 0) {
            this.G.post(new ak3(this, size));
        }
    }

    public static /* synthetic */ void j1(OfflineTranslationActivity offlineTranslationActivity, int i) {
        offlineTranslationActivity.k2(i);
    }

    private /* synthetic */ void j2(View view, float[] fArr, FaceDialogueModel faceDialogueModel) {
        this.H.N(true);
        this.H.l();
        this.K.setVisibility(8);
        this.J.setVisibility(0);
    }

    public static /* synthetic */ void k1(OfflineTranslationActivity offlineTranslationActivity, OfflineTranslationActivity$c offlineTranslationActivity$c, String str) {
        offlineTranslationActivity.X1(offlineTranslationActivity$c, str);
    }

    private /* synthetic */ void k2(int i) {
        this.G.o1(i);
    }

    public static /* synthetic */ void l1(OfflineTranslationActivity offlineTranslationActivity, View view) {
        offlineTranslationActivity.u2(view);
    }

    public static /* synthetic */ void m1(OfflineTranslationActivity offlineTranslationActivity, View view) {
        offlineTranslationActivity.t2(view);
    }

    public static /* synthetic */ void n1(OfflineTranslationActivity offlineTranslationActivity, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        offlineTranslationActivity.l2(view, i, i2, i3, i4, i5, i6, i7, i8);
    }

    private /* synthetic */ void n2(View view) {
        this.J.setVisibility(8);
        this.K.setVisibility(0);
        vd1 vd1Var = this.H;
        if (vd1Var != null) {
            vd1Var.N(false);
            this.H.E();
        }
    }

    public static /* synthetic */ void o1(OfflineTranslationActivity offlineTranslationActivity, int i) {
        offlineTranslationActivity.c2(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void o2(View view) {
        finish();
    }

    public static /* synthetic */ void p1(OfflineTranslationActivity offlineTranslationActivity, View view, float[] fArr, FaceDialogueModel faceDialogueModel) {
        offlineTranslationActivity.j2(view, fArr, faceDialogueModel);
    }

    private /* synthetic */ void p2(View view) {
        O2(true);
    }

    public static /* synthetic */ void q1(OfflineTranslationActivity offlineTranslationActivity) {
        offlineTranslationActivity.E1();
    }

    private /* synthetic */ void q2(View view) {
        O2(false);
    }

    public static /* synthetic */ void r1() {
        short[] sArr = new short[6615];
        int i = 0;
        while (i < 6615) {
            double d = ((double) i) / 44100.0d;
            sArr[i] = (short) ((Math.sin(11058.406140636072d * d) + (Math.sin(22116.812281272145d * d) * 0.3d)) * Math.exp((-d) * 14.0d) * (i > 6174 ? ((double) (6615 - i)) / 441.0d : 1.0d) * 32767.0d * 0.35d);
            i++;
        }
        AudioTrack audioTrackBuild = null;
        try {
            try {
                audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(4).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(44100).setChannelMask(4).build()).setTransferMode(0).setBufferSizeInBytes(13230).build();
                audioTrackBuild.write(sArr, 0, 6615);
                audioTrackBuild.play();
                SystemClock.sleep(210L);
            } catch (Throwable th) {
                if (audioTrackBuild != null) {
                    try {
                        audioTrackBuild.stop();
                    } catch (Exception unused) {
                    }
                    audioTrackBuild.release();
                }
                throw th;
            }
        } catch (Exception e) {
            e.getMessage();
            if (audioTrackBuild == null) {
                return;
            }
        }
        try {
            audioTrackBuild.stop();
        } catch (Exception unused2) {
        }
        audioTrackBuild.release();
    }

    public static /* synthetic */ void s1(OfflineTranslationActivity offlineTranslationActivity, View view) {
        offlineTranslationActivity.n2(view);
    }

    public static /* synthetic */ void t1(OfflineTranslationActivity offlineTranslationActivity, List list) {
        offlineTranslationActivity.s2(list);
    }

    private /* synthetic */ void t2(View view) {
        new Thread(new oj3(this, this.H.F())).start();
    }

    public static /* synthetic */ void u1(OfflineTranslationActivity offlineTranslationActivity, int i) {
        offlineTranslationActivity.E2(i);
    }

    private /* synthetic */ void u2(View view) {
        this.H.L();
    }

    public static /* synthetic */ void v1(OfflineTranslationActivity offlineTranslationActivity, View view) {
        offlineTranslationActivity.q2(view);
    }

    public static /* bridge */ /* synthetic */ boolean w1(OfflineTranslationActivity offlineTranslationActivity) {
        return offlineTranslationActivity.x0;
    }

    public static /* bridge */ /* synthetic */ boolean x1(OfflineTranslationActivity offlineTranslationActivity) {
        return offlineTranslationActivity.R;
    }

    public static /* bridge */ /* synthetic */ void y1(OfflineTranslationActivity offlineTranslationActivity) {
        offlineTranslationActivity.I1();
    }

    public static /* bridge */ /* synthetic */ void z1(OfflineTranslationActivity offlineTranslationActivity) {
        offlineTranslationActivity.X2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A1(OfflineTranslationActivity$c offlineTranslationActivity$c, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (offlineTranslationActivity$c.a.length() > 0 && str.charAt(0) < 128) {
            StringBuilder sb = offlineTranslationActivity$c.a;
            if (!Character.isWhitespace(sb.charAt(sb.length() - 1))) {
                offlineTranslationActivity$c.a.append(' ');
            }
        }
        offlineTranslationActivity$c.a.append(str);
        runOnUiThread(new fk3(this, offlineTranslationActivity$c, offlineTranslationActivity$c.a.toString()));
    }

    public final /* synthetic */ boolean A2(int i, View view, MotionEvent motionEvent) {
        boolean z = i == 1;
        View view2 = z ? this.i0 : this.h0;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            Y2();
            M2(view2, z ? this.T : this.S);
            N2(i);
            return true;
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        R2(view2);
        S2(i);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zz3 B1() {
        zz3 zz3VarF = fj3.h().f(this);
        if (zz3VarF == null) {
            this.y0 = null;
            this.B0 = false;
            return null;
        }
        if (!isFinishing() && !isDestroyed()) {
            this.y0 = zz3VarF;
            this.B0 = true;
        }
        return zz3VarF;
    }

    public final /* synthetic */ void B2(View view) {
        E1();
    }

    public final void C1() {
        View viewFindViewById = findViewById(R.id.m5);
        viewFindViewById.post(new mj3(this, viewFindViewById));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void C2() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        try {
            Dialog dialogG = p11.g(this, getString(R.string.I0), new kk3(this));
            this.j0 = dialogG;
            dialogG.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View D1() {
        View view = new View(this);
        int i = (int) ((getResources().getDisplayMetrics().density * 96.0f) + 0.5f);
        view.setBackgroundResource(R.drawable.b);
        view.setBackgroundTintList(ColorStateList.valueOf(1611052993));
        view.setVisibility(8);
        ((ViewGroup) findViewById(android.R.id.content)).addView(view, new FrameLayout.LayoutParams(i, i));
        return view;
    }

    public final /* synthetic */ void D2(OfflineTranslationActivity$c offlineTranslationActivity$c, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A1(offlineTranslationActivity$c, str);
    }

    public final void E1() {
        Dialog dialog = this.j0;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.j0.dismiss();
        this.j0 = null;
    }

    public final /* synthetic */ void E2(int i) {
        this.G.x1(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F1(OfflineTranslationActivity$c offlineTranslationActivity$c) {
        if (offlineTranslationActivity$c == null) {
            return;
        }
        runOnUiThread(new zj3(this, offlineTranslationActivity$c.a.toString().trim(), offlineTranslationActivity$c));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G1(boolean z) {
        runOnUiThread(new vj3(this, z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G2(int i) {
        runOnUiThread(new lk3(this, i));
    }

    public final void H1() {
        this.n0 = true;
        P2();
    }

    public final void H2() {
        new Thread(new xj3(), "StopTone").start();
    }

    public final void I1() {
        this.x0 = false;
        this.n0 = false;
        H2();
        R1();
        if (this.R) {
            this.N.setPadding(0, this.Q, 0, 0);
            int size = this.I.size() - 1;
            if (size >= 0) {
                this.G.o1(size);
            }
        }
        OfflineTranslationActivity$c offlineTranslationActivity$c = this.z0;
        this.z0 = null;
        if (offlineTranslationActivity$c == null) {
            return;
        }
        zz3 zz3Var = this.y0;
        if (zz3Var == null) {
            F1(offlineTranslationActivity$c);
        } else {
            zz3Var.g(new sj3(this, offlineTranslationActivity$c));
        }
    }

    public final void J1(int i, FaceDialogueModel faceDialogueModel, String str) {
        try {
            if (TextUtils.isEmpty(str) || this.q0.isShutdown()) {
                return;
            }
            this.q0.execute(new dk3(this, this.l0, i, str, faceDialogueModel));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void K1() {
        new Thread(new uj3(this), "OfflineAsrInit").start();
    }

    public final void K2(View view, int i) {
        view.setOnTouchListener(new kj3(this, i));
    }

    public final void L1() {
        G1(B1() != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L2() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        try {
            E1();
            runOnUiThread(new ek3(this));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void M2(View view, View view2) {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view2.getLocationOnScreen(iArr);
        findViewById(android.R.id.content).getLocationOnScreen(iArr2);
        FrameLayout.LayoutParams frameLayout$LayoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        view.setX((iArr[0] - iArr2[0]) + ((view2.getWidth() - frameLayout$LayoutParams.width) / 2.0f));
        view.setY((iArr[1] - iArr2[1]) + ((view2.getHeight() - frameLayout$LayoutParams.height) / 2.0f));
        view.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 0.7f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 0.7f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.6f);
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator[] objectAnimatorArr = {objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3};
        for (int i = 0; i < 3; i++) {
            ObjectAnimator objectAnimator = objectAnimatorArr[i];
            objectAnimator.setRepeatCount(-1);
            objectAnimator.setRepeatMode(2);
            objectAnimator.setDuration(1000L);
            objectAnimator.setInterpolator(new LinearInterpolator());
        }
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.start();
        view.setTag(animatorSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N2(int i) {
        if (!this.B0) {
            this.C0 = i;
            L2();
            Q1();
            return;
        }
        if (this.x0) {
            return;
        }
        if (!ar3.o(this)) {
            ar3.x(this);
            return;
        }
        this.C0 = -1;
        this.x0 = true;
        this.l0 = i;
        OfflineTranslationActivity$c offlineTranslationActivity$c = new OfflineTranslationActivity$c(null);
        this.z0 = offlineTranslationActivity$c;
        zz3 zz3Var = this.y0;
        if (zz3Var != null) {
            zz3Var.p(new yj3(this, offlineTranslationActivity$c));
        }
        this.f0.setVisibility(0);
        if (i == 1) {
            this.T.setImageResource(R.mipmap.m);
            TextView textView = this.f0;
            StringBuilder sb = new StringBuilder();
            sb.append(getString(R.string.S1));
            cj2 cj2Var = this.d0;
            sb.append(cj2Var != null ? cj2Var.getName() : "");
            textView.setText(sb.toString());
        } else {
            this.S.setImageResource(R.mipmap.m);
            TextView textView2 = this.f0;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getString(R.string.S1));
            cj2 cj2Var2 = this.c0;
            sb2.append(cj2Var2 != null ? cj2Var2.getName() : "");
            textView2.setText(sb2.toString());
        }
        this.g0.setVisibility(0);
        this.g0.e();
        this.e0.setVisibility(0);
        this.N.setPadding(0, this.P, 0, 0);
        this.R = true;
        H1();
    }

    public final void P1() {
        K1();
    }

    public void P2() {
        try {
            M1();
            if (this.r0 != null && this.r0.getState() == 1) {
                this.r0.startRecording();
                if (this.y0 == null) {
                    Q1();
                }
                Q2();
                U1();
                T1();
            }
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
    }

    public final synchronized void Q1() {
        if (this.y0 != null) {
            this.B0 = true;
            G1(true);
        } else {
            L2();
            new Thread(new uj3(this), "OfflineAsrInit").start();
        }
    }

    public final void R2(View view) {
        if (view.getTag() instanceof AnimatorSet) {
            ((AnimatorSet) view.getTag()).cancel();
        }
        view.setTag(null);
        view.setVisibility(8);
    }

    public final void S2(int i) {
        if (this.x0 && i == this.l0) {
            I1();
        }
    }

    public final void T1() {
        SherpaModelInfo sherpaModelInfo = this.A0;
        if (sherpaModelInfo == null || fj3.h().l(sherpaModelInfo.getModelType())) {
            return;
        }
        new Thread(new tj3(this, sherpaModelInfo), "TtsInit").start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T2() {
        Intent intent = new Intent((Context) this, (Class<?>) MyMediaProjectionService.class);
        intent.setAction("ACTION_STOP_MEDIA_PROJECTION");
        startService(intent);
    }

    public final boolean U1() {
        cj2 cj2Var = this.c0;
        boolean zR = fj3.r(cj2Var == null ? null : cj2Var.getTranslateCode());
        cj2 cj2Var2 = this.d0;
        boolean zR2 = fj3.r(cj2Var2 != null ? cj2Var2.getTranslateCode() : null);
        if (!zR && !zR2) {
            if (this.A0 != null && this.A0.getModelType() == 0) {
                return false;
            }
            this.A0 = fj3.e(false);
            Objects.toString(this.A0);
            return true;
        }
        cj2 cj2Var3 = W1(this.k0, this.l0) ? this.c0 : this.d0;
        if (cj2Var3 == null || TextUtils.isEmpty(cj2Var3.getTranslateCode())) {
            return false;
        }
        boolean zR3 = fj3.r(cj2Var3.getTranslateCode());
        if (this.A0 != null && this.A0.getModelType() == zR3) {
            return false;
        }
        this.A0 = fj3.e(zR3);
        Objects.toString(this.A0);
        return true;
    }

    public void V2() {
        try {
            this.x0 = false;
            Thread thread = this.w0;
            if (thread != null) {
                try {
                    thread.join(500L);
                } catch (InterruptedException unused) {
                }
                this.w0 = null;
            }
            zz3 zz3Var = this.y0;
            if (zz3Var != null) {
                zz3Var.f();
                this.y0.p((zz3$a) null);
                this.y0 = null;
            }
            U2();
            T2();
            BleServices.D();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void X1(OfflineTranslationActivity$c offlineTranslationActivity$c, String str) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        if (offlineTranslationActivity$c.b == null) {
            FaceDialogueModel faceDialogueModel = new FaceDialogueModel();
            offlineTranslationActivity$c.b = faceDialogueModel;
            faceDialogueModel.setMode(4);
            offlineTranslationActivity$c.b.setSide(this.l0);
            offlineTranslationActivity$c.b.setRecordTime(System.currentTimeMillis());
            this.I.add(offlineTranslationActivity$c.b);
        }
        offlineTranslationActivity$c.b.setOriginText(str);
        F2();
    }

    public final void X2() {
        this.R = false;
        this.N.setPadding(0, 0, 0, 0);
        int size = this.I.size() - 1;
        if (size >= 0) {
            this.G.post(new bk3(this, size));
        }
    }

    public final /* synthetic */ void Y1(View view) {
        int height = (view.getHeight() - view.getPaddingTop()) - view.getPaddingBottom();
        int width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        this.e0.setVisibility(0);
        this.g0.setVisibility(0);
        this.f0.setVisibility(0);
        this.O.measure(View.MeasureSpec.makeMeasureSpec(width, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = this.O.getMeasuredHeight();
        this.e0.setVisibility(8);
        this.g0.setVisibility(8);
        this.f0.setVisibility(8);
        int iMax = Math.max(0, (height / 2) - this.N.getHeight());
        this.Q = iMax;
        this.P = Math.max(0, iMax - measuredHeight);
        this.N.getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y2() {
        Vibrator vibrator = (Vibrator) getSystemService(Vibrator.class);
        if (vibrator != null) {
            vibrator.hasVibrator();
        }
        if (vibrator == null || !vibrator.hasVibrator()) {
            return;
        }
        vibrator.vibrate(VibrationEffect.createOneShot(50L, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void Z1(String str, OfflineTranslationActivity$c offlineTranslationActivity$c) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            FaceDialogueModel faceDialogueModel = offlineTranslationActivity$c.b;
            if (faceDialogueModel == null) {
                return;
            }
            J1(this.I.indexOf(faceDialogueModel), offlineTranslationActivity$c.b, str);
            return;
        }
        FaceDialogueModel faceDialogueModel2 = offlineTranslationActivity$c.b;
        if (faceDialogueModel2 != null) {
            this.I.remove(faceDialogueModel2);
            F2();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void a2(boolean z) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        if (z) {
            this.C0 = -1;
        } else {
            r05.c(this, "init failed, tap again to retry");
            I1();
        }
        E1();
    }

    public final /* synthetic */ void b2(OfflineTranslationActivity$c offlineTranslationActivity$c) {
        F1(offlineTranslationActivity$c);
    }

    public final /* synthetic */ void c2(int i) {
        this.H.M(true);
        this.H.G(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void d2(int i, int i2, String str, FaceDialogueModel faceDialogueModel) {
        ih4 ih4VarJ;
        OfflineTranslation offlineTranslationC = OfflineTranslation.c();
        if (!offlineTranslationC.e() && !offlineTranslationC.d(this)) {
            runOnUiThread(new hk3(this));
            return;
        }
        boolean zW1 = W1(this.k0, i);
        String translateCode = (zW1 ? this.d0 : this.c0).getTranslateCode();
        String translateCode2 = (zW1 ? this.c0 : this.d0).getTranslateCode();
        String strC = gj2.c(translateCode);
        String strC2 = gj2.c(translateCode2);
        String.format("Translating from %s to %s", strC, strC2);
        runOnUiThread(new ik3(this, i2));
        String strF = offlineTranslationC.f(strC, strC2, str, new jk3(this, new StringBuilder(), faceDialogueModel));
        faceDialogueModel.setTranslateText(strF);
        this.o0.insert(faceDialogueModel);
        G2(i2);
        SherpaModelInfo sherpaModelInfo = this.A0;
        if (sherpaModelInfo == null || (ih4VarJ = fj3.h().j(sherpaModelInfo.getModelType())) == null) {
            return;
        }
        ih4VarJ.p(translateCode2, strF, i);
    }

    public final /* synthetic */ void e2(List list) {
        this.I.clear();
        if (list != null) {
            this.I.addAll(list);
        }
        this.H.l();
        if (this.I.size() > 1) {
            this.G.o1(this.I.size() - 1);
        }
    }

    public final /* synthetic */ void g2() {
        this.S.setImageResource(R.mipmap.p0);
        this.T.setImageResource(R.mipmap.p0);
        this.g0.setVisibility(8);
        this.e0.setVisibility(8);
        this.f0.setVisibility(8);
    }

    public final /* synthetic */ void h2(int i) {
        this.G.x1(i);
    }

    public final /* synthetic */ void l2(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int size = this.I.size() - 1;
        if (size < 0) {
            return;
        }
        View viewC = this.G.getLayoutManager().C(size);
        if (viewC == null || viewC.getTop() < 0 || viewC.getBottom() > this.G.getHeight()) {
            this.G.post(new lj3(this, size));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void m2(SherpaModelInfo sherpaModelInfo) {
        fj3.h().g(getApplicationContext(), sherpaModelInfo);
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e61.a(this);
        setContentView(R.layout.I);
        va5.o0(findViewById(R.id.m5), new gj3());
        V1();
        S1();
        this.o0 = MyApplication.e.faceDialogueDao();
        N1();
        F2();
        J2();
        O1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onDestroy() {
        super.onDestroy();
        cl4.y(this, false);
        V2();
        E1();
        D0 = null;
        this.p0.removeCallbacksAndMessages(null);
        this.q0.shutdownNow();
    }

    public final /* synthetic */ void r2() {
        this.J.setVisibility(8);
        this.K.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void s2(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.o0.delete((FaceDialogueModel) it.next());
        }
        this.H.N(false);
        N1();
        runOnUiThread(new wj3(this));
    }

    public final /* synthetic */ void v2(int i) {
        this.G.x1(i);
    }

    public final /* synthetic */ void w2() {
        int size = this.I.size() - 1;
        vd1 vd1Var = this.H;
        if (size < 0) {
            vd1Var.l();
        } else {
            vd1Var.G(size);
            this.G.post(new pj3(this, size));
        }
    }

    public final /* synthetic */ void x2(int i) {
        this.G.x1(i);
    }

    public final /* synthetic */ void y2(int i) {
        vd1 vd1Var = this.H;
        if (i < 0) {
            vd1Var.l();
            return;
        }
        vd1Var.G(i);
        if (i == this.I.size() - 1) {
            this.G.post(new mk3(this, i));
        }
    }

    public final /* synthetic */ void z2(v2 v2Var) {
        Intent intentA;
        cj2 cj2Var;
        if (v2Var.b() != -1 || (intentA = v2Var.a()) == null || (cj2Var = (cj2) intentA.getSerializableExtra("language")) == null) {
            return;
        }
        if (intentA.getBooleanExtra("side", true)) {
            ej2.g0(cj2Var);
            this.c0 = cj2Var;
            this.U.setText(cj2Var.getName());
            this.W.setText(cj2Var.getName());
            return;
        }
        ej2.f0(cj2Var);
        this.d0 = cj2Var;
        this.V.setText(cj2Var.getName());
        this.X.setText(cj2Var.getName());
        if (this.x0) {
            U1();
            T1();
        }
    }
}
