package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.R.style;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.media.AudioRecord;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.bumptech.glide.a;
import com.microsoft.cognitiveservices.speech.audio.PushAudioInputStream;
import defpackage.a6;
import defpackage.ar3;
import defpackage.b6;
import defpackage.bx4;
import defpackage.c6;
import defpackage.cj2;
import defpackage.cl4;
import defpackage.d6;
import defpackage.di5;
import defpackage.e34;
import defpackage.e6;
import defpackage.ej2;
import defpackage.f6;
import defpackage.fy1;
import defpackage.g6;
import defpackage.g85;
import defpackage.gj2;
import defpackage.h6;
import defpackage.i6;
import defpackage.j6;
import defpackage.jx2;
import defpackage.k43;
import defpackage.k6;
import defpackage.l6;
import defpackage.l91;
import defpackage.lq3;
import defpackage.m42;
import defpackage.m6;
import defpackage.mp4;
import defpackage.n6;
import defpackage.nw3;
import defpackage.o5;
import defpackage.o6;
import defpackage.oo;
import defpackage.p11;
import defpackage.p5;
import defpackage.p6;
import defpackage.p91;
import defpackage.q11;
import defpackage.q5;
import defpackage.q6;
import defpackage.r5;
import defpackage.rz2;
import defpackage.s42;
import defpackage.s5;
import defpackage.t5;
import defpackage.u5;
import defpackage.v5;
import defpackage.w5;
import defpackage.x5;
import defpackage.xg4;
import defpackage.y5;
import defpackage.yh;
import defpackage.yo3;
import defpackage.z5;
import defpackage.zo3;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import net.bitdynamic.bitdynamicapp.BleServices;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.R.color;
import net.bitdynamic.bitdynamicapp.R.drawable;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.mipmap;
import net.bitdynamic.bitdynamicapp.R.string;
import net.bitdynamic.bitdynamicapp.component.AudioWaveProgressBar;
import net.bitdynamic.bitdynamicapp.component.SoundWaveView;
import net.bitdynamic.bitdynamicapp.db.dao.AiMeetingDao;
import net.bitdynamic.bitdynamicapp.model.AiMeetingModel;
import net.bitdynamic.bitdynamicapp.model.DialogueModel;
import net.bitdynamic.bitdynamicapp.model.DialogueModel$DialogueType;
import net.bitdynamic.bitdynamicapp.model.NodeInfoModel;
import net.bitdynamic.bitdynamicapp.model.NodeServiceModel;
import net.bitdynamic.bitdynamicapp.model.PackageUsageModel;
import okio.Segment;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiMeetingDetailActivity extends oo {
    public d3 A0;
    public ImageView F;
    public ImageView G;
    public ImageView H;
    public AudioRecord H0;
    public ImageView I;
    public ImageView J;
    public ImageView K;
    public ImageView L;
    public LinearLayout M;
    public LinearLayout N;
    public int N0;
    public LinearLayout O;
    public PushAudioInputStream O0;
    public LinearLayout P;
    public rz2 P0;
    public LinearLayout Q;
    public LinearLayout R;
    public LinearLayout S;
    public Thread S0;
    public TextView T;
    public e34 T0;
    public TextView U;
    public TextView V;
    public TextView W;
    public TextView X;
    public TextView Y;
    public TextView Z;
    public MediaPlayer Z0;
    public TextView c0;
    public TextView d0;
    public TextView e0;
    public SoundWaveView f0;
    public AudioWaveProgressBar g0;
    public HorizontalScrollView h0;
    public NestedScrollView i0;
    public RecyclerView j0;
    public q11 k0;
    public Timer t0;
    public TimerTask u0;
    public AiMeetingModel x0;
    public AiMeetingModel y0;
    public AiMeetingDao z0;
    public List l0 = new ArrayList();
    public boolean m0 = false;
    public boolean n0 = false;
    public boolean o0 = false;
    public boolean p0 = false;
    public boolean q0 = false;
    public boolean r0 = false;
    public boolean s0 = false;
    public int v0 = 0;
    public int w0 = 0;
    public nw3 B0 = new nw3();
    public int C0 = 2;
    public final PackageUsageModel D0 = new PackageUsageModel();
    public final m42 E0 = new m42();
    public final Handler F0 = new Handler(Looper.getMainLooper());
    public di5 G0 = null;
    public volatile boolean I0 = false;
    public final Object J0 = new Object();
    public int K0 = 16000;
    public int L0 = 16;
    public int M0 = 2;
    public File Q0 = null;
    public FileOutputStream R0 = null;
    public bx4 U0 = null;
    public Handler V0 = new Handler();
    public Runnable W0 = new AiMeetingDetailActivity$f(this);
    public int X0 = 60;
    public File Y0 = null;

    public static /* bridge */ /* synthetic */ TextView A1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        return aiMeetingDetailActivity.W;
    }

    public static /* bridge */ /* synthetic */ TextView B1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        return aiMeetingDetailActivity.c0;
    }

    public static /* bridge */ /* synthetic */ di5 C1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        return aiMeetingDetailActivity.G0;
    }

    public static /* bridge */ /* synthetic */ void D1(AiMeetingDetailActivity aiMeetingDetailActivity, int i) {
        aiMeetingDetailActivity.w0 = i;
    }

    public static /* bridge */ /* synthetic */ void E1(AiMeetingDetailActivity aiMeetingDetailActivity, int i) {
        aiMeetingDetailActivity.X0 = i;
    }

    public static /* bridge */ /* synthetic */ void F1(AiMeetingDetailActivity aiMeetingDetailActivity, String str, boolean z) {
        aiMeetingDetailActivity.S1(str, z);
    }

    public static /* bridge */ /* synthetic */ void G1(AiMeetingDetailActivity aiMeetingDetailActivity, AiMeetingModel aiMeetingModel) {
        aiMeetingDetailActivity.K2(aiMeetingModel);
    }

    public static /* bridge */ /* synthetic */ void H1(AiMeetingDetailActivity aiMeetingDetailActivity, int i) {
        aiMeetingDetailActivity.M2(i);
    }

    public static /* synthetic */ void J0(AiMeetingDetailActivity aiMeetingDetailActivity) {
        aiMeetingDetailActivity.H2();
    }

    public static /* synthetic */ void K0(AiMeetingDetailActivity aiMeetingDetailActivity, View view) {
        aiMeetingDetailActivity.z2(view);
    }

    public static /* synthetic */ void L0(AiMeetingDetailActivity aiMeetingDetailActivity, MediaPlayer mediaPlayer) {
        aiMeetingDetailActivity.u2(mediaPlayer);
    }

    private void L2() {
        try {
            if (this.x0 != null) {
                int iK = this.B0.k();
                PackageUsageModel packageUsageModel = this.D0;
                if (packageUsageModel == null) {
                    this.E0.N(0, iK, this.x0.getDuration());
                    return;
                }
                packageUsageModel.setUseTranscriptionSpeechText(this.x0.getDuration() - this.v0);
                this.D0.setUsedChatsNum(iK);
                this.E0.P(this.D0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void M0(AiMeetingDetailActivity aiMeetingDetailActivity, View view) {
        aiMeetingDetailActivity.t2(view);
    }

    public static /* synthetic */ void N0(AiMeetingDetailActivity aiMeetingDetailActivity) {
        aiMeetingDetailActivity.k2();
    }

    public static /* synthetic */ void O0(AiMeetingDetailActivity aiMeetingDetailActivity) {
        aiMeetingDetailActivity.Q1();
    }

    public static /* synthetic */ void P0(AiMeetingDetailActivity aiMeetingDetailActivity, MediaPlayer mediaPlayer) {
        aiMeetingDetailActivity.v2(mediaPlayer);
    }

    public static /* synthetic */ void Q0(AiMeetingDetailActivity aiMeetingDetailActivity, View view) {
        aiMeetingDetailActivity.s2(view);
    }

    public static /* synthetic */ void R0(AiMeetingDetailActivity aiMeetingDetailActivity, View view) {
        aiMeetingDetailActivity.p2(view);
    }

    public static /* synthetic */ void S0(AiMeetingDetailActivity aiMeetingDetailActivity, View view) {
        aiMeetingDetailActivity.n2(view);
    }

    private void S2() {
        try {
            this.V0.post(this.W0);
            W2();
            V2();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void T0(AiMeetingDetailActivity aiMeetingDetailActivity) {
        aiMeetingDetailActivity.C2();
    }

    public static /* synthetic */ void U0(AiMeetingDetailActivity aiMeetingDetailActivity, View view) {
        aiMeetingDetailActivity.l2(view);
    }

    public static /* synthetic */ void V0(AiMeetingDetailActivity aiMeetingDetailActivity, cj2 cj2Var) {
        aiMeetingDetailActivity.B2(cj2Var);
    }

    public static /* synthetic */ void W0(Dialog dialog, View view) {
        dialog.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void W2() {
        if (this.y0 != null) {
            Q2();
        } else if (cl4.v(this)) {
            p11.b = 10800;
            U2();
        }
    }

    public static /* synthetic */ void X0(AiMeetingDetailActivity aiMeetingDetailActivity, File file, View view, Dialog dialog, View view2) {
        aiMeetingDetailActivity.A2(file, view, dialog, view2);
    }

    public static /* synthetic */ void Y0(AiMeetingDetailActivity aiMeetingDetailActivity, View view) {
        aiMeetingDetailActivity.m2(view);
    }

    public static /* synthetic */ void Z0(AiMeetingDetailActivity aiMeetingDetailActivity, View view) {
        aiMeetingDetailActivity.q2(view);
    }

    public static /* synthetic */ void a1(AiMeetingDetailActivity aiMeetingDetailActivity, View view) {
        aiMeetingDetailActivity.r2(view);
    }

    public static /* synthetic */ void b1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        aiMeetingDetailActivity.i2();
    }

    private void b2() {
        ImageView imageView = (ImageView) findViewById(R.id.S0);
        this.F = imageView;
        imageView.setOnClickListener(new m6(this));
        ImageView imageView2 = (ImageView) findViewById(R.id.j2);
        this.G = imageView2;
        imageView2.setOnClickListener(new n6(this));
        this.M = (LinearLayout) findViewById(R.id.l4);
        this.N = (LinearLayout) findViewById(R.id.T2);
        this.O = (LinearLayout) findViewById(R.id.s4);
        this.P = (LinearLayout) findViewById(R.id.L3);
        this.Q = (LinearLayout) findViewById(R.id.t4);
        this.R = (LinearLayout) findViewById(R.id.g3);
        this.S = (LinearLayout) findViewById(R.id.a4);
        TextView textView = (TextView) findViewById(R.id.M7);
        this.e0 = textView;
        textView.setText(ej2.b().getName());
        this.U = (TextView) findViewById(R.id.e8);
        this.T = (TextView) findViewById(R.id.f8);
        this.V = (TextView) findViewById(R.id.c8);
        this.W = (TextView) findViewById(R.id.A8);
        this.X = (TextView) findViewById(R.id.z8);
        this.Y = (TextView) findViewById(R.id.y8);
        this.c0 = (TextView) findViewById(R.id.e9);
        this.H = (ImageView) findViewById(R.id.O1);
        this.I = (ImageView) findViewById(R.id.J1);
        this.d0 = (TextView) findViewById(R.id.o8);
        this.Z = (TextView) findViewById(R.id.R6);
        this.g0 = (AudioWaveProgressBar) findViewById(R.id.y5);
        this.h0 = (HorizontalScrollView) findViewById(R.id.T5);
        this.J = (ImageView) findViewById(R.id.O0);
        this.K = (ImageView) findViewById(R.id.Y1);
        ImageView imageView3 = (ImageView) findViewById(R.id.B1);
        this.L = imageView3;
        imageView3.setOnClickListener(new o6(this));
        this.J.setOnClickListener(new p6(this));
        this.K.setOnClickListener(new q6(this));
        this.H.setOnClickListener(new p5(this));
        this.X.setOnClickListener(new q5(this));
        this.P.setOnClickListener(new r5(this));
        f2();
    }

    public static /* synthetic */ void c1(AiMeetingDetailActivity aiMeetingDetailActivity, v2 v2Var) {
        aiMeetingDetailActivity.w2(v2Var);
    }

    public static /* synthetic */ void d1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        aiMeetingDetailActivity.E2();
    }

    public static /* synthetic */ void e1(AiMeetingDetailActivity aiMeetingDetailActivity, View view) {
        aiMeetingDetailActivity.x2(view);
    }

    public static /* synthetic */ void f1(AiMeetingDetailActivity aiMeetingDetailActivity, float f) {
        aiMeetingDetailActivity.g2(f);
    }

    public static /* synthetic */ void g1(AiMeetingDetailActivity aiMeetingDetailActivity, View view, File file, View view2) {
        aiMeetingDetailActivity.h2(view, file, view2);
    }

    public static /* synthetic */ void h1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        aiMeetingDetailActivity.D2();
    }

    public static /* synthetic */ void i1(AiMeetingDetailActivity aiMeetingDetailActivity, View view) {
        aiMeetingDetailActivity.o2(view);
    }

    public static /* synthetic */ void j1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        aiMeetingDetailActivity.j2();
    }

    public static /* synthetic */ void k1(AiMeetingDetailActivity aiMeetingDetailActivity, View view) {
        aiMeetingDetailActivity.y2(view);
    }

    public static /* bridge */ /* synthetic */ AiMeetingModel l1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        return aiMeetingDetailActivity.x0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void l2(View view) {
        finish();
    }

    public static /* bridge */ /* synthetic */ int m1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        return aiMeetingDetailActivity.w0;
    }

    private /* synthetic */ void m2(View view) {
        L1();
    }

    public static /* bridge */ /* synthetic */ boolean n1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        return aiMeetingDetailActivity.n0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void n2(View view) {
        AiMeetingModel aiMeetingModel = this.y0;
        if (aiMeetingModel != null) {
            if (TextUtils.isEmpty(aiMeetingModel.getSummary()) && !this.B0.b()) {
                H0(getString(R.string.G2));
                return;
            }
            fy1.n = null;
            Intent intent = new Intent((Context) this, (Class<?>) AiMeetingSummaryActivity.class);
            intent.putExtra("meeting", this.y0);
            xg4.f().E(true);
            startActivity(intent);
        }
    }

    public static /* bridge */ /* synthetic */ boolean o1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        return aiMeetingDetailActivity.m0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void o2(View view) {
        AiMeetingModel aiMeetingModel = this.y0;
        if (aiMeetingModel != null) {
            if (TextUtils.isEmpty(aiMeetingModel.getSummary()) && !this.B0.b()) {
                H0(getString(R.string.G2));
                return;
            }
            fy1.n = null;
            Intent intent = new Intent((Context) this, (Class<?>) AiMeetingSummaryActivity.class);
            intent.putExtra("meeting", this.y0);
            xg4.f().E(false);
            startActivity(intent);
        }
    }

    public static /* bridge */ /* synthetic */ ImageView p1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        return aiMeetingDetailActivity.H;
    }

    public static /* bridge */ /* synthetic */ MediaPlayer q1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        return aiMeetingDetailActivity.Z0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void q2(View view) {
        this.m0 = true;
        this.o0 = false;
        boolean z = this.n0;
        this.n0 = !z;
        this.H.setImageResource(!z ? R.mipmap.k0 : R.mipmap.i0);
        this.W.setText(getString(this.n0 ? R.string.W1 : R.string.q1));
        if (!this.n0) {
            S2();
            return;
        }
        a3();
        try {
            SoundWaveView soundWaveView = this.f0;
            if (soundWaveView != null) {
                soundWaveView.c();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* bridge */ /* synthetic */ PackageUsageModel r1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        return aiMeetingDetailActivity.D0;
    }

    private /* synthetic */ void r2(View view) {
        R1();
    }

    public static /* bridge */ /* synthetic */ nw3 s1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        return aiMeetingDetailActivity.B0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void s2(View view) {
        Intent intent = new Intent((Context) this, (Class<?>) LanguageActivity.class);
        intent.putExtra("isTencent", this.s0);
        this.A0.a(intent);
    }

    public static /* bridge */ /* synthetic */ AudioWaveProgressBar t1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        return aiMeetingDetailActivity.g0;
    }

    public static /* bridge */ /* synthetic */ int u1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        return aiMeetingDetailActivity.X0;
    }

    public static /* bridge */ /* synthetic */ int v1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        return aiMeetingDetailActivity.v0;
    }

    public static /* bridge */ /* synthetic */ boolean w1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        return aiMeetingDetailActivity.r0;
    }

    public static /* bridge */ /* synthetic */ TextView x1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        return aiMeetingDetailActivity.T;
    }

    public static /* bridge */ /* synthetic */ TextView y1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        return aiMeetingDetailActivity.d0;
    }

    public static /* bridge */ /* synthetic */ TextView z1(AiMeetingDetailActivity aiMeetingDetailActivity) {
        return aiMeetingDetailActivity.Y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void A2(File file, View view, Dialog dialog, View view2) {
        file.delete();
        runOnUiThread(new b6(this, view));
        String imgUrlList = this.x0.getImgUrlList();
        if (imgUrlList != null) {
            JSONArray array = JSON.parseArray(imgUrlList);
            array.remove(file.getName());
            this.x0.setImgUrlList(array.toJSONString());
        }
        dialog.dismiss();
    }

    public final /* synthetic */ void B2(cj2 cj2Var) {
        this.T0.g(cj2Var.getTranslateCode());
    }

    public final /* synthetic */ void C2() {
        this.G0.g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void D2() {
        d2();
        runOnUiThread(new e6(this));
        T2();
    }

    public final /* synthetic */ void E2() {
        MediaPlayer mediaPlayer = this.Z0;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            return;
        }
        this.Z0.stop();
        this.Z0.release();
        this.Z0 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F2() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(getPackageManager()) != null) {
            File fileP1 = P1();
            this.Y0 = fileP1;
            if (fileP1 != null) {
                intent.putExtra("output", FileProvider.h(this, "net.bitdynamic.bitdynamicapp.fileprovider", fileP1));
                startActivityForResult(intent, 101);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G2(String str) {
        try {
            if (str == null) {
                H0(getString(R.string.Q1));
                return;
            }
            File file = new File(getExternalCacheDir(), str);
            if (!file.exists()) {
                H0(getString(R.string.Q1));
                file.getAbsolutePath();
                return;
            }
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.Z0 = mediaPlayer;
            mediaPlayer.setDataSource(file.getAbsolutePath());
            this.Z0.prepareAsync();
            this.Z0.setOnPreparedListener(new s5(this));
            this.Z0.setOnCompletionListener(new t5(this));
        } catch (IOException e) {
            e.printStackTrace();
            e.getMessage();
        }
    }

    public final void H2() {
        AudioRecord audioRecord;
        int i;
        FileOutputStream fileOutputStream;
        try {
            try {
                Process.setThreadPriority(-16);
                int i2 = this.N0;
                byte[] bArr = new byte[i2];
                loop0: while (true) {
                    int i3 = 0;
                    while (true) {
                        if (!this.m0 || this.n0 || this.I0 || this.H0 == null) {
                            break loop0;
                        }
                        try {
                            synchronized (this) {
                                audioRecord = this.H0;
                            }
                            if (audioRecord != null && !this.I0) {
                                if (audioRecord.getRecordingState() == 3) {
                                    synchronized (this.J0) {
                                        if (this.H0 == audioRecord && !this.I0 && this.m0 && !this.n0) {
                                            i = audioRecord.read(bArr, 0, i2);
                                            if (this.I0 || !this.m0) {
                                                break loop0;
                                                break loop0;
                                            }
                                            if (i <= 0) {
                                                i3++;
                                                if (i == -6) {
                                                    Log.w("AABB", "AudioRecord dead object, breaking loop");
                                                    break loop0;
                                                }
                                                if (i3 > 10) {
                                                    Log.w("AABB", "AudioRecord consecutive read errors: " + i3 + ", breaking loop");
                                                    break loop0;
                                                }
                                                SystemClock.sleep(50L);
                                            } else {
                                                try {
                                                    fileOutputStream = this.R0;
                                                } catch (Exception e) {
                                                    e = e;
                                                    i3 = 0;
                                                    e.printStackTrace();
                                                    if (this.I0) {
                                                        this.m0 = false;
                                                        this.I0 = true;
                                                        J2();
                                                    }
                                                }
                                            }
                                        } else {
                                            break loop0;
                                        }
                                    }
                                } else {
                                    SystemClock.sleep(10L);
                                }
                            } else {
                                break loop0;
                                break loop0;
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.write(bArr, 0, i);
                    }
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, i);
                    PushAudioInputStream pushAudioInputStream = this.O0;
                    if (pushAudioInputStream != null) {
                        pushAudioInputStream.write(bArrCopyOfRange);
                    }
                    e34 e34Var = this.T0;
                    if (e34Var != null) {
                        e34Var.m(bArrCopyOfRange);
                    }
                    di5 di5Var = this.G0;
                    if (di5Var != null) {
                        di5Var.p(bArrCopyOfRange);
                    }
                    bx4 bx4Var = this.U0;
                    if (bx4Var != null) {
                        bx4Var.p(bArrCopyOfRange);
                    }
                    I1(bArrCopyOfRange);
                }
            } catch (Throwable th) {
                this.m0 = false;
                this.I0 = true;
                J2();
                throw th;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        this.m0 = false;
        this.I0 = true;
        J2();
    }

    public final void I1(byte[] bArr) {
        this.F0.post(new d6(this, yh.e(bArr)));
    }

    public final void I2() {
        this.A0 = V(new c3(), new l6(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J1(File file) {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.S0, (ViewGroup) this.M, false);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.w1);
        imageView.setOnClickListener(new k6(this, viewInflate, file));
        a.u(this).q(file).y0(imageView);
        this.h0.setVisibility(0);
        this.M.addView(viewInflate);
    }

    public final void J2() {
        synchronized (this.J0) {
            AudioRecord audioRecord = this.H0;
            if (audioRecord != null) {
                try {
                    audioRecord.stop();
                } catch (Exception unused) {
                }
                try {
                    this.H0.release();
                } catch (Exception unused2) {
                }
                this.H0 = null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K1() {
        if (!this.p0) {
            Y1();
            Y2();
            return;
        }
        this.N.setBackgroundResource(R.drawable.j);
        this.I.setImageResource(R.mipmap.m);
        this.d0.setTextColor(mk0.b(this, R.color.p));
        AiMeetingModel aiMeetingModel = this.y0;
        if (aiMeetingModel != null) {
            G2(aiMeetingModel.getFileName());
        }
    }

    public final void K2(AiMeetingModel aiMeetingModel) {
        if (this.B0.b()) {
            new s42().e(this.C0, TextUtils.isEmpty(aiMeetingModel.getLanguage()) ? ej2.b().getEnName() : aiMeetingModel.getLanguage(), aiMeetingModel.getContent(), new AiMeetingDetailActivity$b(this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L1() {
        if (ar3.q(this)) {
            F2();
        } else {
            ar3.A(this);
        }
    }

    public final void M1() {
        try {
            androidx.appcompat.app.a aVar = p11.a;
            if (aVar != null && aVar.isShowing()) {
                p11.a.dismiss();
                p11.a = null;
            }
            int duration = this.x0.getDuration() - this.v0;
            this.v0 = this.x0.getDuration();
            if (duration > 0) {
                PackageUsageModel packageUsageModel = this.D0;
                if (packageUsageModel == null) {
                    this.E0.N(0, 0, duration);
                    return;
                }
                packageUsageModel.setUseTranscriptionSpeechText(0);
                PackageUsageModel packageUsageModel2 = new PackageUsageModel();
                packageUsageModel2.setSourceLanguage(this.D0.getSourceLanguage());
                packageUsageModel2.setUseTranscriptionSpeechText(duration);
                packageUsageModel2.setServiceType(yo3.d);
                this.E0.P(packageUsageModel2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M2(int i) {
        try {
            if (i > p11.b) {
                p11.i(this, new f6(this), new g6(this));
                this.V0.postDelayed(new h6(this), 5000L);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N1(File file) {
        FileOutputStream fileOutputStream;
        AiMeetingModel aiMeetingModel = this.x0;
        if (aiMeetingModel == null) {
            return;
        }
        aiMeetingModel.setFileName(g85.e.format(new Date(this.x0.getTime())) + ".wav");
        File file2 = new File(getExternalCacheDir(), this.x0.getFileName());
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                try {
                    long length = file.length() + 36;
                    int i = this.K0;
                    long j = i * 2;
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
                    long length2 = file.length();
                    fileOutputStream = fileOutputStream2;
                    try {
                        fileOutputStream.write(new byte[]{82, 73, 70, 70, b, b2, b3, b4, 87, 65, 86, 69, 102, 109, 116, 32, 16, 0, 0, 0, 1, 0, 1, 0, b5, b6, b7, b8, b9, b10, b11, b12, 2, 0, 16, 0, 100, 97, 116, 97, (byte) (length2 & 255), (byte) ((length2 >> 8) & 255), (byte) ((length2 >> 16) & 255), (byte) ((length2 >> 24) & 255)});
                        byte[] bArr = new byte[Segment.SHARE_MINIMUM];
                        while (true) {
                            int i2 = fileInputStream.read(bArr);
                            if (i2 <= 0) {
                                fileOutputStream.close();
                                fileInputStream.close();
                                return;
                            }
                            fileOutputStream.write(bArr, 0, i2);
                        }
                    } catch (Throwable th) {
                        th = th;
                        Throwable th2 = th;
                        try {
                            fileOutputStream.close();
                            throw th2;
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                            throw th2;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream = fileOutputStream2;
                }
            } catch (Throwable th5) {
                try {
                    fileInputStream.close();
                    throw th5;
                } catch (Throwable th6) {
                    th5.addSuppressed(th6);
                    throw th5;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N2(View view, File file) {
        Dialog dialog = new Dialog(this, R.style.Theme.Black.NoTitleBar.Fullscreen);
        dialog.setContentView(R.layout.q0);
        ImageView imageView = (ImageView) dialog.findViewById(R.id.o1);
        TextView textView = (TextView) dialog.findViewById(R.id.P6);
        textView.setVisibility(this.y0 != null ? 8 : 0);
        textView.setOnClickListener(new u5(this, file, view, dialog));
        a.u(this).q(file).y0(imageView);
        imageView.setOnClickListener(new v5(dialog));
        dialog.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O1() {
        StringBuilder sb = new StringBuilder();
        AiMeetingModel aiMeetingModel = this.y0;
        if (aiMeetingModel != null) {
            sb.append(g85.i(aiMeetingModel.getDuration()));
            sb.append("\n");
            sb.append(this.y0.getTitle());
            sb.append("\n");
            sb.append(g85.d.format(Long.valueOf(this.y0.getTime())));
            sb.append("\n");
            sb.append(this.y0.getLocation());
            sb.append("\n\n");
            if (!this.q0 || TextUtils.isEmpty(this.y0.getSummary())) {
                sb.append(this.y0.getContent());
                sb.append("\n");
            } else {
                sb.append(this.y0.getSummary());
                sb.append("\n");
            }
            if (TextUtils.isEmpty(sb.toString())) {
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
            intent.putExtra("android.intent.extra.TEXT", sb.toString());
            startActivity(Intent.createChooser(intent, ""));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O2(String str, String str2, String str3) {
        try {
            cj2 cj2VarB = ej2.b();
            e34 e34Var = new e34();
            this.T0 = e34Var;
            e34Var.k(str, str2, str3);
            this.T0.l(new AiMeetingDetailActivity$e(this));
            runOnUiThread(new y5(this, cj2VarB));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final File P1() {
        try {
            return File.createTempFile("JPEG_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()) + "_", ".jpg", getExternalFilesDir(Environment.DIRECTORY_PICTURES));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P2(cj2 cj2Var) {
        k43.e().f(this);
        this.P0 = new rz2(new String[]{cj2Var.getSpeechCode()});
        PushAudioInputStream pushAudioInputStreamCreate = PushAudioInputStream.create();
        this.O0 = pushAudioInputStreamCreate;
        this.P0.H(pushAudioInputStreamCreate, new AiMeetingDetailActivity$d(this));
    }

    public final void Q1() {
        try {
            androidx.appcompat.app.a aVar = p11.a;
            if (aVar == null || !aVar.isShowing()) {
                return;
            }
            p11.a.dismiss();
            p11.a = null;
            R1();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void Q2() {
        int duration = this.Z0.getDuration();
        this.t0 = new Timer();
        AiMeetingDetailActivity$g aiMeetingDetailActivity.g = new AiMeetingDetailActivity$g(this, duration);
        this.u0 = aiMeetingDetailActivity.g;
        this.t0.schedule(aiMeetingDetailActivity.g, 0L, duration / 100);
    }

    public final void R1() {
        this.o0 = true;
        Z2();
        new Handler().postDelayed(new o5(this), 500L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R2() {
        this.z0 = MyApplication.e.aiMeetingDao();
        this.m0 = true;
        this.n0 = false;
        cl4.y(this, true);
        d3(true);
        Intent intent = new Intent((Context) this, (Class<?>) BleServices.class);
        intent.setAction("ACTION_START_RECORD");
        startService(intent);
        W1();
        S2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S1(String str, boolean z) {
        String str2;
        if (!this.l0.isEmpty()) {
            List list = this.l0;
            if (((DialogueModel) list.get(list.size() - 1)).isRecognizing()) {
                List list2 = this.l0;
                list2.remove(list2.size() - 1);
            }
        }
        DialogueModel dialogueModel = new DialogueModel(str, DialogueModel$DialogueType.MEETTING);
        if (z) {
            dialogueModel.setRecognizing(true);
        } else {
            if (this.x0.getContent() == null) {
                str2 = "";
            } else {
                str2 = this.x0.getContent() + "\n";
            }
            this.x0.setContent(str2 + str);
        }
        this.l0.add(dialogueModel);
        this.k0.C(this.l0);
        runOnUiThread(new c6(this));
    }

    public final void T1() {
        try {
            if (this.o0) {
                new Thread(new x5(this)).start();
            }
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
    }

    public final void T2() {
        try {
            this.I0 = false;
            AudioRecord audioRecord = this.H0;
            if (audioRecord == null || audioRecord.getState() != 1) {
                U1();
                AudioRecord audioRecord2 = this.H0;
                if (audioRecord2 == null) {
                    return;
                }
                if (audioRecord2.getState() != 1) {
                    return;
                }
            }
            this.H0.startRecording();
            Thread thread = this.S0;
            if (thread != null) {
                this.S0 = null;
                try {
                    thread.join(200L);
                } catch (InterruptedException unused) {
                }
            }
            Thread thread2 = new Thread(new w5(this), "AudioRecordThread");
            this.S0 = thread2;
            thread2.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void U1() {
        try {
            e3();
            J2();
            this.m0 = true;
            int minBufferSize = AudioRecord.getMinBufferSize(this.K0, this.L0, this.M0);
            this.N0 = minBufferSize;
            this.H0 = new AudioRecord(1, this.K0, this.L0, this.M0, minBufferSize * 4);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void U2() {
        this.t0 = new Timer();
        this.X0 = 60;
        AiMeetingDetailActivity$h aiMeetingDetailActivity.h = new AiMeetingDetailActivity$h(this);
        this.u0 = aiMeetingDetailActivity.h;
        this.t0.schedule(aiMeetingDetailActivity.h, 0L, 500L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V1() {
        try {
            if (this.Q0 == null) {
                this.Q0 = new File(getExternalCacheDir(), "meeting_" + this.x0.getTime() + ".pcm");
                this.R0 = new FileOutputStream(this.Q0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void V2() {
        NodeInfoModel nodeInfoModel;
        NodeServiceModel asrService;
        cj2 cj2VarB = ej2.b();
        V1();
        if (!fy1.E.isEmpty() && (nodeInfoModel = (NodeInfoModel) fy1.E.get(0)) != null && (asrService = nodeInfoModel.getAsrService()) != null && NodeServiceModel.SERVICE_TENCENT.equals(asrService.getServiceNode())) {
            String nodeDesc = asrService.getNodeDesc();
            String nodeSecrest = asrService.getNodeSecrest();
            String nodeKey = asrService.getNodeKey();
            String nodeEndpoint = asrService.getNodeEndpoint();
            bx4 bx4Var = new bx4();
            this.U0 = bx4Var;
            bx4Var.n(nodeDesc, nodeSecrest, nodeKey, nodeDesc, nodeEndpoint);
            this.U0.g(gj2.h(cj2VarB.getTranslateCode()), cj2VarB.getSpeechCode());
            this.U0.q(new AiMeetingDetailActivity$c(this));
            T2();
            return;
        }
        if (fy1.E.isEmpty()) {
            if (fy1.w && cl4.p(cj2VarB.getTranslateCode())) {
                O2(g85.b("q6v7//n+qq0="), g85.b("/P+rr6mv+P75rv7+qqiqpPiu/67/qqn8paX+/KSvpK4="), g85.b("0Pf+59PZyOrS2fau0PDI5cTwz/DHysjn0srIqNP3x/Q="));
            } else {
                P2(cj2VarB);
            }
            T2();
            return;
        }
        NodeInfoModel nodeInfoModel2 = (NodeInfoModel) fy1.E.get(0);
        if (cl4.o(nodeInfoModel2.getAsrService())) {
            this.T0 = null;
            this.O0 = null;
            X2();
        } else {
            if (cl4.L(nodeInfoModel2.getAsrService(), cj2VarB.getTranslateCode())) {
                NodeServiceModel asrService2 = nodeInfoModel2.getAsrService();
                O2(asrService2.getNodeDesc(), asrService2.getNodeKey(), asrService2.getNodeSecrest());
            } else {
                cl4.q(nodeInfoModel2.getAsrService());
                P2(cj2VarB);
            }
            T2();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W1() {
        Date date = new Date();
        this.U.setText(g85.d.format(date));
        if (!"".equals(fy1.k)) {
            this.S.setVisibility(0);
            this.V.setText(fy1.k);
        }
        this.T.setText(getString(R.string.X0));
        AiMeetingModel aiMeetingModel = new AiMeetingModel(getString(R.string.X0), "", date.getTime());
        this.x0 = aiMeetingModel;
        aiMeetingModel.setLanguage(ej2.b().getEnName());
        this.x0.setLocation(fy1.k);
        V1();
    }

    public final void X1() {
        try {
            if (this.y0 == null) {
                PackageUsageModel packageUsageModelB = zo3.b();
                if (packageUsageModelB != null && packageUsageModelB.getUseTranscriptionSpeechText() > 0) {
                    this.E0.P(packageUsageModelB);
                }
                this.D0.setServiceType(yo3.d);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void X2() {
        new Thread(new a6(this)).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y1() {
        this.d0.setTextColor(mk0.b(this, R.color.k));
        this.N.setBackgroundResource(R.drawable.n);
        this.I.setImageResource(R.mipmap.j0);
        this.g0.setProgress(0.0f);
        AiMeetingModel aiMeetingModel = this.y0;
        if (aiMeetingModel != null) {
            this.d0.setText(g85.i(aiMeetingModel.getDuration()));
        }
    }

    public final void Y2() {
        b3();
        new Handler().postDelayed(new j6(this), 500L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z1() {
        this.i0 = findViewById(R.id.R5);
        this.j0 = findViewById(R.id.K5);
        this.j0.setLayoutManager(new LinearLayoutManager(this));
        q11 q11Var = new q11(this, this.l0);
        this.k0 = q11Var;
        this.j0.setAdapter(q11Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z2() {
        d3(false);
        Intent intent = new Intent((Context) this, (Class<?>) BleServices.class);
        intent.setAction("ACTION_STOP_RECORD");
        startService(intent);
        T1();
        a3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a2() {
        s2.l(this, new String[]{"android.permission.RECORD_AUDIO"}, 5);
        this.f0 = (SoundWaveView) findViewById(R.id.Z5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a3() {
        try {
            cl4.y(this, false);
            k43.e().g();
            this.I0 = true;
            this.m0 = false;
            this.n0 = true;
            this.V0.removeCallbacks(this.W0);
            b3();
            f3();
            Thread thread = this.S0;
            if (thread != null) {
                try {
                    thread.join(3000L);
                } catch (InterruptedException unused) {
                }
                this.S0 = null;
            }
            J2();
            rz2 rz2Var = this.P0;
            if (rz2Var != null) {
                rz2Var.O();
                this.P0 = null;
            }
            e34 e34Var = this.T0;
            if (e34Var != null) {
                e34Var.e();
                this.T0 = null;
            }
            PushAudioInputStream pushAudioInputStream = this.O0;
            if (pushAudioInputStream != null) {
                pushAudioInputStream.close();
                this.O0 = null;
            }
            di5 di5Var = this.G0;
            if (di5Var != null) {
                di5Var.m();
                this.G0 = null;
            }
            this.I0 = false;
            bx4 bx4Var = this.U0;
            if (bx4Var != null) {
                bx4Var.f();
                this.U0 = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void b3() {
        try {
            TimerTask timerTask = this.u0;
            if (timerTask != null) {
                timerTask.cancel();
                this.u0 = null;
            }
            Timer timer = this.t0;
            if (timer != null) {
                timer.cancel();
                this.t0 = null;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c2() {
        JSONArray array;
        if (this.y0 == null) {
            PackageUsageModel packageUsageModel = this.D0;
            if (packageUsageModel != null) {
                packageUsageModel.setSourceLanguage(ej2.b().getTranslateCode());
            }
            a2();
            R2();
            this.N.setVisibility(8);
            this.O.setVisibility(0);
            this.Q.setVisibility(0);
            this.R.setVisibility(8);
            return;
        }
        this.O.setVisibility(8);
        this.N.setVisibility(0);
        this.Q.setVisibility(8);
        this.R.setVisibility(0);
        this.T.setText(this.y0.getTitle());
        this.U.setText(g85.d.format(Long.valueOf(this.y0.getTime())));
        this.Z.setText(g85.i(this.y0.getDuration()));
        if (!TextUtils.isEmpty(this.y0.getLocation())) {
            this.S.setVisibility(0);
            this.V.setText(this.y0.getLocation());
        }
        if (this.y0.getContent() != null) {
            for (String str : this.y0.getContent().trim().split("\n")) {
                this.l0.add(new DialogueModel(str, DialogueModel$DialogueType.MEETTING));
            }
        }
        if (this.y0.getImgUrlList() != null && (array = JSON.parseArray(this.y0.getImgUrlList())) != null && array.size() > 0) {
            String absolutePath = getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath();
            for (int i = 0; i < array.size(); i++) {
                File file = new File(absolutePath, array.getString(i));
                if (file.exists()) {
                    J1(file);
                } else {
                    file.getAbsolutePath();
                }
            }
        }
        K1();
        this.I.setOnClickListener(new z5(this));
    }

    public final void c3() {
        try {
            rz2 rz2Var = this.P0;
            if (rz2Var != null) {
                rz2Var.O();
            }
            if (this.G0 != null) {
                this.G0.n(cl4.l(ej2.b().getTranslateCode()));
            }
            V2();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final void d2() {
        if (this.G0 == null) {
            try {
                di5 di5Var = new di5();
                this.G0 = di5Var;
                di5Var.l();
                this.G0.n(cl4.l(ej2.b().getTranslateCode()));
                this.G0.o(new AiMeetingDetailActivity$a(this));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d3(boolean z) {
        View decorView = getWindow().getDecorView();
        if (!z) {
            decorView.setSystemGestureExclusionRects(Collections.EMPTY_LIST);
        } else {
            int i = (int) (getResources().getDisplayMetrics().density * 30.0f);
            decorView.setSystemGestureExclusionRects(Arrays.asList(new Rect(0, 0, i, decorView.getHeight()), new Rect(decorView.getWidth() - i, 0, decorView.getWidth(), decorView.getHeight())));
        }
    }

    public final boolean e2(cj2 cj2Var) {
        return gj2.q().contains(cj2Var.getTranslateCode());
    }

    public final void e3() {
        Thread thread = this.S0;
        if (thread != null && thread != Thread.currentThread()) {
            try {
                thread.join(3000L);
            } catch (InterruptedException unused) {
            }
        }
        this.S0 = null;
    }

    public final void f2() {
        NodeInfoModel nodeInfoModel;
        if (this.y0 != null || fy1.E.isEmpty() || (nodeInfoModel = (NodeInfoModel) fy1.E.get(0)) == null) {
            return;
        }
        if (NodeServiceModel.SERVICE_TENCENT.equals(nodeInfoModel.getAsrService().getServiceNode()) && fy1.E.size() == 1) {
            this.s0 = true;
        }
        if (cl4.o(nodeInfoModel.getAsrService())) {
            d2();
        }
    }

    public final void f3() {
        AudioRecord audioRecord;
        synchronized (this.J0) {
            audioRecord = this.H0;
        }
        if (audioRecord != null) {
            try {
                audioRecord.stop();
            } catch (Exception unused) {
            }
        }
    }

    public final /* synthetic */ void g2(float f) {
        SoundWaveView soundWaveView = this.f0;
        if (soundWaveView != null) {
            soundWaveView.a(f);
        }
    }

    public final /* synthetic */ void h2(View view, File file, View view2) {
        N2(view, file);
    }

    public final /* synthetic */ void i2() {
        this.k0.l();
        this.i0.V(0, this.j0.getHeight());
    }

    public final /* synthetic */ void j2() {
        this.i0.post(new i6(this));
    }

    public final /* synthetic */ void k2() {
        N1(this.Q0);
        this.Q0.delete();
        AiMeetingModel aiMeetingModel = this.x0;
        if (aiMeetingModel != null && !TextUtils.isEmpty(aiMeetingModel.getContent()) && this.B0.b()) {
            p91.h(this.x0);
        }
        this.z0.insert(this.x0);
        L2();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        File file;
        super/*bt1*/.onActivityResult(i, i2, intent);
        if (i == 101 && i2 == -1 && (file = this.Y0) != null) {
            file.getName();
            AiMeetingModel aiMeetingModel = this.x0;
            if (aiMeetingModel != null) {
                String imgUrlList = aiMeetingModel.getImgUrlList();
                JSONArray jSONArray = imgUrlList == null ? new JSONArray() : JSON.parseArray(imgUrlList);
                jSONArray.add(this.Y0.getName());
                this.x0.setImgUrlList(jSONArray.toJSONString());
            }
            J1(this.Y0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        if (this.y0 != null) {
            super/*xg0*/.onBackPressed();
        } else if (this.m0) {
            Toast.makeText((Context) this, (CharSequence) getString(R.string.R1), 0).show();
        } else {
            R1();
        }
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        setContentView(R.layout.c);
        this.y0 = (AiMeetingModel) xg4.f().a().e();
        if (bundle != null && (string = bundle.getString("photoFile")) != null) {
            this.Y0 = new File(string);
        }
        b2();
        X1();
        Z1();
        c2();
        I2();
    }

    @Override // defpackage.oo
    public void onDestroy() {
        super.onDestroy();
        try {
            this.m0 = false;
            this.n0 = true;
            Y2();
            a3();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @mp4(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(jx2 jx2Var) {
        if (jx2Var.b() == 8) {
            AiMeetingModel aiMeetingModelA = jx2Var.a();
            AiMeetingModel aiMeetingModel = this.y0;
            if (aiMeetingModel == null || aiMeetingModelA == null || aiMeetingModel.getId() != aiMeetingModelA.getId()) {
                return;
            }
            this.y0.setSummary(aiMeetingModelA.getSummary());
        }
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super/*bt1*/.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 2006) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                lq3.i(true);
            } else {
                F2();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestoreInstanceState(Bundle bundle) {
        super/*android.app.Activity*/.onRestoreInstanceState(bundle);
        String string = bundle.getString("photoFile");
        if (string != null) {
            this.Y0 = new File(string);
        }
    }

    public void onResume() {
        AiMeetingModel aiMeetingModel;
        super/*bt1*/.onResume();
        AiMeetingModel aiMeetingModel2 = this.y0;
        if (aiMeetingModel2 == null || (aiMeetingModel = fy1.n) == null) {
            return;
        }
        aiMeetingModel2.setSummary(aiMeetingModel.getSummary());
    }

    public void onSaveInstanceState(Bundle bundle) {
        super/*xg0*/.onSaveInstanceState(bundle);
        File file = this.Y0;
        if (file != null) {
            bundle.putString("photoFile", file.getAbsolutePath());
        }
    }

    @Override // defpackage.oo
    public void onStart() {
        super.onStart();
        l91.c().p(this);
    }

    @Override // defpackage.oo
    public void onStop() {
        super.onStop();
        l91.c().r(this);
    }

    public final /* synthetic */ void p2(View view) {
        O1();
    }

    public final /* synthetic */ void t2(View view) {
        this.p0 = !this.p0;
        K1();
    }

    public final /* synthetic */ void u2(MediaPlayer mediaPlayer) {
        mediaPlayer.start();
        W2();
    }

    public final /* synthetic */ void v2(MediaPlayer mediaPlayer) {
        Y2();
        this.p0 = false;
        Y1();
    }

    public final /* synthetic */ void w2(v2 v2Var) {
        Intent intentA;
        cj2 cj2Var;
        if (v2Var.b() != -1 || (intentA = v2Var.a()) == null || (cj2Var = (cj2) intentA.getSerializableExtra("language")) == null) {
            return;
        }
        cj2 cj2VarB = ej2.b();
        ej2.U(cj2Var);
        this.e0.setText(cj2Var.getName());
        AiMeetingModel aiMeetingModel = this.x0;
        if (aiMeetingModel != null) {
            aiMeetingModel.setLanguage(cj2Var.getEnName());
        }
        PackageUsageModel packageUsageModel = this.D0;
        if (packageUsageModel != null) {
            packageUsageModel.setSourceLanguage(cj2Var.getTranslateCode());
        }
        if (this.s0) {
            return;
        }
        if (e2(cj2VarB) && e2(cj2Var)) {
            return;
        }
        c3();
    }

    public final /* synthetic */ void x2(View view) {
        M1();
    }

    public final /* synthetic */ void y2(View view) {
        Q1();
    }

    public final /* synthetic */ void z2(View view) {
        this.M.removeView(view);
    }
}
