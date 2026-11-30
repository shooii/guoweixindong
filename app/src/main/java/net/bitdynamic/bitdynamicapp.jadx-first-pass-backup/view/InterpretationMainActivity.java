package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioRecord;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.a;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.microsoft.cognitiveservices.speech.audio.PushAudioInputStream;
import defpackage.ab2;
import defpackage.ac2;
import defpackage.bc2;
import defpackage.bx4;
import defpackage.cc2;
import defpackage.cj2;
import defpackage.cl4;
import defpackage.dc2;
import defpackage.di5;
import defpackage.e34;
import defpackage.ec2;
import defpackage.ei5;
import defpackage.es3;
import defpackage.fb2;
import defpackage.fc2;
import defpackage.fy1;
import defpackage.g85;
import defpackage.gb2;
import defpackage.gc2;
import defpackage.gj2;
import defpackage.hb2;
import defpackage.hc2;
import defpackage.ib2;
import defpackage.ic2;
import defpackage.jb2;
import defpackage.k43;
import defpackage.kb2;
import defpackage.l35;
import defpackage.lb2;
import defpackage.m42;
import defpackage.mb2;
import defpackage.mm0;
import defpackage.nb2;
import defpackage.ob2;
import defpackage.oo;
import defpackage.p11;
import defpackage.pb2;
import defpackage.q11;
import defpackage.qb2;
import defpackage.rb2;
import defpackage.rq;
import defpackage.rz2;
import defpackage.sb2;
import defpackage.tb2;
import defpackage.ub2;
import defpackage.us;
import defpackage.vb2;
import defpackage.wb2;
import defpackage.wk4;
import defpackage.xb2;
import defpackage.yb2;
import defpackage.yo3;
import defpackage.z05;
import defpackage.zb2;
import defpackage.zl;
import defpackage.zo3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import net.bitdynamic.bitdynamicapp.BleServices;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.R.color;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.mipmap;
import net.bitdynamic.bitdynamicapp.db.dao.InterpretationDao;
import net.bitdynamic.bitdynamicapp.model.DialogueModel;
import net.bitdynamic.bitdynamicapp.model.InterpretationModel;
import net.bitdynamic.bitdynamicapp.model.NodeInfoModel;
import net.bitdynamic.bitdynamicapp.model.NodeServiceModel;
import net.bitdynamic.bitdynamicapp.model.PackageUsageModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InterpretationMainActivity extends oo {
    public cj2 F;
    public cj2 G;
    public TextView H;
    public TextView I;
    public ImageView J;
    public LinearLayout K;
    public View L;
    public RecyclerView M;
    public RecyclerView N;
    public q11 O;
    public q11 P;
    public ab2 Q;
    public Timer V;
    public TimerTask W;
    public rz2 Z;
    public InterpretationModel c0;
    public e34 d0;
    public rq i0;
    public AudioRecord s0;
    public int w0;
    public PushAudioInputStream x0;
    public Thread z0;
    public final List R = new ArrayList();
    public boolean S = false;
    public boolean T = false;
    public boolean U = false;
    public int X = 0;
    public int Y = 0;
    public final PackageUsageModel e0 = new PackageUsageModel();
    public int f0 = 1;
    public int g0 = 14;
    public final m42 h0 = new m42();
    public final BroadcastReceiver j0 = new InterpretationMainActivity$c(this);
    public mm0 k0 = null;
    public ei5 l0 = new ei5();
    public es3 m0 = new es3();
    public di5 n0 = null;
    public String o0 = null;
    public String p0 = null;
    public Handler q0 = new Handler();
    public Runnable r0 = new InterpretationMainActivity$f(this);
    public int t0 = 16000;
    public int u0 = 16;
    public int v0 = 2;
    public l35 y0 = null;
    public zl A0 = null;
    public bx4 B0 = null;
    public wk4 C0 = null;
    public DialogueModel D0 = null;

    public static /* bridge */ /* synthetic */ void A1(InterpretationMainActivity interpretationMainActivity, int i) {
        interpretationMainActivity.I1(i);
    }

    public static /* bridge */ /* synthetic */ void B1(InterpretationMainActivity interpretationMainActivity) {
        interpretationMainActivity.C2();
    }

    private void B2() {
        AudioRecord audioRecord;
        try {
            try {
                Process.setThreadPriority(-16);
                int i = this.w0;
                byte[] bArr = new byte[i];
                while (!this.S && this.s0 != null) {
                    try {
                        synchronized (this) {
                            try {
                                audioRecord = this.s0;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (audioRecord == null) {
                            break;
                        }
                        if (audioRecord.getRecordingState() != 3) {
                            SystemClock.sleep(10L);
                        } else {
                            int i2 = audioRecord.read(bArr, 0, i);
                            if (this.S) {
                                break;
                            }
                            if (i2 > 0) {
                                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, i2);
                                rq rqVar = this.i0;
                                if (rqVar != null) {
                                    rqVar.f(bArrCopyOfRange);
                                }
                                PushAudioInputStream pushAudioInputStream = this.x0;
                                if (pushAudioInputStream != null) {
                                    pushAudioInputStream.write(bArrCopyOfRange);
                                }
                                e34 e34Var = this.d0;
                                if (e34Var != null) {
                                    e34Var.m(bArrCopyOfRange);
                                }
                                di5 di5Var = this.n0;
                                if (di5Var != null) {
                                    di5Var.p(bArrCopyOfRange);
                                }
                                wk4 wk4Var = this.C0;
                                if (wk4Var != null) {
                                    wk4Var.o(bArrCopyOfRange);
                                }
                                zl zlVar = this.A0;
                                if (zlVar != null) {
                                    zlVar.g(bArrCopyOfRange);
                                }
                                bx4 bx4Var = this.B0;
                                if (bx4Var != null) {
                                    bx4Var.p(bArrCopyOfRange);
                                }
                            } else {
                                SystemClock.sleep(10L);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            } catch (Throwable th2) {
                O2();
                throw th2;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        O2();
    }

    public static /* bridge */ /* synthetic */ void C1(InterpretationMainActivity interpretationMainActivity, DialogueModel dialogueModel, String str) {
        interpretationMainActivity.Q2(dialogueModel, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void C2() {
        try {
            if (this.X > p11.b) {
                p11.i(this, new pb2(this), new rb2(this));
                this.q0.postDelayed(new sb2(this), 5000L);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* bridge */ /* synthetic */ void D1(InterpretationMainActivity interpretationMainActivity, String str, String str2) {
        interpretationMainActivity.R2(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void F2(String str, String str2, String str3) {
        try {
            e34 e34Var = new e34();
            this.d0 = e34Var;
            e34Var.k(str, str2, str3);
            this.d0.l(new InterpretationMainActivity$a(this));
            runOnUiThread(new hc2(this));
            this.y0 = new l35();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void G2() {
        k43.e().f(this);
        String strO1 = O1(this.F.getTranslateCode());
        String strO2 = O1(this.G.getTranslateCode());
        if (Arrays.asList("zh-HK").contains(strO2)) {
            E2(strO1, strO2);
            return;
        }
        Q1();
        PushAudioInputStream pushAudioInputStreamCreate = PushAudioInputStream.create();
        this.x0 = pushAudioInputStreamCreate;
        this.Z.H(pushAudioInputStreamCreate, new InterpretationMainActivity$b(this));
    }

    public static /* synthetic */ void J0(InterpretationMainActivity interpretationMainActivity) {
        interpretationMainActivity.q2();
    }

    private void J2() {
        try {
            AudioRecord audioRecord = this.s0;
            if (audioRecord == null || audioRecord.getState() != 1) {
                P1();
                AudioRecord audioRecord2 = this.s0;
                if (audioRecord2 == null) {
                    return;
                }
                if (audioRecord2.getState() != 1) {
                    return;
                }
            }
            this.s0.startRecording();
            Thread thread = this.z0;
            if (thread != null) {
                this.z0 = null;
                try {
                    thread.join(200L);
                } catch (InterruptedException unused) {
                }
            }
            Thread thread2 = new Thread(new cc2(this), "AudioRecordThread");
            this.z0 = thread2;
            thread2.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void K0(InterpretationMainActivity interpretationMainActivity) {
        interpretationMainActivity.z2();
    }

    private void K1() {
        try {
            a aVar = p11.a;
            if (aVar != null && aVar.isShowing()) {
                p11.a.dismiss();
                p11.a = null;
            }
            int i = this.X;
            int i2 = i - this.Y;
            this.Y = i;
            if (i2 > 0) {
                PackageUsageModel packageUsageModel = this.e0;
                if (packageUsageModel == null) {
                    new m42().N(i2, 0, 0);
                    return;
                }
                packageUsageModel.setUsedTranslateDuration(0);
                PackageUsageModel packageUsageModel2 = new PackageUsageModel();
                packageUsageModel2.setSourceLanguage(this.e0.getSourceLanguage());
                packageUsageModel2.setTargetLanguage(this.e0.getTargetLanguage());
                packageUsageModel2.setUsedTranslateDuration(i2);
                packageUsageModel2.setServiceType(yo3.c);
                new m42().P(packageUsageModel2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void K2() {
        p11.b = 10800;
        this.q0.post(this.r0);
        this.V = new Timer();
        InterpretationMainActivity$g interpretationMainActivity.g = new InterpretationMainActivity$g(this);
        this.W = interpretationMainActivity.g;
        this.V.schedule(interpretationMainActivity.g, 0L, 1000L);
    }

    public static /* synthetic */ void L0(InterpretationMainActivity interpretationMainActivity, View view) {
        interpretationMainActivity.p2(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void L1() {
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

    private void L2() {
        new Thread(new gc2(this)).start();
    }

    public static /* synthetic */ void M0(InterpretationMainActivity interpretationMainActivity, View view) {
        interpretationMainActivity.u2(view);
    }

    public static /* synthetic */ void N0(InterpretationMainActivity interpretationMainActivity) {
        interpretationMainActivity.g2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void N1() {
        try {
            unregisterReceiver(this.j0);
            new Thread(new bc2(this)).start();
            getWindow().clearFlags(128);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void O0(InterpretationMainActivity interpretationMainActivity, View view) {
        interpretationMainActivity.r2(view);
    }

    private synchronized void O2() {
        this.S = true;
        AudioRecord audioRecord = this.s0;
        if (audioRecord != null) {
            try {
                audioRecord.stop();
            } catch (Exception unused) {
            }
            try {
                this.s0.release();
            } catch (Exception unused2) {
            }
            this.s0 = null;
        }
    }

    public static /* synthetic */ void P0(InterpretationMainActivity interpretationMainActivity, View view) {
        interpretationMainActivity.s2(view);
    }

    private void P1() {
        try {
            O2();
            this.S = false;
            int minBufferSize = AudioRecord.getMinBufferSize(this.t0, this.u0, this.v0);
            this.w0 = minBufferSize;
            int i = minBufferSize * 4;
            AudioRecord audioRecord = new AudioRecord(7, this.t0, this.u0, this.v0, i);
            this.s0 = audioRecord;
            if (audioRecord.getState() != 1) {
                this.s0 = new AudioRecord(1, this.t0, this.u0, this.v0, i);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void P2() {
        this.q0.removeCallbacks(this.r0);
        Timer timer = this.V;
        if (timer != null) {
            timer.cancel();
            this.W.cancel();
            this.V = null;
            this.W = null;
        }
    }

    public static /* synthetic */ void Q0(InterpretationMainActivity interpretationMainActivity) {
        interpretationMainActivity.j2();
    }

    private void Q1() {
        if (this.Z == null) {
            this.Z = new rz2(new String[]{this.F.getSpeechCode()});
        }
    }

    public static /* synthetic */ void R0(InterpretationMainActivity interpretationMainActivity, View view) {
        interpretationMainActivity.t2(view);
    }

    private void R2(String str, String str2) {
        try {
            if (this.o0 == null) {
                this.o0 = cl4.m(this.F.getTranslateCode());
            }
            if (this.p0 == null) {
                this.p0 = cl4.m(this.G.getTranslateCode());
            }
            if (Objects.equals(this.o0, str2) || Objects.equals(this.p0, str2)) {
                G1(str, false);
                String strC = this.l0.c(this.o0, this.p0, str);
                if (strC != null) {
                    DialogueModel dialogueModel = this.D0;
                    this.D0 = null;
                    E1(dialogueModel, strC);
                    new Thread(new ac2(this, strC, this.p0)).start();
                }
            }
        } catch (Exception e) {
            e.toString();
        }
    }

    public static /* synthetic */ void S0(InterpretationMainActivity interpretationMainActivity, View view) {
        interpretationMainActivity.v2(view);
    }

    private void S1() {
        try {
            PackageUsageModel packageUsageModelH = zo3.h();
            if (packageUsageModelH != null && packageUsageModelH.getUsedTranslateDuration() > 0) {
                new m42().P(packageUsageModelH);
            }
            this.e0.setServiceType(yo3.c);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void T0(InterpretationMainActivity interpretationMainActivity) {
        interpretationMainActivity.y2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void T1() {
        this.M = findViewById(R.id.r5);
        this.Q = new ab2(this, this.R);
        this.O = new q11(this, this.R);
        this.M.post(new fb2(this));
        this.N = findViewById(R.id.k6);
        this.P = new q11(this, this.R);
        this.N.post(new qb2(this));
    }

    public static /* synthetic */ void U0(InterpretationMainActivity interpretationMainActivity, int i) {
        interpretationMainActivity.h2(i);
    }

    private void U1() {
        ((ImageView) findViewById(R.id.S0)).setOnClickListener(new dc2(this));
        TextView textView = (TextView) findViewById(R.id.l9);
        this.I = textView;
        textView.setText("");
        TextView textView2 = (TextView) findViewById(R.id.d9);
        TextView textView3 = (TextView) findViewById(R.id.g9);
        cj2 cj2Var = this.F;
        if (cj2Var == null || this.G == null) {
            InterpretationModel interpretationModel = this.c0;
            if (interpretationModel != null) {
                textView2.setText(interpretationModel.getOriginLanguage());
                textView3.setText(this.c0.getTranslateLanguage());
            }
        } else {
            textView2.setText(cj2Var.getName());
            textView3.setText(this.G.getName());
        }
        this.H = (TextView) findViewById(R.id.l8);
        this.K = (LinearLayout) findViewById(R.id.Z4);
        this.L = findViewById(R.id.u9);
        J1();
        ImageView imageView = (ImageView) findViewById(R.id.W1);
        this.J = (ImageView) findViewById(R.id.O1);
        imageView.setVisibility(0);
        this.J.setVisibility(0);
        this.J.setImageResource(this.S ? R.mipmap.k0 : R.mipmap.h0);
        imageView.setOnClickListener(new ec2(this));
        this.J.setOnClickListener(new fc2(this));
    }

    public static /* synthetic */ void V0(InterpretationMainActivity interpretationMainActivity, View view) {
        interpretationMainActivity.w2(view);
    }

    private void V1() {
        if (this.n0 == null) {
            try {
                di5 di5Var = new di5();
                this.n0 = di5Var;
                di5Var.l();
                this.n0.n(cl4.l(this.F.getTranslateCode()));
                this.n0.o(new InterpretationMainActivity$e(this));
                ei5 ei5Var = this.l0;
                if (ei5Var == null) {
                    ei5Var = new ei5();
                    this.l0 = ei5Var;
                }
                ei5Var.f();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static /* synthetic */ void W0(InterpretationMainActivity interpretationMainActivity, String str, String str2) {
        interpretationMainActivity.A2(str, str2);
    }

    public static /* synthetic */ void X0(InterpretationMainActivity interpretationMainActivity) {
        interpretationMainActivity.e2();
    }

    public static /* synthetic */ void Y0(InterpretationMainActivity interpretationMainActivity) {
        interpretationMainActivity.f2();
    }

    private void Y1() {
        if (fy1.E.isEmpty() || !cl4.o(((NodeInfoModel) fy1.E.get(0)).getAsrService())) {
            return;
        }
        V1();
    }

    public static /* synthetic */ void Z0(InterpretationMainActivity interpretationMainActivity) {
        interpretationMainActivity.d2();
    }

    public static /* synthetic */ void a1(InterpretationMainActivity interpretationMainActivity, int i) {
        interpretationMainActivity.k2(i);
    }

    public static /* synthetic */ void b1(InterpretationMainActivity interpretationMainActivity, int i) {
        interpretationMainActivity.c2(i);
    }

    public static /* synthetic */ void c1(InterpretationMainActivity interpretationMainActivity) {
        interpretationMainActivity.L1();
    }

    public static /* synthetic */ void d1(InterpretationMainActivity interpretationMainActivity) {
        interpretationMainActivity.l2();
    }

    public static /* synthetic */ void e1(InterpretationMainActivity interpretationMainActivity) {
        interpretationMainActivity.m2();
    }

    public static /* synthetic */ void f1(InterpretationMainActivity interpretationMainActivity) {
        interpretationMainActivity.i2();
    }

    public static /* synthetic */ void g1(InterpretationMainActivity interpretationMainActivity, int i) {
        interpretationMainActivity.Z1(i);
    }

    public static /* synthetic */ void h1(InterpretationMainActivity interpretationMainActivity, int i) {
        interpretationMainActivity.a2(i);
    }

    public static /* synthetic */ void i1(InterpretationMainActivity interpretationMainActivity) {
        interpretationMainActivity.x2();
    }

    private /* synthetic */ void i2() {
        int size = this.R.size() - 1;
        if (size >= 0) {
            this.M.post(new yb2(this, size));
        }
    }

    public static /* synthetic */ void j1(InterpretationMainActivity interpretationMainActivity, View view) {
        interpretationMainActivity.o2(view);
    }

    public static /* synthetic */ void k1(InterpretationMainActivity interpretationMainActivity, int i) {
        interpretationMainActivity.b2(i);
    }

    public static /* synthetic */ void l1(InterpretationMainActivity interpretationMainActivity) {
        interpretationMainActivity.B2();
    }

    public static /* synthetic */ void m1(InterpretationMainActivity interpretationMainActivity, View view) {
        interpretationMainActivity.n2(view);
    }

    public static /* bridge */ /* synthetic */ DialogueModel n1(InterpretationMainActivity interpretationMainActivity) {
        return interpretationMainActivity.D0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void n2(View view) {
        finish();
    }

    public static /* bridge */ /* synthetic */ int o1(InterpretationMainActivity interpretationMainActivity) {
        return interpretationMainActivity.Y;
    }

    private /* synthetic */ void o2(View view) {
        D2();
    }

    public static /* bridge */ /* synthetic */ ImageView p1(InterpretationMainActivity interpretationMainActivity) {
        return interpretationMainActivity.J;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void p2(View view) {
        boolean z = this.S;
        this.S = !z;
        this.J.setImageResource(!z ? R.mipmap.k0 : R.mipmap.h0);
        if (this.S) {
            P2();
            N2();
        } else if (cl4.w(this)) {
            I2();
            K2();
        }
    }

    public static /* bridge */ /* synthetic */ PackageUsageModel q1(InterpretationMainActivity interpretationMainActivity) {
        return interpretationMainActivity.e0;
    }

    public static /* bridge */ /* synthetic */ boolean r1(InterpretationMainActivity interpretationMainActivity) {
        return interpretationMainActivity.S;
    }

    public static /* bridge */ /* synthetic */ TextView s1(InterpretationMainActivity interpretationMainActivity) {
        return interpretationMainActivity.I;
    }

    public static /* bridge */ /* synthetic */ int t1(InterpretationMainActivity interpretationMainActivity) {
        return interpretationMainActivity.X;
    }

    public static /* bridge */ /* synthetic */ di5 u1(InterpretationMainActivity interpretationMainActivity) {
        return interpretationMainActivity.n0;
    }

    public static /* bridge */ /* synthetic */ void v1(InterpretationMainActivity interpretationMainActivity, DialogueModel dialogueModel) {
        interpretationMainActivity.D0 = dialogueModel;
    }

    public static /* bridge */ /* synthetic */ void w1(InterpretationMainActivity interpretationMainActivity, boolean z) {
        interpretationMainActivity.S = z;
    }

    public static /* bridge */ /* synthetic */ void x1(InterpretationMainActivity interpretationMainActivity, int i) {
        interpretationMainActivity.X = i;
    }

    public static /* bridge */ /* synthetic */ void y1(InterpretationMainActivity interpretationMainActivity, DialogueModel dialogueModel, String str) {
        interpretationMainActivity.E1(dialogueModel, str);
    }

    public static /* bridge */ /* synthetic */ void z1(InterpretationMainActivity interpretationMainActivity, String str, boolean z) {
        interpretationMainActivity.G1(str, z);
    }

    public final /* synthetic */ void A2(String str, String str2) {
        es3 es3Var = this.m0;
        if (es3Var != null) {
            es3Var.j(str, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D2() {
        int i;
        try {
            mm0 mm0Var = this.k0;
            if (mm0Var == null || !mm0Var.isShowing()) {
                View viewInflate = LayoutInflater.from(this).inflate(R.layout.F0, (ViewGroup) null);
                this.k0 = new mm0(this, viewInflate, true);
                SeekBar seekBar = (SeekBar) viewInflate.findViewById(R.id.X5);
                int i2 = this.g0;
                if (i2 == 16) {
                    i = 1;
                } else {
                    i = i2 == 18 ? 2 : 0;
                }
                seekBar.setProgress(i);
                seekBar.setOnSeekBarChangeListener(new InterpretationMainActivity$d(this));
                LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.d3);
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.X0);
                LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.k4);
                ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.Y0);
                imageView.setImageResource(this.f0 == 1 ? R.mipmap.j : R.mipmap.l);
                imageView2.setImageResource(this.f0 == 1 ? R.mipmap.l : R.mipmap.j);
                linearLayout.setOnClickListener(new hb2(this));
                linearLayout2.setOnClickListener(new ib2(this));
                viewInflate.findViewById(R.id.D9).setOnClickListener(new jb2(this));
                viewInflate.findViewById(R.id.a1).setOnClickListener(new kb2(this));
                this.k0.show();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void E1(DialogueModel dialogueModel, String str) {
        F1(false, dialogueModel, str);
    }

    public final void E2(String str, String str2) {
        try {
            if (this.C0 == null) {
                wk4 wk4Var = new wk4();
                this.C0 = wk4Var;
                wk4Var.n(new InterpretationMainActivity$k(this));
            }
            this.C0.i();
            this.C0.g(str, str2);
            J2();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F1(boolean z, DialogueModel dialogueModel, String str) {
        if (dialogueModel == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            dialogueModel.setTranslation(str);
            runOnUiThread(new ob2(this, this.R.size() - 1));
            if (z) {
                return;
            }
            us.n(str);
            String translateText = this.c0.getTranslateText();
            JSONObject jSONObject = TextUtils.isEmpty(translateText) ? new JSONObject() : JSON.parseObject(translateText);
            JSONObject jSONObject2 = jSONObject.getJSONObject(String.valueOf(dialogueModel.getTime()));
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            jSONObject2.put(dialogueModel.getMessage(), dialogueModel.getTranslation());
            jSONObject.put(String.valueOf(dialogueModel.getTime()), jSONObject2);
            this.c0.setTranslateText(JSON.toJSONString(jSONObject, new SerializerFeature[]{SerializerFeature.DisableCircularReferenceDetect}));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G1(String str, boolean z) {
        String str2;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (!z) {
                InterpretationModel interpretationModel = this.c0;
                if (interpretationModel.getOriginText() != null) {
                    str2 = this.c0.getOriginText() + "\n" + str;
                } else {
                    str2 = str;
                }
                interpretationModel.setOriginText(str2);
            }
            if (this.D0 == null) {
                DialogueModel dialogueModel = new DialogueModel(this.X, str);
                this.D0 = dialogueModel;
                this.R.add(dialogueModel);
                this.Q.B(this.R);
            }
            this.D0.setMessage(str);
            runOnUiThread(new tb2(this, this.R.size() - 1));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void H1(int i) {
        try {
            this.f0 = i;
            J1();
            int i2 = this.f0;
            RecyclerView recyclerView = this.M;
            if (i2 == 1) {
                recyclerView.setAdapter(this.Q);
                this.Q.B(this.R);
                this.Q.l();
            } else {
                recyclerView.setAdapter(this.O);
                this.O.C(this.R);
                this.O.l();
                this.P.C(this.R);
                this.P.l();
            }
            M1();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H2() {
        Intent intent = new Intent((Context) this, (Class<?>) BleServices.class);
        intent.setAction("ACTION_START_RECORD");
        startService(intent);
    }

    public final void I1(int i) {
        int i2;
        if (i == 1) {
            i2 = 16;
        } else {
            i2 = i == 2 ? 18 : 14;
        }
        try {
            this.g0 = i2;
            q11 q11Var = this.O;
            if (q11Var != null) {
                q11Var.I(i2);
                if (this.f0 != 1) {
                    this.M.post(new vb2(this));
                }
            }
            q11 q11Var2 = this.P;
            if (q11Var2 != null) {
                q11Var2.I(this.g0);
                if (this.f0 != 1) {
                    this.N.post(new wb2(this));
                }
            }
            ab2 ab2Var = this.Q;
            if (ab2Var != null) {
                ab2Var.G(this.g0);
                if (this.f0 == 1) {
                    this.M.post(new xb2(this));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void I2() {
        NodeInfoModel nodeInfoModel;
        NodeServiceModel asrService;
        try {
            cl4.y(this, true);
            H2();
            if (!fy1.E.isEmpty() && (nodeInfoModel = (NodeInfoModel) fy1.E.get(0)) != null && (asrService = nodeInfoModel.getAsrService()) != null && NodeServiceModel.SERVICE_TENCENT.equals(asrService.getServiceNode())) {
                ab2 ab2Var = this.Q;
                if (ab2Var != null) {
                    ab2Var.H(false);
                }
                q11 q11Var = this.O;
                if (q11Var != null) {
                    q11Var.J(false);
                }
                q11 q11Var2 = this.P;
                if (q11Var2 != null) {
                    q11Var2.J(false);
                }
                String nodeDesc = asrService.getNodeDesc();
                String nodeSecrest = asrService.getNodeSecrest();
                String nodeKey = asrService.getNodeKey();
                String nodeEndpoint = asrService.getNodeEndpoint();
                bx4 bx4Var = new bx4();
                this.B0 = bx4Var;
                bx4Var.n(nodeDesc, nodeSecrest, nodeKey, nodeDesc, nodeEndpoint);
                this.B0.g(gj2.h(this.F.getTranslateCode()), this.F.getSpeechCode());
                this.B0.q(new InterpretationMainActivity$h(this));
                l35 l35Var = this.y0;
                if (l35Var == null) {
                    l35Var = new l35();
                    this.y0 = l35Var;
                }
                l35Var.b(nodeInfoModel.getTranslateService());
                NodeServiceModel ttsService = nodeInfoModel.getTtsService();
                if (ttsService != null && NodeServiceModel.SERVICE_TENCENT.equals(ttsService.getServiceNode()) && X1()) {
                    this.B0.o(ttsService);
                } else {
                    this.B0.j = null;
                    cl4.s(nodeInfoModel.getTtsService());
                    Q1();
                }
                J2();
                return;
            }
            if (this.T) {
                zl zlVar = new zl();
                this.A0 = zlVar;
                zlVar.e(this.G.getSpeechCode(), this.F.getSpeechCode());
                this.A0.d(new InterpretationMainActivity$i(this));
                J2();
                return;
            }
            if (fy1.E.isEmpty()) {
                if (fy1.w && cl4.p(this.F.getTranslateCode())) {
                    F2(g85.b("q6v7//n+qq0="), g85.b("/P+rr6mv+P75rv7+qqiqpPiu/67/qqn8paX+/KSvpK4="), g85.b("0Pf+59PZyOrS2fau0PDI5cTwz/DHysjn0srIqNP3x/Q="));
                    l35 l35Var2 = this.y0;
                    if (l35Var2 != null) {
                        l35Var2.d();
                    }
                    Q1();
                } else {
                    G2();
                    l35 l35Var3 = this.y0;
                    if (l35Var3 == null) {
                        l35Var3 = new l35();
                        this.y0 = l35Var3;
                    }
                    l35Var3.d();
                }
                J2();
            } else {
                NodeInfoModel nodeInfoModel2 = (NodeInfoModel) fy1.E.get(0);
                if (cl4.o(nodeInfoModel2.getAsrService())) {
                    this.d0 = null;
                    this.x0 = null;
                    L2();
                } else if (cl4.f(nodeInfoModel2.getAsrService()) && gj2.s(this.F.getSpeechCode())) {
                    rq rqVar = new rq();
                    this.i0 = rqVar;
                    rqVar.d(null);
                    this.i0.g(new InterpretationMainActivity$j(this));
                    l35 l35Var4 = this.y0;
                    if (l35Var4 == null) {
                        l35Var4 = new l35();
                        this.y0 = l35Var4;
                    }
                    l35Var4.b(nodeInfoModel2.getTranslateService());
                    R1(nodeInfoModel2);
                } else if (cl4.L(nodeInfoModel2.getAsrService(), this.F.getTranslateCode())) {
                    NodeServiceModel asrService2 = nodeInfoModel2.getAsrService();
                    F2(asrService2.getNodeDesc(), asrService2.getNodeKey(), asrService2.getNodeSecrest());
                    l35 l35Var5 = this.y0;
                    if (l35Var5 != null) {
                        l35Var5.b(nodeInfoModel2.getTranslateService());
                    }
                    R1(nodeInfoModel2);
                } else {
                    if (this.y0 == null) {
                        this.y0 = new l35();
                    }
                    if (!cl4.f(nodeInfoModel2.getAsrService()) || fy1.E.size() <= 1) {
                        this.y0.b(nodeInfoModel2.getTranslateService());
                        cl4.q(nodeInfoModel2.getAsrService());
                        G2();
                        R1(nodeInfoModel2);
                    } else {
                        NodeInfoModel nodeInfoModel3 = (NodeInfoModel) fy1.E.get(1);
                        this.y0.b(nodeInfoModel3.getTranslateService());
                        cl4.q(nodeInfoModel3.getAsrService());
                        G2();
                        R1(nodeInfoModel3);
                    }
                }
            }
            rz2 rz2Var = this.Z;
            if (rz2Var != null) {
                rz2Var.w();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J1() {
        if (this.f0 == 1) {
            this.H.setVisibility(8);
            this.K.setVisibility(8);
            this.L.setVisibility(0);
            getWindow().setNavigationBarColor(getColor(R.color.n));
            return;
        }
        this.L.setVisibility(8);
        this.H.setVisibility(0);
        this.K.setVisibility(0);
        getWindow().setNavigationBarColor(getColor(R.color.c));
    }

    public final void M1() {
        mm0 mm0Var = this.k0;
        if (mm0Var == null || !mm0Var.isShowing()) {
            return;
        }
        this.k0.dismiss();
        this.k0 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M2() {
        Intent intent = new Intent((Context) this, (Class<?>) BleServices.class);
        intent.setAction("ACTION_STOP_RECORD");
        startService(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void N2() {
        try {
            cl4.y(this, false);
            k43.e().g();
            P2();
            Thread thread = this.z0;
            if (thread != null) {
                try {
                    thread.join(500L);
                } catch (InterruptedException unused) {
                }
                this.z0 = null;
            }
            PushAudioInputStream pushAudioInputStream = this.x0;
            if (pushAudioInputStream != null) {
                pushAudioInputStream.close();
                this.x0 = null;
            }
            rz2 rz2Var = this.Z;
            if (rz2Var != null) {
                rz2Var.N();
                this.Z.O();
            }
            di5 di5Var = this.n0;
            if (di5Var != null) {
                di5Var.m();
                this.n0 = null;
            }
            e34 e34Var = this.d0;
            if (e34Var != null) {
                e34Var.e();
                this.d0 = null;
            }
            wk4 wk4Var = this.C0;
            if (wk4Var != null) {
                wk4Var.f();
                this.C0 = null;
            }
            es3 es3Var = this.m0;
            if (es3Var != null) {
                es3Var.n();
                this.m0 = null;
            }
            zl zlVar = this.A0;
            if (zlVar != null) {
                zlVar.f();
                this.A0 = null;
            }
            rq rqVar = this.i0;
            if (rqVar != null) {
                rqVar.c();
                this.i0 = null;
            }
            bx4 bx4Var = this.B0;
            if (bx4Var != null) {
                bx4Var.f();
                this.B0 = null;
            }
            M2();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final String O1(String str) {
        return Objects.equals(str, "zh-Hans") ? "zh-CN" : str;
    }

    public final void Q2(DialogueModel dialogueModel, String str) {
        String strE;
        try {
            l35 l35Var = this.y0;
            if (l35Var == null || (strE = l35Var.e(this.F.getTranslateCode(), this.G.getTranslateCode(), str)) == null || strE.trim().isEmpty()) {
                return;
            }
            E1(dialogueModel, strE);
            bx4 bx4Var = this.B0;
            if (bx4Var != null && bx4Var.j != null) {
                bx4Var.r(-1, strE);
                return;
            }
            rz2 rz2Var = this.Z;
            if (rz2Var != null) {
                rz2Var.E(-1, strE, this.G.getSpeechCode());
            }
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void R1(NodeInfoModel nodeInfoModel) {
        cl4.s(nodeInfoModel.getTtsService());
        Q1();
        J2();
    }

    public final void W1() {
        this.c0.setDuration(this.X);
        new Thread(new gb2(this)).start();
    }

    public final boolean X1() {
        return gj2.q().contains(this.G.getTranslateCode());
    }

    public final /* synthetic */ void Z1(int i) {
        this.N.x1(i);
    }

    public final /* synthetic */ void a2(int i) {
        int i2 = this.f0;
        if (i >= 0) {
            if (i2 == 1) {
                this.Q.C(i);
            } else {
                this.P.D(i);
            }
            this.N.post(new zb2(this, i));
            return;
        }
        if (i2 == 1) {
            this.Q.l();
        } else {
            this.P.l();
        }
    }

    public final /* synthetic */ void b2(int i) {
        this.M.x1(i);
    }

    public final /* synthetic */ void c2(int i) {
        int i2 = this.f0;
        if (i >= 0) {
            if (i2 == 1) {
                this.Q.C(i);
            } else {
                this.O.l();
            }
            this.M.post(new ub2(this, i));
            return;
        }
        if (i2 == 1) {
            this.Q.l();
        } else {
            this.O.l();
        }
    }

    public final /* synthetic */ void d2() {
        this.Q.l();
    }

    public final /* synthetic */ void e2() {
        this.O.l();
    }

    public final /* synthetic */ void f2() {
        this.P.l();
    }

    public final /* synthetic */ void g2() {
        try {
            this.S = true;
            N2();
            W1();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void h2(int i) {
        this.M.x1(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void j2() {
        this.M.setLayoutManager(new LinearLayoutManager(this));
        int i = this.f0;
        RecyclerView recyclerView = this.M;
        if (i == 1) {
            recyclerView.setAdapter(this.Q);
        } else {
            recyclerView.setAdapter(this.O);
        }
        this.Q.F(new mb2(this));
    }

    public final /* synthetic */ void k2(int i) {
        this.N.x1(i);
    }

    public final /* synthetic */ void l2() {
        int size = this.R.size() - 1;
        if (size >= 0) {
            this.N.post(new nb2(this, size));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void m2() {
        this.N.setLayoutManager(new LinearLayoutManager(this));
        this.P.H(true);
        this.N.setAdapter(this.P);
        this.P.G(new lb2(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.A);
        this.F = (cj2) getIntent().getSerializableExtra("origin");
        this.G = (cj2) getIntent().getSerializableExtra("translate");
        Y1();
        this.c0 = (InterpretationModel) getIntent().getSerializableExtra("model");
        U1();
        S1();
        T1();
        try {
            PackageUsageModel packageUsageModel = this.e0;
            if (packageUsageModel != null) {
                packageUsageModel.setSourceLanguage(this.F.getTranslateCode());
                this.e0.setTargetLanguage(this.G.getTranslateCode());
            }
        } catch (Exception e) {
            e.getMessage();
        }
        InterpretationModel interpretationModel = new InterpretationModel();
        this.c0 = interpretationModel;
        interpretationModel.setRecordTime(new Date().getTime());
        this.c0.setOriginLanguage(this.F.getName());
        this.c0.setTranslateLanguage(this.G.getName());
        this.c0.setLocation(fy1.k);
        I2();
        K2();
        getWindow().addFlags(128);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
        int i = Build.VERSION.SDK_INT;
        BroadcastReceiver broadcastReceiver = this.j0;
        if (i >= 33) {
            registerReceiver(broadcastReceiver, intentFilter, 4);
        } else {
            registerReceiver(broadcastReceiver, intentFilter);
        }
        cl4.E(this);
    }

    @Override // defpackage.oo
    public void onDestroy() {
        super.onDestroy();
        N1();
    }

    public final /* synthetic */ void q2() {
        InterpretationDao interpretationDao = MyApplication.e.interpretationDao();
        interpretationDao.insert(this.c0);
        int i = this.X;
        if (i > 0) {
            try {
                PackageUsageModel packageUsageModel = this.e0;
                if (packageUsageModel != null) {
                    packageUsageModel.setUsedTranslateDuration(i - this.Y);
                    this.h0.P(this.e0);
                } else {
                    this.h0.N(i, 0, 0);
                }
                if (this.X >= 300) {
                    SystemClock.sleep(500L);
                    List<InterpretationModel> byRecordTime = interpretationDao.getByRecordTime(this.c0.getRecordTime());
                    if (byRecordTime.isEmpty()) {
                        return;
                    }
                    new z05().f(byRecordTime.get(0));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final /* synthetic */ void r2(View view) {
        K1();
    }

    public final /* synthetic */ void s2(View view) {
        L1();
    }

    public final /* synthetic */ void t2(View view) {
        H1(1);
    }

    public final /* synthetic */ void u2(View view) {
        H1(0);
    }

    public final /* synthetic */ void v2(View view) {
        M1();
    }

    public final /* synthetic */ void w2(View view) {
        M1();
    }

    public final /* synthetic */ void x2() {
        this.d0.g(this.F.getTranslateCode());
    }

    public final /* synthetic */ void y2() {
        di5 di5Var = this.n0;
        if (di5Var != null) {
            di5Var.g();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void z2() {
        V1();
        runOnUiThread(new ic2(this));
        J2();
    }
}
