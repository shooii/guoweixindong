package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Context;
import android.content.Intent;
import android.media.AudioFormat.Builder;
import android.media.AudioPlaybackCaptureConfiguration.Builder;
import android.media.AudioRecord;
import android.media.AudioRecord.Builder;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.a;
import com.microsoft.cognitiveservices.speech.audio.PushAudioInputStream;
import defpackage.ah4;
import defpackage.ar3;
import defpackage.ar4;
import defpackage.br4;
import defpackage.bx4;
import defpackage.cj2;
import defpackage.cl4;
import defpackage.cr4;
import defpackage.di5;
import defpackage.dr4;
import defpackage.e34;
import defpackage.ei5;
import defpackage.ej2;
import defpackage.fy1;
import defpackage.g85;
import defpackage.gh5.l;
import defpackage.gj2;
import defpackage.iq4;
import defpackage.jq4;
import defpackage.k43;
import defpackage.kq4;
import defpackage.l35;
import defpackage.lq4;
import defpackage.m42;
import defpackage.mq4;
import defpackage.nq4;
import defpackage.oo;
import defpackage.oq4;
import defpackage.p11;
import defpackage.pq4;
import defpackage.qq4;
import defpackage.rq4;
import defpackage.rz2;
import defpackage.sq4;
import defpackage.tq4;
import defpackage.uq4;
import defpackage.vq4;
import defpackage.wq4;
import defpackage.xq4;
import defpackage.yo3;
import defpackage.yq4;
import defpackage.zo3;
import defpackage.zq4;
import java.util.Arrays;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import net.bitdynamic.bitdynamicapp.BleServices;
import net.bitdynamic.bitdynamicapp.MyMediaProjectionService;
import net.bitdynamic.bitdynamicapp.R.color;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.component.TSwitchView;
import net.bitdynamic.bitdynamicapp.model.NodeInfoModel;
import net.bitdynamic.bitdynamicapp.model.NodeServiceModel;
import net.bitdynamic.bitdynamicapp.model.PackageUsageModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SubtitleTranslationActivity extends oo {
    public static Handler v0;
    public TextView F;
    public TextView G;
    public cj2 H;
    public cj2 I;
    public TSwitchView J;
    public d3 K;
    public d3 L;
    public d3 M;
    public Timer Q;
    public TimerTask R;
    public LinearLayout U;
    public LinearLayout V;
    public TextView W;
    public TextView X;
    public rz2 d0;
    public AudioRecord e0;
    public int i0;
    public PushAudioInputStream j0;
    public Thread k0;
    public e34 l0;
    public ah4 r0;
    public MediaProjection N = null;
    public final PackageUsageModel O = new PackageUsageModel();
    public final m42 P = new m42();
    public int S = 0;
    public int T = 0;
    public int Y = 2;
    public boolean Z = false;
    public boolean c0 = false;
    public int f0 = 16000;
    public int g0 = 16;
    public int h0 = 2;
    public l35 m0 = null;
    public ei5 n0 = new ei5();
    public di5 o0 = null;
    public final StringBuilder p0 = new StringBuilder();
    public final StringBuilder q0 = new StringBuilder();
    public bx4 s0 = null;
    public final Handler t0 = new Handler();
    public Runnable u0 = new SubtitleTranslationActivity$h(this);

    /* JADX WARN: Multi-variable type inference failed */
    private void A1() {
        this.U.setBackgroundTintList(getColorStateList(R.color.m));
        this.V.setBackgroundTintList(getColorStateList(R.color.m));
        this.W.setTextColor(getColor(R.color.u));
        this.X.setTextColor(getColor(R.color.u));
    }

    private void B1() {
        if (this.d0 == null) {
            this.d0 = new rz2(new String[]{this.H.getSpeechCode()});
        }
    }

    private void C1() {
        try {
            PackageUsageModel packageUsageModelI = zo3.i();
            if (packageUsageModelI != null && packageUsageModelI.getUsedTranslateDuration() > 0) {
                this.P.P(packageUsageModelI);
            }
            this.O.setServiceType(yo3.j);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void D1() {
        NodeInfoModel nodeInfoModel;
        findViewById(R.id.S0).setOnClickListener(new wq4(this));
        this.F = (TextView) findViewById(R.id.R7);
        this.G = (TextView) findViewById(R.id.G8);
        findViewById(R.id.P3).setOnClickListener(new xq4(this));
        findViewById(R.id.z4).setOnClickListener(new yq4(this));
        this.H = ej2.Q();
        this.I = ej2.P();
        cj2 cj2Var = this.H;
        if (cj2Var != null) {
            this.F.setText(cj2Var.getName());
            this.O.setSourceLanguage(this.H.getTranslateCode());
        }
        cj2 cj2Var2 = this.I;
        if (cj2Var2 != null) {
            this.G.setText(cj2Var2.getName());
            this.O.setTargetLanguage(this.I.getTranslateCode());
        }
        this.J = (TSwitchView) findViewById(R.id.f6);
        u1(false);
        this.J.setOnSwitchChangedListener(new zq4(this));
        this.Y = 2;
        y1();
        if (fy1.E.isEmpty() || (nodeInfoModel = (NodeInfoModel) fy1.E.get(0)) == null) {
            return;
        }
        if (NodeServiceModel.SERVICE_TENCENT.equals(nodeInfoModel.getAsrService().getServiceNode()) && fy1.E.size() == 1) {
            this.c0 = true;
        }
        cl4.o(nodeInfoModel.getAsrService());
    }

    private void E1() {
        if (this.o0 == null) {
            try {
                di5 di5Var = new di5();
                this.o0 = di5Var;
                di5Var.l();
                this.o0.n(cl4.l(this.H.getTranslateCode()));
                this.o0.o(new SubtitleTranslationActivity$c(this));
                ei5 ei5Var = this.n0;
                if (ei5Var == null) {
                    ei5Var = new ei5();
                    this.n0 = ei5Var;
                }
                ei5Var.f();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static /* synthetic */ void J0(SubtitleTranslationActivity subtitleTranslationActivity, String str) {
        subtitleTranslationActivity.W1(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void J1(View view) {
        finish();
    }

    public static /* synthetic */ void K0(SubtitleTranslationActivity subtitleTranslationActivity, v2 v2Var) {
        subtitleTranslationActivity.P1(v2Var);
    }

    private /* synthetic */ void K1(View view) {
        d2(true);
    }

    public static /* synthetic */ void L0(SubtitleTranslationActivity subtitleTranslationActivity, View view) {
        subtitleTranslationActivity.L1(view);
    }

    private /* synthetic */ void L1(View view) {
        d2(false);
    }

    public static /* synthetic */ void M0(SubtitleTranslationActivity subtitleTranslationActivity, View view) {
        subtitleTranslationActivity.I1(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void M1(View view) {
        this.M.a(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + getPackageName())));
    }

    public static /* synthetic */ void N0(SubtitleTranslationActivity subtitleTranslationActivity, boolean z) {
        subtitleTranslationActivity.G1(z);
    }

    public static /* synthetic */ void O0(SubtitleTranslationActivity subtitleTranslationActivity, View view) {
        subtitleTranslationActivity.S1(view);
    }

    public static /* synthetic */ void P0(SubtitleTranslationActivity subtitleTranslationActivity, boolean z) {
        subtitleTranslationActivity.F1(z);
    }

    public static /* synthetic */ void Q0(SubtitleTranslationActivity subtitleTranslationActivity) {
        subtitleTranslationActivity.w1();
    }

    public static /* synthetic */ void R0(SubtitleTranslationActivity subtitleTranslationActivity, boolean z) {
        subtitleTranslationActivity.N1(z);
    }

    public static /* synthetic */ void S0(SubtitleTranslationActivity subtitleTranslationActivity) {
        subtitleTranslationActivity.X1();
    }

    public static /* synthetic */ void T0(SubtitleTranslationActivity subtitleTranslationActivity, View view) {
        subtitleTranslationActivity.H1(view);
    }

    public static /* synthetic */ void U0(SubtitleTranslationActivity subtitleTranslationActivity, v2 v2Var) {
        subtitleTranslationActivity.Q1(v2Var);
    }

    public static /* synthetic */ void V0(SubtitleTranslationActivity subtitleTranslationActivity, v2 v2Var) {
        subtitleTranslationActivity.R1(v2Var);
    }

    public static /* synthetic */ void W0(SubtitleTranslationActivity subtitleTranslationActivity) {
        subtitleTranslationActivity.O1();
    }

    public static /* synthetic */ void X0(SubtitleTranslationActivity subtitleTranslationActivity) {
        subtitleTranslationActivity.V1();
    }

    public static /* synthetic */ void Y0(SubtitleTranslationActivity subtitleTranslationActivity, View view) {
        subtitleTranslationActivity.J1(view);
    }

    private void Y1() {
        AudioRecord audioRecord;
        try {
            try {
                Process.setThreadPriority(-16);
                int i = this.i0;
                byte[] bArr = new byte[i];
                while (this.Z && this.e0 != null) {
                    try {
                        synchronized (this) {
                            try {
                                audioRecord = this.e0;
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
                            if (!this.Z) {
                                break;
                            }
                            if (i2 > 0) {
                                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, i2);
                                PushAudioInputStream pushAudioInputStream = this.j0;
                                if (pushAudioInputStream != null) {
                                    pushAudioInputStream.write(bArrCopyOfRange);
                                }
                                e34 e34Var = this.l0;
                                if (e34Var != null) {
                                    e34Var.m(bArrCopyOfRange);
                                }
                                di5 di5Var = this.o0;
                                if (di5Var != null) {
                                    di5Var.p(bArrCopyOfRange);
                                }
                                ah4 ah4Var = this.r0;
                                if (ah4Var != null) {
                                    ah4Var.h(bArrCopyOfRange);
                                }
                                bx4 bx4Var = this.s0;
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
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            q2();
        } catch (Throwable th2) {
            q2();
            throw th2;
        }
    }

    public static /* synthetic */ void Z0(SubtitleTranslationActivity subtitleTranslationActivity, View view) {
        subtitleTranslationActivity.T1(view);
    }

    private void Z1() {
        this.K = V(new c3(), new ar4(this));
        this.L = V(new c3(), new br4(this));
        this.M = V(new c3(), new cr4(this));
    }

    public static /* synthetic */ void a1(SubtitleTranslationActivity subtitleTranslationActivity, View view) {
        subtitleTranslationActivity.K1(view);
    }

    public static /* synthetic */ gh5 b1(View view, gh5 gh5Var) {
        s92 s92VarF = gh5Var.f(gh5.l.c());
        view.setPadding(s92VarF.a, s92VarF.b, s92VarF.c, s92VarF.d);
        return gh5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b2() {
        try {
            if (this.S > p11.b) {
                p11.i(this, new sq4(this), new uq4(this));
                this.t0.postDelayed(new vq4(this), 5000L);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void c1(SubtitleTranslationActivity subtitleTranslationActivity) {
        subtitleTranslationActivity.Y1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c2(String str, String str2, String str3) {
        try {
            e34 e34Var = new e34();
            this.l0 = e34Var;
            e34Var.k(str, str2, str3);
            this.l0.l(new SubtitleTranslationActivity$d(this));
            runOnUiThread(new qq4(this));
            this.m0 = new l35();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void d1(SubtitleTranslationActivity subtitleTranslationActivity, View view) {
        subtitleTranslationActivity.M1(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void d2(boolean z) {
        Intent intent = new Intent((Context) this, (Class<?>) LanguageActivity.class);
        intent.putExtra("side", z);
        intent.putExtra("isTencent", this.c0);
        this.K.a(intent);
    }

    public static /* synthetic */ void e1(SubtitleTranslationActivity subtitleTranslationActivity, View view) {
        subtitleTranslationActivity.U1(view);
    }

    public static /* bridge */ /* synthetic */ int f1(SubtitleTranslationActivity subtitleTranslationActivity) {
        return subtitleTranslationActivity.T;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void f2() {
        k43.e().f(this);
        B1();
        PushAudioInputStream pushAudioInputStreamCreate = PushAudioInputStream.create();
        this.j0 = pushAudioInputStreamCreate;
        this.d0.H(pushAudioInputStreamCreate, new SubtitleTranslationActivity$e(this));
    }

    public static /* bridge */ /* synthetic */ Handler g1(SubtitleTranslationActivity subtitleTranslationActivity) {
        return subtitleTranslationActivity.t0;
    }

    public static /* bridge */ /* synthetic */ PackageUsageModel h1(SubtitleTranslationActivity subtitleTranslationActivity) {
        return subtitleTranslationActivity.O;
    }

    private void h2() {
        try {
            Thread thread = this.k0;
            if (thread != null) {
                this.k0 = null;
                try {
                    thread.join(200L);
                } catch (InterruptedException unused) {
                }
            }
            Thread thread2 = new Thread(new pq4(this), "AudioRecordThread");
            this.k0 = thread2;
            thread2.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* bridge */ /* synthetic */ int i1(SubtitleTranslationActivity subtitleTranslationActivity) {
        return subtitleTranslationActivity.S;
    }

    public static /* bridge */ /* synthetic */ di5 j1(SubtitleTranslationActivity subtitleTranslationActivity) {
        return subtitleTranslationActivity.o0;
    }

    private void j2() {
        p11.b = 10800;
        this.t0.post(this.u0);
        this.Q = new Timer();
        SubtitleTranslationActivity$g subtitleTranslationActivity.g = new SubtitleTranslationActivity$g(this);
        this.R = subtitleTranslationActivity.g;
        this.Q.schedule(subtitleTranslationActivity.g, 0L, 1000L);
    }

    public static /* bridge */ /* synthetic */ void k1(SubtitleTranslationActivity subtitleTranslationActivity, int i) {
        subtitleTranslationActivity.S = i;
    }

    public static /* bridge */ /* synthetic */ void l1(SubtitleTranslationActivity subtitleTranslationActivity, String str, boolean z) {
        subtitleTranslationActivity.r1(str, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void l2() {
        E1();
        runOnUiThread(new rq4(this));
        h2();
    }

    public static /* bridge */ /* synthetic */ void m1(SubtitleTranslationActivity subtitleTranslationActivity, String str, boolean z) {
        subtitleTranslationActivity.s1(str, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void m2() {
        Intent intent = new Intent((Context) this, (Class<?>) MyMediaProjectionService.class);
        intent.setAction("ACTION_STOP_MEDIA_PROJECTION");
        startService(intent);
    }

    public static /* bridge */ /* synthetic */ void n1(SubtitleTranslationActivity subtitleTranslationActivity) {
        subtitleTranslationActivity.b2();
    }

    public static /* bridge */ /* synthetic */ void o1(SubtitleTranslationActivity subtitleTranslationActivity) {
        subtitleTranslationActivity.n2();
    }

    public static void o2() {
        if (v0 != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            v0.sendMessage(messageObtain);
        }
    }

    public static /* bridge */ /* synthetic */ void p1(SubtitleTranslationActivity subtitleTranslationActivity, String str) {
        subtitleTranslationActivity.s2(str);
    }

    public static /* bridge */ /* synthetic */ void q1(SubtitleTranslationActivity subtitleTranslationActivity, String str, String str2) {
        subtitleTranslationActivity.t2(str, str2);
    }

    private synchronized void q2() {
        AudioRecord audioRecord = this.e0;
        if (audioRecord != null) {
            try {
                audioRecord.stop();
            } catch (Exception unused) {
            }
            try {
                this.e0.release();
            } catch (Exception unused2) {
            }
            this.e0 = null;
        }
    }

    private void r2() {
        this.t0.removeCallbacks(this.u0);
        Timer timer = this.Q;
        if (timer != null) {
            timer.cancel();
            this.R.cancel();
            this.Q = null;
            this.R = null;
        }
    }

    private void t2(String str, String str2) {
        try {
            String strM = cl4.m(this.H.getTranslateCode());
            String strM2 = cl4.m(this.I.getTranslateCode());
            if (Objects.equals(strM, str2) || Objects.equals(strM2, str2)) {
                r1(str, false);
                String strC = this.n0.c(strM, strM2, str);
                if (strC != null) {
                    s1(strC, false);
                }
            }
        } catch (Exception e) {
            e.toString();
        }
    }

    private void v1() {
        try {
            a aVar = p11.a;
            if (aVar != null && aVar.isShowing()) {
                p11.a.dismiss();
                p11.a = null;
            }
            int i = this.S;
            int i2 = i - this.T;
            this.T = i;
            if (i2 > 0) {
                PackageUsageModel packageUsageModel = this.O;
                if (packageUsageModel == null) {
                    this.P.N(i2, 0, 0);
                    return;
                }
                packageUsageModel.setUsedTranslateDuration(0);
                PackageUsageModel packageUsageModel2 = new PackageUsageModel();
                packageUsageModel2.setSourceLanguage(this.O.getSourceLanguage());
                packageUsageModel2.setTargetLanguage(this.O.getTargetLanguage());
                packageUsageModel2.setUsedTranslateDuration(i2);
                packageUsageModel2.setServiceType(yo3.j);
                this.P.P(packageUsageModel2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void w1() {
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

    private void x1() {
        try {
            q2();
            int minBufferSize = AudioRecord.getMinBufferSize(this.f0, this.g0, this.h0);
            this.i0 = minBufferSize;
            int i = minBufferSize * 4;
            if (this.N != null) {
                this.e0 = new AudioRecord.Builder().setAudioPlaybackCaptureConfig(new AudioPlaybackCaptureConfiguration.Builder(this.N).addMatchingUsage(1).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(this.h0).setSampleRate(this.f0).setChannelMask(this.g0).build()).setBufferSizeInBytes(i).build();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void z1() {
        v0 = new SubtitleTranslationActivity$a(this, Looper.getMainLooper());
    }

    public final /* synthetic */ void F1(boolean z) {
        this.J.post(new kq4(this, z));
    }

    public final /* synthetic */ void G1(boolean z) {
        this.J.setOn(z);
    }

    public final /* synthetic */ void H1(View view) {
        t1(R.id.M4);
    }

    public final /* synthetic */ void I1(View view) {
        t1(R.id.I4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void N1(boolean z) {
        if (!z) {
            BleServices.D();
            n2();
            return;
        }
        if (!cl4.w(this)) {
            u1(false);
            return;
        }
        if (!ar3.o(this)) {
            u1(false);
            ar3.x(this);
        } else if (Settings.canDrawOverlays(this)) {
            a2();
        } else {
            ar3.C(this, new oq4(this));
        }
    }

    public final /* synthetic */ void O1() {
        int i = this.S;
        if (i > 0) {
            try {
                PackageUsageModel packageUsageModel = this.O;
                if (packageUsageModel == null) {
                    this.P.N(i, 0, 0);
                } else {
                    packageUsageModel.setUsedTranslateDuration(i - this.T);
                    this.P.P(this.O);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final /* synthetic */ void P1(v2 v2Var) {
        Intent intentA;
        cj2 cj2Var;
        if (v2Var.b() != -1 || (intentA = v2Var.a()) == null || (cj2Var = (cj2) intentA.getSerializableExtra("language")) == null) {
            return;
        }
        if (intentA.getBooleanExtra("side", true)) {
            ej2.l0(cj2Var);
            this.H = cj2Var;
            this.F.setText(cj2Var.getName());
            this.O.setSourceLanguage(cj2Var.getTranslateCode());
            return;
        }
        ej2.k0(cj2Var);
        this.I = cj2Var;
        this.G.setText(cj2Var.getName());
        this.O.setTargetLanguage(cj2Var.getTranslateCode());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void Q1(v2 v2Var) {
        if (v2Var.b() != -1) {
            Log.w("AABB", "用户拒绝授予屏幕采集权限");
            BleServices.D();
            m2();
            u1(false);
            return;
        }
        try {
            this.N = ((MediaProjectionManager) getSystemService("media_projection")).getMediaProjection(v2Var.b(), v2Var.a());
            i2();
        } catch (Exception e) {
            u1(false);
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void R1(v2 v2Var) {
        if (v2Var.b() == 0) {
            if (Settings.canDrawOverlays(this)) {
                a2();
            } else {
                u1(false);
                BleServices.D();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void S1(View view) {
        this.L.a(((MediaProjectionManager) getSystemService("media_projection")).createScreenCaptureIntent());
    }

    public final /* synthetic */ void T1(View view) {
        v1();
    }

    public final /* synthetic */ void U1(View view) {
        w1();
    }

    public final /* synthetic */ void V1() {
        this.l0.g(this.H.getTranslateCode());
    }

    public final /* synthetic */ void W1(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        r1(str.trim(), false);
        s2(str.trim());
    }

    public final /* synthetic */ void X1() {
        this.o0.g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a2() {
        e2();
        ar3.E(this, new jq4(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e2() {
        Intent intent = new Intent((Context) this, (Class<?>) MyMediaProjectionService.class);
        intent.setAction("ACTION_START_MEDIA_PROJECTION");
        startService(intent);
    }

    public void g2() {
        try {
            this.p0.setLength(0);
            this.q0.setLength(0);
            this.Z = true;
            AudioRecord audioRecord = this.e0;
            if (audioRecord == null || audioRecord.getState() != 1) {
                x1();
                AudioRecord audioRecord2 = this.e0;
                if (audioRecord2 == null) {
                    return;
                }
                if (audioRecord2.getState() != 1) {
                    return;
                }
            }
            this.e0.startRecording();
            if (this.Y == 0) {
                k2();
                h2();
                return;
            }
            if (fy1.E.isEmpty()) {
                if (fy1.w && cl4.p(this.H.getTranslateCode())) {
                    c2(g85.b("q6v7//n+qq0="), g85.b("/P+rr6mv+P75rv7+qqiqpPiu/67/qqn8paX+/KSvpK4="), g85.b("0Pf+59PZyOrS2fau0PDI5cTwz/DHysjn0srIqNP3x/Q="));
                    l35 l35Var = this.m0;
                    if (l35Var != null) {
                        l35Var.d();
                    }
                    B1();
                } else {
                    f2();
                    l35 l35Var2 = this.m0;
                    if (l35Var2 == null) {
                        l35Var2 = new l35();
                        this.m0 = l35Var2;
                    }
                    l35Var2.d();
                }
                h2();
            } else {
                NodeInfoModel nodeInfoModel = (NodeInfoModel) fy1.E.get(0);
                NodeServiceModel asrService = nodeInfoModel.getAsrService();
                if (asrService != null && NodeServiceModel.SERVICE_TENCENT.equals(asrService.getServiceNode())) {
                    String nodeDesc = asrService.getNodeDesc();
                    String nodeSecrest = asrService.getNodeSecrest();
                    String nodeKey = asrService.getNodeKey();
                    String nodeEndpoint = asrService.getNodeEndpoint();
                    bx4 bx4Var = new bx4();
                    this.s0 = bx4Var;
                    bx4Var.n(nodeDesc, nodeSecrest, nodeKey, nodeDesc, nodeEndpoint);
                    this.s0.g(gj2.h(this.H.getTranslateCode()), this.H.getSpeechCode());
                    this.s0.q(new SubtitleTranslationActivity$b(this));
                    l35 l35Var3 = this.m0;
                    if (l35Var3 == null) {
                        l35Var3 = new l35();
                        this.m0 = l35Var3;
                    }
                    l35Var3.b(nodeInfoModel.getTranslateService());
                    h2();
                    return;
                }
                if (cl4.o(nodeInfoModel.getAsrService())) {
                    this.l0 = null;
                    this.j0 = null;
                    l2();
                } else {
                    if (this.Y == 1) {
                        ah4 ah4Var = new ah4();
                        this.r0 = ah4Var;
                        ah4Var.i(new lq4(this));
                        this.r0.d("en");
                        l35 l35Var4 = new l35();
                        this.m0 = l35Var4;
                        l35Var4.b(nodeInfoModel.getTranslateService());
                        h2();
                        return;
                    }
                    if (cl4.L(nodeInfoModel.getAsrService(), this.H.getTranslateCode())) {
                        NodeServiceModel asrService2 = nodeInfoModel.getAsrService();
                        c2(asrService2.getNodeDesc(), asrService2.getNodeKey(), asrService2.getNodeSecrest());
                        l35 l35Var5 = this.m0;
                        if (l35Var5 != null) {
                            l35Var5.b(nodeInfoModel.getTranslateService());
                        }
                    } else {
                        cl4.q(nodeInfoModel.getAsrService());
                        f2();
                        l35 l35Var6 = new l35();
                        this.m0 = l35Var6;
                        l35Var6.b(nodeInfoModel.getTranslateService());
                    }
                    cl4.s(nodeInfoModel.getTtsService());
                    B1();
                    h2();
                }
            }
            rz2 rz2Var = this.d0;
            if (rz2Var != null) {
                rz2Var.w();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void i2() {
        BleServices.h0(1);
        g2();
        j2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k2() {
        k43.e().f(this);
        this.d0 = new rz2(new String[]{this.H.getSpeechCode(), this.I.getSpeechCode()});
        PushAudioInputStream pushAudioInputStreamCreate = PushAudioInputStream.create();
        this.j0 = pushAudioInputStreamCreate;
        this.d0.L(pushAudioInputStreamCreate, new SubtitleTranslationActivity$f(this));
    }

    public final void n2() {
        p2();
        m2();
        u1(false);
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e61.a(this);
        setContentView(R.layout.U);
        va5.o0(findViewById(R.id.m5), new tq4());
        D1();
        Z1();
        z1();
        C1();
    }

    @Override // defpackage.oo
    public void onDestroy() {
        super.onDestroy();
        BleServices.D();
        n2();
        new Thread(new iq4(this)).start();
    }

    public void p2() {
        try {
            this.Z = false;
            k43.e().g();
            r2();
            Thread thread = this.k0;
            if (thread != null) {
                try {
                    thread.join(500L);
                } catch (InterruptedException unused) {
                }
                this.k0 = null;
            }
            PushAudioInputStream pushAudioInputStream = this.j0;
            if (pushAudioInputStream != null) {
                pushAudioInputStream.close();
                this.j0 = null;
            }
            rz2 rz2Var = this.d0;
            if (rz2Var != null) {
                rz2Var.N();
                this.d0.O();
                this.d0 = null;
            }
            di5 di5Var = this.o0;
            if (di5Var != null) {
                di5Var.m();
                this.o0 = null;
            }
            e34 e34Var = this.l0;
            if (e34Var != null) {
                e34Var.e();
                this.l0 = null;
            }
            ah4 ah4Var = this.r0;
            if (ah4Var != null) {
                ah4Var.c();
                this.r0 = null;
            }
            bx4 bx4Var = this.s0;
            if (bx4Var != null) {
                bx4Var.f();
                this.s0 = null;
            }
            this.p0.setLength(0);
            this.q0.setLength(0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void r1(String str, boolean z) {
        StringBuilder sb = this.p0;
        if (!z) {
            sb.append("\n");
            sb.append(str);
            BleServices.c0(this.p0.toString());
        } else {
            BleServices.c0(sb.toString() + "\n" + str);
        }
    }

    public final void s1(String str, boolean z) {
        StringBuilder sb = this.q0;
        if (!z) {
            sb.append("\n");
            sb.append(str);
            BleServices.e0(this.q0.toString(), false);
        } else {
            BleServices.e0(sb.toString() + "\n" + str, false);
        }
    }

    public final void s2(String str) {
        try {
            l35 l35Var = this.m0;
            if (l35Var == null) {
                return;
            }
            String strE = l35Var.e(this.H.getTranslateCode(), this.I.getTranslateCode(), str);
            if (TextUtils.isEmpty(strE)) {
                return;
            }
            s1(strE, false);
        } catch (Exception e) {
            e.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t1(int i) {
        A1();
        if (i == R.id.M4) {
            this.Y = 0;
            this.U.setBackgroundTintList(getColorStateList(R.color.n));
            this.W.setTextColor(getColor(R.color.o));
        } else if (i == R.id.I4) {
            this.Y = 2;
            this.V.setBackgroundTintList(getColorStateList(R.color.n));
            this.X.setTextColor(getColor(R.color.o));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u1(boolean z) {
        runOnUiThread(new dr4(this, z));
    }

    public final void y1() {
        if (m42.V.equals("https://dev.console.bitdynamic.net/prod-api/")) {
            ((LinearLayout) findViewById(R.id.d4)).setVisibility(0);
            this.U = (LinearLayout) findViewById(R.id.M4);
            this.V = (LinearLayout) findViewById(R.id.I4);
            this.W = (TextView) findViewById(R.id.Q8);
            this.X = (TextView) findViewById(R.id.N8);
            t1(R.id.I4);
            this.U.setOnClickListener(new mq4(this));
            this.V.setOnClickListener(new nq4(this));
        }
    }
}
