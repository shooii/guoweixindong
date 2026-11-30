package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.media.AudioRecord;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.appcompat.app.a;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.microsoft.cognitiveservices.speech.audio.PushAudioInputStream;
import defpackage.a8;
import defpackage.b8;
import defpackage.c8;
import defpackage.cl4;
import defpackage.d8;
import defpackage.di5;
import defpackage.e34;
import defpackage.e8;
import defpackage.es3;
import defpackage.f8;
import defpackage.fy1;
import defpackage.g4;
import defpackage.g8;
import defpackage.g85;
import defpackage.gj2;
import defpackage.h8;
import defpackage.i8;
import defpackage.j8;
import defpackage.k8;
import defpackage.l8;
import defpackage.m42;
import defpackage.m8;
import defpackage.mv4;
import defpackage.n8;
import defpackage.nw3;
import defpackage.o8;
import defpackage.oo;
import defpackage.p11;
import defpackage.p8;
import defpackage.rz2;
import defpackage.sp0;
import defpackage.x7;
import defpackage.xg4;
import defpackage.y7;
import defpackage.yh;
import defpackage.yo3;
import defpackage.z7;
import defpackage.zo3;
import java.util.Arrays;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.mipmap;
import net.bitdynamic.bitdynamicapp.component.SoundWaveView;
import net.bitdynamic.bitdynamicapp.db.dao.AiChatDao;
import net.bitdynamic.bitdynamicapp.model.AiChatModel;
import net.bitdynamic.bitdynamicapp.model.NodeInfoModel;
import net.bitdynamic.bitdynamicapp.model.NodeServiceModel;
import net.bitdynamic.bitdynamicapp.model.PackageUsageModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiVoiceChatActivity extends oo {
    public ImageView F;
    public ImageView G;
    public ImageView H;
    public ImageView I;
    public SoundWaveView J;
    public ViewSwitcher K;
    public ViewSwitcher L;
    public TextView M;
    public NestedScrollView N;
    public RecyclerView O;
    public g4 P;
    public sp0 Q;
    public es3 S;
    public AiChatDao T;
    public rz2 Z;
    public AudioRecord d0;
    public int h0;
    public PushAudioInputStream i0;
    public Thread j0;
    public e34 k0;
    public Timer m0;
    public TimerTask n0;
    public nw3 R = new nw3();
    public boolean U = true;
    public boolean V = false;
    public int W = 2;
    public PackageUsageModel X = new PackageUsageModel();
    public di5 Y = null;
    public final mv4 c0 = new mv4();
    public int e0 = 16000;
    public int f0 = 16;
    public int g0 = 2;
    public boolean l0 = false;
    public int o0 = 0;
    public int p0 = 0;
    public Handler q0 = new Handler();
    public Runnable r0 = new AiVoiceChatActivity$f(this);

    private void A1() {
        try {
            a aVar = p11.a;
            if (aVar != null && aVar.isShowing()) {
                p11.a.dismiss();
                p11.a = null;
            }
            int i = this.o0;
            int i2 = i - this.p0;
            this.p0 = i;
            if (i2 > 0) {
                PackageUsageModel packageUsageModel = this.X;
                if (packageUsageModel == null) {
                    new m42().N(0, 0, i2);
                    return;
                }
                packageUsageModel.setUseTranscriptionSpeechText(0);
                PackageUsageModel packageUsageModel2 = new PackageUsageModel();
                packageUsageModel2.setSourceLanguage(this.X.getSourceLanguage());
                packageUsageModel2.setUseTranscriptionSpeechText(i2);
                packageUsageModel2.setServiceType(yo3.h);
                new m42().P(packageUsageModel2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void B1() {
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

    private void E1() {
        try {
            AudioRecord audioRecord = this.d0;
            if (audioRecord != null) {
                audioRecord.stop();
                this.d0.release();
                this.d0 = null;
            }
            this.h0 = AudioRecord.getMinBufferSize(this.e0, this.f0, this.g0) * 4;
            AudioRecord audioRecord2 = new AudioRecord(7, this.e0, this.f0, this.g0, this.h0);
            this.d0 = audioRecord2;
            if (audioRecord2.getState() != 1) {
                this.d0 = new AudioRecord(1, this.e0, this.f0, this.g0, this.h0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void F1() {
        try {
            PackageUsageModel packageUsageModelA = zo3.a();
            if (packageUsageModelA == null || packageUsageModelA.getUseTranscriptionSpeechText() <= 0) {
                return;
            }
            new m42().P(packageUsageModelA);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void G1() {
        RecyclerView recyclerViewFindViewById = findViewById(R.id.A5);
        this.O = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(this));
        g4 g4Var = new g4(this);
        this.P = g4Var;
        this.O.setAdapter(g4Var);
        this.T = MyApplication.e.aiChatDao();
        z1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void I1() {
        this.W = getIntent().getIntExtra("aiModel", 2);
        ImageView imageView = (ImageView) findViewById(R.id.S0);
        this.F = imageView;
        imageView.setOnClickListener(new h8(this));
        ImageView imageView2 = (ImageView) findViewById(R.id.l2);
        this.G = imageView2;
        imageView2.setOnClickListener(new i8(this));
        ImageView imageView3 = (ImageView) findViewById(R.id.r1);
        this.H = imageView3;
        imageView3.setOnClickListener(new j8(this));
        this.J = (SoundWaveView) findViewById(R.id.Z5);
        this.I = (ImageView) findViewById(R.id.a2);
        ViewSwitcher viewSwitcher = (ViewSwitcher) findViewById(R.id.F9);
        this.K = viewSwitcher;
        viewSwitcher.setVisibility(8);
        this.N = findViewById(R.id.Q5);
        this.L = (ViewSwitcher) findViewById(R.id.h6);
        TextView textView = (TextView) findViewById(R.id.p7);
        this.M = textView;
        textView.setOnClickListener(new k8(this));
        y1();
    }

    public static /* synthetic */ void J0(AiVoiceChatActivity aiVoiceChatActivity, AiChatModel aiChatModel) {
        aiVoiceChatActivity.K1(aiChatModel);
    }

    private void J1() {
        if (this.Y == null) {
            try {
                di5 di5Var = new di5();
                this.Y = di5Var;
                di5Var.l();
                this.Y.n(cl4.l(gj2.h.getTranslateCode()));
                this.Y.o(new AiVoiceChatActivity$a(this));
                this.S = new es3(new n8(this));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static /* synthetic */ void K0(AiVoiceChatActivity aiVoiceChatActivity) {
        aiVoiceChatActivity.Y1();
    }

    public static /* synthetic */ void L0(AiVoiceChatActivity aiVoiceChatActivity) {
        aiVoiceChatActivity.a2();
    }

    public static /* synthetic */ void M0(AiVoiceChatActivity aiVoiceChatActivity, View view) {
        aiVoiceChatActivity.P1(view);
    }

    public static /* synthetic */ void N0(AiVoiceChatActivity aiVoiceChatActivity, View view) {
        aiVoiceChatActivity.V1(view);
    }

    public static /* synthetic */ void O0(AiVoiceChatActivity aiVoiceChatActivity) {
        aiVoiceChatActivity.T1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void O1(View view) {
        finish();
    }

    public static /* synthetic */ void P0() {
        xg4.f().H(Boolean.TRUE);
    }

    private /* synthetic */ void P1(View view) {
        boolean zEquals = "1".equals(this.G.getTag());
        ImageView imageView = this.G;
        if (zEquals) {
            imageView.setImageResource(R.mipmap.D);
            this.G.setTag("0");
            this.I.setVisibility(0);
            this.K.setVisibility(8);
            return;
        }
        imageView.setImageResource(R.mipmap.N);
        this.G.setTag("1");
        this.I.setVisibility(8);
        this.K.setVisibility(0);
    }

    public static /* synthetic */ void Q0(AiVoiceChatActivity aiVoiceChatActivity) {
        aiVoiceChatActivity.M1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void Q1(View view) {
        finish();
    }

    public static /* synthetic */ void R0(AiVoiceChatActivity aiVoiceChatActivity) {
        aiVoiceChatActivity.N1();
    }

    public static /* synthetic */ void S0(AiVoiceChatActivity aiVoiceChatActivity, View view) {
        aiVoiceChatActivity.S1(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void S1(View view) {
        if (fy1.w) {
            es3 es3Var = this.S;
            if (es3Var != null) {
                es3Var.n();
            }
            d2();
            return;
        }
        mv4 mv4Var = this.c0;
        if (mv4Var != null) {
            mv4Var.d();
        }
        runOnUiThread(new p8(this));
    }

    public static /* synthetic */ void T0(AiVoiceChatActivity aiVoiceChatActivity, float f) {
        aiVoiceChatActivity.U1(f);
    }

    public static /* synthetic */ void U0(AiVoiceChatActivity aiVoiceChatActivity, AiChatModel aiChatModel) {
        aiVoiceChatActivity.L1(aiChatModel);
    }

    public static /* synthetic */ void V0(AiVoiceChatActivity aiVoiceChatActivity) {
        aiVoiceChatActivity.B1();
    }

    public static /* synthetic */ void W0(AiVoiceChatActivity aiVoiceChatActivity, View view) {
        aiVoiceChatActivity.Q1(view);
    }

    private /* synthetic */ void W1(View view) {
        B1();
    }

    public static /* synthetic */ void X0(AiVoiceChatActivity aiVoiceChatActivity, View view) {
        aiVoiceChatActivity.O1(view);
    }

    public static /* synthetic */ void Y0(AiVoiceChatActivity aiVoiceChatActivity, View view) {
        aiVoiceChatActivity.W1(view);
    }

    public static /* synthetic */ void Z0(AiVoiceChatActivity aiVoiceChatActivity, AiChatModel aiChatModel, String str) {
        aiVoiceChatActivity.Z1(aiChatModel, str);
    }

    public static /* synthetic */ void a1(AiVoiceChatActivity aiVoiceChatActivity) {
        aiVoiceChatActivity.X1();
    }

    private void a2() {
        AudioRecord audioRecord;
        try {
            try {
                try {
                    Process.setThreadPriority(-16);
                    byte[] bArr = new byte[this.h0];
                    while (this.U && (audioRecord = this.d0) != null) {
                        if (!this.V) {
                            try {
                                if (audioRecord.getRecordingState() == 3) {
                                    int i = this.d0.read(bArr, 0, this.h0);
                                    if (i > 0) {
                                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, i);
                                        PushAudioInputStream pushAudioInputStream = this.i0;
                                        if (pushAudioInputStream != null) {
                                            pushAudioInputStream.write(bArrCopyOfRange);
                                        }
                                        e34 e34Var = this.k0;
                                        if (e34Var != null) {
                                            e34Var.m(bArrCopyOfRange);
                                        }
                                        di5 di5Var = this.Y;
                                        if (di5Var != null) {
                                            di5Var.p(bArrCopyOfRange);
                                        }
                                        new Handler(Looper.getMainLooper()).post(new o8(this, yh.e(bArrCopyOfRange)));
                                    } else {
                                        SystemClock.sleep(10L);
                                    }
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                    AudioRecord audioRecord2 = this.d0;
                    if (audioRecord2 != null) {
                        audioRecord2.stop();
                        this.d0.release();
                        this.d0 = null;
                    }
                } catch (Throwable th) {
                    try {
                        AudioRecord audioRecord3 = this.d0;
                        if (audioRecord3 != null) {
                            audioRecord3.stop();
                            this.d0.release();
                            this.d0 = null;
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e3.printStackTrace();
                AudioRecord audioRecord4 = this.d0;
                if (audioRecord4 == null) {
                    return;
                }
                audioRecord4.stop();
                this.d0.release();
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public static /* synthetic */ void b1(AiVoiceChatActivity aiVoiceChatActivity) {
        aiVoiceChatActivity.R1();
    }

    private void b2() {
        try {
            int iK = this.R.k();
            if (iK == 0 && this.o0 == 0) {
                return;
            }
            PackageUsageModel packageUsageModel = this.X;
            if (packageUsageModel == null) {
                new m42().N(0, iK, this.o0);
                return;
            }
            packageUsageModel.setUseTranscriptionSpeechText(this.o0 - this.p0);
            this.X.setUsedChatsNum(iK);
            this.X.setServiceType(yo3.h);
            this.R.y(0);
            new m42().P(this.X);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* bridge */ /* synthetic */ sp0 c1(AiVoiceChatActivity aiVoiceChatActivity) {
        return aiVoiceChatActivity.Q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c2(int i) {
        try {
            if (i > p11.b) {
                p11.i(this, new y7(this), new z7(this));
                this.q0.postDelayed(new a8(this), 5000L);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* bridge */ /* synthetic */ int d1(AiVoiceChatActivity aiVoiceChatActivity) {
        return aiVoiceChatActivity.p0;
    }

    public static /* bridge */ /* synthetic */ Handler e1(AiVoiceChatActivity aiVoiceChatActivity) {
        return aiVoiceChatActivity.q0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void e2(String str, String str2, String str3) {
        try {
            e34 e34Var = new e34();
            this.k0 = e34Var;
            e34Var.k(str, str2, str3);
            this.k0.l(new AiVoiceChatActivity$c(this));
            runOnUiThread(new x7(this));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* bridge */ /* synthetic */ boolean f1(AiVoiceChatActivity aiVoiceChatActivity) {
        return aiVoiceChatActivity.U;
    }

    private void f2() {
        if (this.Z == null) {
            this.Z = new rz2(new String[]{gj2.h.getSpeechCode()});
        }
        PushAudioInputStream pushAudioInputStreamCreate = PushAudioInputStream.create();
        this.i0 = pushAudioInputStreamCreate;
        this.Z.H(pushAudioInputStreamCreate, new AiVoiceChatActivity$d(this));
    }

    public static /* bridge */ /* synthetic */ boolean g1(AiVoiceChatActivity aiVoiceChatActivity) {
        return aiVoiceChatActivity.l0;
    }

    private void g2() {
        try {
            AudioRecord audioRecord = this.d0;
            if (audioRecord == null || audioRecord.getState() != 1) {
                E1();
                AudioRecord audioRecord2 = this.d0;
                if (audioRecord2 == null) {
                    return;
                }
                if (audioRecord2.getState() != 1) {
                    return;
                }
            }
            this.d0.startRecording();
            this.U = true;
            i2();
            this.l0 = false;
            if (fy1.E.isEmpty()) {
                if (fy1.w && cl4.p(gj2.h.getTranslateCode())) {
                    e2(g85.b("q6v7//n+qq0="), g85.b("/P+rr6mv+P75rv7+qqiqpPiu/67/qqn8paX+/KSvpK4="), g85.b("0Pf+59PZyOrS2fau0PDI5cTwz/DHysjn0srIqNP3x/Q="));
                    if (this.Z == null) {
                        this.Z = new rz2(new String[]{gj2.h.getSpeechCode()});
                    }
                } else {
                    f2();
                }
                h2();
            } else {
                NodeInfoModel nodeInfoModel = (NodeInfoModel) fy1.E.get(0);
                if (cl4.o(nodeInfoModel.getAsrService())) {
                    this.k0 = null;
                    this.i0 = null;
                    this.l0 = true;
                    d2();
                    h2();
                } else {
                    if (cl4.L(nodeInfoModel.getAsrService(), gj2.h.getTranslateCode())) {
                        NodeServiceModel asrService = nodeInfoModel.getAsrService();
                        e2(asrService.getNodeDesc(), asrService.getNodeKey(), asrService.getNodeSecrest());
                    } else {
                        cl4.q(nodeInfoModel.getAsrService());
                        f2();
                    }
                    cl4.s(nodeInfoModel.getTtsService());
                    if (this.Z == null) {
                        this.Z = new rz2(new String[]{gj2.h.getSpeechCode()});
                    }
                    h2();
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

    public static /* bridge */ /* synthetic */ rz2 h1(AiVoiceChatActivity aiVoiceChatActivity) {
        return aiVoiceChatActivity.Z;
    }

    private void h2() {
        try {
            Thread thread = this.j0;
            if (thread != null) {
                try {
                    thread.join(200L);
                } catch (InterruptedException unused) {
                }
                this.j0 = null;
            }
            Thread thread2 = new Thread(new m8(this), "AudioRecordThread");
            this.j0 = thread2;
            thread2.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* bridge */ /* synthetic */ mv4 i1(AiVoiceChatActivity aiVoiceChatActivity) {
        return aiVoiceChatActivity.c0;
    }

    private void i2() {
        this.q0.post(this.r0);
        this.m0 = new Timer();
        AiVoiceChatActivity$e aiVoiceChatActivity.e = new AiVoiceChatActivity$e(this);
        this.n0 = aiVoiceChatActivity.e;
        this.m0.schedule(aiVoiceChatActivity.e, 0L, 1000L);
    }

    public static /* bridge */ /* synthetic */ PackageUsageModel j1(AiVoiceChatActivity aiVoiceChatActivity) {
        return aiVoiceChatActivity.X;
    }

    private void j2() {
        try {
            this.U = false;
            this.V = true;
            Thread thread = this.j0;
            if (thread != null) {
                try {
                    thread.join(500L);
                } catch (InterruptedException unused) {
                }
                this.j0 = null;
            }
            k2();
            di5 di5Var = this.Y;
            if (di5Var != null) {
                di5Var.m();
                this.Y = null;
            }
            rz2 rz2Var = this.Z;
            if (rz2Var != null) {
                rz2Var.N();
                this.Z = null;
            }
            es3 es3Var = this.S;
            if (es3Var != null) {
                es3Var.n();
                this.S = null;
            }
            mv4 mv4Var = this.c0;
            if (mv4Var != null) {
                mv4Var.d();
            }
            e34 e34Var = this.k0;
            if (e34Var != null) {
                e34Var.e();
                this.k0 = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* bridge */ /* synthetic */ nw3 k1(AiVoiceChatActivity aiVoiceChatActivity) {
        return aiVoiceChatActivity.R;
    }

    private void k2() {
        this.q0.removeCallbacks(this.r0);
        Timer timer = this.m0;
        if (timer != null) {
            timer.cancel();
            this.n0.cancel();
            this.m0 = null;
            this.n0 = null;
        }
    }

    public static /* bridge */ /* synthetic */ int l1(AiVoiceChatActivity aiVoiceChatActivity) {
        return aiVoiceChatActivity.e0;
    }

    private void l2(AiChatModel aiChatModel, String str) {
        new Thread(new f8(this, aiChatModel, str)).start();
    }

    public static /* bridge */ /* synthetic */ es3 m1(AiVoiceChatActivity aiVoiceChatActivity) {
        return aiVoiceChatActivity.S;
    }

    public static /* bridge */ /* synthetic */ int n1(AiVoiceChatActivity aiVoiceChatActivity) {
        return aiVoiceChatActivity.o0;
    }

    public static /* bridge */ /* synthetic */ di5 o1(AiVoiceChatActivity aiVoiceChatActivity) {
        return aiVoiceChatActivity.Y;
    }

    public static /* bridge */ /* synthetic */ void p1(AiVoiceChatActivity aiVoiceChatActivity, boolean z) {
        aiVoiceChatActivity.V = z;
    }

    public static /* bridge */ /* synthetic */ void q1(AiVoiceChatActivity aiVoiceChatActivity, int i) {
        aiVoiceChatActivity.o0 = i;
    }

    public static /* bridge */ /* synthetic */ void r1(AiVoiceChatActivity aiVoiceChatActivity) {
        aiVoiceChatActivity.y1();
    }

    public static /* bridge */ /* synthetic */ void s1(AiVoiceChatActivity aiVoiceChatActivity, String str, String str2) {
        aiVoiceChatActivity.D1(str, str2);
    }

    public static /* bridge */ /* synthetic */ void t1(AiVoiceChatActivity aiVoiceChatActivity, int i) {
        aiVoiceChatActivity.c2(i);
    }

    public static /* bridge */ /* synthetic */ void u1(AiVoiceChatActivity aiVoiceChatActivity) {
        aiVoiceChatActivity.j2();
    }

    public static /* bridge */ /* synthetic */ void v1(AiVoiceChatActivity aiVoiceChatActivity, AiChatModel aiChatModel, String str) {
        aiVoiceChatActivity.l2(aiChatModel, str);
    }

    private void w1(AiChatModel aiChatModel) {
        new Thread(new c8(this, aiChatModel)).start();
    }

    public final void C1(AiChatModel aiChatModel, String str) {
        if (aiChatModel.getUserMessage() == null) {
            return;
        }
        w1(aiChatModel);
        sp0 sp0Var = this.Q;
        if (sp0Var == null) {
            sp0Var = new sp0();
            this.Q = sp0Var;
        }
        sp0Var.c(this.W, aiChatModel.getUserMessage(), new AiVoiceChatActivity$b(this, aiChatModel, str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D1(String str, String str2) {
        try {
            this.V = true;
            runOnUiThread(new b8(this));
            C1(new AiChatModel(str2, "..."), str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void H1() {
        PackageUsageModel packageUsageModel = this.X;
        if (packageUsageModel != null) {
            packageUsageModel.setSourceLanguage(gj2.h.getTranslateCode());
        }
        g2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void K1(AiChatModel aiChatModel) {
        this.T.insert(aiChatModel);
        runOnUiThread(new e8(this, aiChatModel));
    }

    public final /* synthetic */ void L1(AiChatModel aiChatModel) {
        this.P.F(aiChatModel);
        z1();
        this.P.l();
        this.N.V(0, this.O.getHeight());
    }

    public final /* synthetic */ void M1() {
        this.P.l();
        this.N.V(0, this.O.getHeight());
    }

    public final /* synthetic */ void N1() {
        SoundWaveView soundWaveView = this.J;
        if (soundWaveView != null) {
            soundWaveView.c();
        }
        y1();
    }

    public final /* synthetic */ void R1() {
        this.V = false;
        y1();
    }

    public final /* synthetic */ void T1() {
        d2();
    }

    public final /* synthetic */ void U1(float f) {
        this.J.a(f);
    }

    public final /* synthetic */ void V1(View view) {
        A1();
    }

    public final /* synthetic */ void X1() {
        if (this.Y != null) {
            this.V = false;
            y1();
            this.Y.g();
        }
    }

    public final /* synthetic */ void Y1() {
        this.k0.g(gj2.h.getTranslateCode());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void Z1(AiChatModel aiChatModel, String str) {
        List<AiChatModel> list = this.T.get(aiChatModel.getUserMessage(), aiChatModel.getRecordTime());
        if (list.size() > 0) {
            AiChatModel aiChatModel2 = list.get(0);
            aiChatModel2.setAiMessage(str);
            this.T.update(aiChatModel2);
            runOnUiThread(new g8());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d2() {
        J1();
        runOnUiThread(new l8(this));
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.f);
        I1();
        F1();
        G1();
        H1();
    }

    @Override // defpackage.oo
    public void onDestroy() {
        super.onDestroy();
        j2();
        b2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void x1(AiChatModel aiChatModel, String str) {
        aiChatModel.setAiMessage(str);
        runOnUiThread(new d8(this));
    }

    public final void y1() {
        this.L.setDisplayedChild(!this.V ? 1 : 0);
    }

    public final void z1() {
        int iG = this.P.g();
        ViewSwitcher viewSwitcher = this.K;
        if (iG > 0) {
            viewSwitcher.setDisplayedChild(0);
        } else {
            viewSwitcher.setDisplayedChild(1);
        }
    }
}
