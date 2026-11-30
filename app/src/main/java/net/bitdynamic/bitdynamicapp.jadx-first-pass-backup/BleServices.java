package net.bitdynamic.bitdynamicapp;

import defpackage.*;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.ActivityManager.AppTask;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import android.os.PowerManager.WakeLock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowManager.LayoutParams;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.ExoPlayer.b;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.a;
import defpackage.as;
import defpackage.bs;
import defpackage.fy1;
import defpackage.jx2;
import defpackage.l91;
import defpackage.lr;
import defpackage.m42;
import defpackage.mp4;
import defpackage.mr;
import defpackage.nr;
import defpackage.or;
import defpackage.pr;
import defpackage.pw3;
import defpackage.qr;
import defpackage.rr;
import defpackage.sr;
import defpackage.tr;
import defpackage.ur;
import defpackage.vd1;
import defpackage.vr;
import defpackage.wr;
import defpackage.xg4;
import defpackage.xr;
import defpackage.yr;
import defpackage.zr;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.bitdynamic.bitdynamicapp.model.FaceDialogueModel;
import net.bitdynamic.bitdynamicapp.model.VoiceModel;
import net.bitdynamic.bitdynamicapp.model.VoicePlayModel;
import net.bitdynamic.bitdynamicapp.view.CallTranslateActivity;
import net.bitdynamic.bitdynamicapp.view.SubtitleTranslationActivity;
import net.bitdynamic.bitdynamicapp.view.VoicePlayActivity;
import okhttp3.OkHttpClient;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class BleServices extends Service {
    public static BleServices q;
    public PowerManager.WakeLock a;
    public WindowManager c;
    public View d;
    public ExoPlayer e;
    public ValueAnimator f;
    public TextView j;
    public TextView k;
    public NestedScrollView l;
    public NestedScrollView m;
    public RecyclerView n;
    public vd1 o;
    public final Handler b = new Handler(Looper.getMainLooper());
    public File g = null;
    public Handler h = new Handler();
    public Runnable i = new BleServices$c(this);
    public final List p = new ArrayList();

    public static void D() {
        BleServices bleServices = q;
        if (bleServices != null) {
            bleServices.E();
        }
    }

    public static void V() {
        q.U();
    }

    public static /* synthetic */ void a(BleServices bleServices, View view) {
        bleServices.K(view);
    }

    public static /* synthetic */ void b() {
        q.F();
    }

    public static /* synthetic */ void c(BleServices bleServices, View view) {
        bleServices.L(view);
    }

    public static void c0(String str) {
        BleServices bleServices = q;
        if (bleServices != null) {
            bleServices.b0(new or(str));
        }
    }

    public static /* synthetic */ void d(BleServices bleServices, View view) {
        bleServices.M(view);
    }

    public static void d0(String str) {
        e0(str, true);
    }

    public static /* synthetic */ void e(BleServices bleServices) {
        bleServices.Z();
    }

    public static void e0(String str, boolean z) {
        BleServices bleServices = q;
        if (bleServices != null) {
            bleServices.b0(new mr(str, z));
        }
    }

    public static /* synthetic */ void f(ImageView imageView, ValueAnimator valueAnimator) {
        imageView.setRotation(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static void f0() {
        BleServices bleServices = q;
        if (bleServices != null) {
            bleServices.b0(new yr());
        }
    }

    public static /* synthetic */ void g(String str) {
        q.l0(str);
    }

    public static void g0() {
        h0(0);
    }

    public static /* synthetic */ void h(BleServices bleServices, VoicePlayModel voicePlayModel, View view) {
        bleServices.N(voicePlayModel, view);
    }

    public static void h0(int i) {
        BleServices bleServices = q;
        if (bleServices != null) {
            bleServices.b0(new zr());
        }
    }

    public static /* synthetic */ void i(BleServices bleServices) {
        bleServices.R();
    }

    public static /* synthetic */ void j(BleServices bleServices) {
        bleServices.S();
    }

    public static /* synthetic */ void k(BleServices bleServices) {
        bleServices.T();
    }

    public static /* synthetic */ void l(String str, boolean z) {
        q.m0(str, z);
    }

    public static /* synthetic */ void m(BleServices bleServices) {
        bleServices.Q();
    }

    public static /* synthetic */ void n(BleServices bleServices, View view) {
        bleServices.P(view);
    }

    public static /* synthetic */ void o(BleServices bleServices, View view) {
        bleServices.J(view);
    }

    public static /* synthetic */ void p(BleServices bleServices, ImageView imageView, ImageView imageView2, View view) {
        bleServices.O(imageView, imageView2, view);
    }

    public static /* synthetic */ void q() {
        q.H();
    }

    public static /* bridge */ /* synthetic */ View r(BleServices bleServices) {
        return bleServices.d;
    }

    public static /* bridge */ /* synthetic */ ExoPlayer s(BleServices bleServices) {
        return bleServices.e;
    }

    public static /* bridge */ /* synthetic */ Handler t(BleServices bleServices) {
        return bleServices.h;
    }

    public static /* bridge */ /* synthetic */ Runnable u(BleServices bleServices) {
        return bleServices.i;
    }

    public static /* bridge */ /* synthetic */ WindowManager v(BleServices bleServices) {
        return bleServices.c;
    }

    public static /* bridge */ /* synthetic */ void w(BleServices bleServices) {
        bleServices.Y();
    }

    public static void x(FaceDialogueModel faceDialogueModel) {
        q.y(faceDialogueModel);
    }

    public final pn0.a A() {
        if (this.g == null) {
            this.g = new File(getCacheDir(), "sleep_voice");
        }
        return new kv.c().d(sv.c(this.g, this)).f(new cl3.b(new OkHttpClient())).e(2);
    }

    public final void B(String str) {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("translated_text", str));
        W();
    }

    public Notification C() {
        ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel("bitdynamic_recording", MyApplication.c.getString(R.string.l), 3));
        return new h53.d(this, "bitdynamic_recording").i(MyApplication.c.getString(R.string.l)).h(MyApplication.c.getString(R.string.e1)).o(R.mipmap.d).b();
    }

    public final void E() {
        try {
            if (this.d != null) {
                new Handler(Looper.getMainLooper()).post(new vr(this));
                this.j = null;
                this.k = null;
                this.l = null;
                this.m = null;
            }
            ValueAnimator valueAnimator = this.f;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void F() {
        try {
            Context applicationContext = getApplicationContext();
            this.c = (WindowManager) applicationContext.getSystemService("window");
            if (this.d != null) {
                Z();
            }
            View viewInflate = LayoutInflater.from(applicationContext).inflate(R.layout.r0, (ViewGroup) null);
            this.d = viewInflate;
            viewInflate.findViewById(R.id.a1).setOnClickListener(new as(this));
            this.d.findViewById(R.id.S0).setOnClickListener(new bs(this));
            G();
            i0();
        } catch (Exception e) {
            Log.e("AABB", "启动对话悬浮窗异常: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public final void G() {
        View view = this.d;
        if (view == null) {
            return;
        }
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.A5);
        this.n = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(this));
        vd1 vd1Var = new vd1(this, this.p);
        this.o = vd1Var;
        this.n.setAdapter(vd1Var);
    }

    public final void H() {
        try {
            Context applicationContext = getApplicationContext();
            this.c = (WindowManager) applicationContext.getSystemService("window");
            if (this.d != null) {
                Z();
            }
            View viewInflate = LayoutInflater.from(applicationContext).inflate(R.layout.r1, (ViewGroup) null);
            this.d = viewInflate;
            viewInflate.findViewById(R.id.a1).setOnClickListener(new pr(this));
            this.d.findViewById(R.id.S0).setOnClickListener(new qr(this));
            ((ImageView) this.d.findViewById(R.id.O1)).setVisibility(8);
            WindowManager.LayoutParams windowManager.LayoutParams = new WindowManager.LayoutParams(getResources().getDisplayMetrics().widthPixels - (((int) (getResources().getDisplayMetrics().density * 10.0f)) * 2), -2, 2038, 8, -3);
            windowManager.LayoutParams.gravity = 49;
            windowManager.LayoutParams.y = 100;
            this.d.setOnTouchListener(new BleServices$d(this, windowManager.LayoutParams));
            this.c.addView(this.d, windowManager.LayoutParams);
        } catch (Exception e) {
            Log.e("AABB", "启动悬浮窗异常: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public final void I(VoicePlayModel voicePlayModel) {
        try {
            Context applicationContext = getApplicationContext();
            this.c = (WindowManager) applicationContext.getSystemService("window");
            if (this.d != null) {
                Z();
            }
            this.d = LayoutInflater.from(applicationContext).inflate(R.layout.t0, (ViewGroup) null);
            WindowManager.LayoutParams windowManager.LayoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 8, -3);
            int i = getResources().getDisplayMetrics().widthPixels;
            windowManager.LayoutParams.gravity = 8388693;
            windowManager.LayoutParams.x = 0;
            windowManager.LayoutParams.y = 500;
            this.d.setBackgroundResource(R.drawable.c);
            this.c.addView(this.d, windowManager.LayoutParams);
            this.d.setOnTouchListener(new BleServices$b(this, windowManager.LayoutParams, i));
            ImageView imageView = (ImageView) this.d.findViewById(R.id.t2);
            imageView.setOnClickListener(new lr(this, voicePlayModel));
            try {
                a.v(this).s(voicePlayModel.getVoiceModel().getVoiceMgrImage()).c().y0(imageView);
                j0(imageView);
            } catch (Exception e) {
                e.printStackTrace();
            }
            ImageView imageView2 = (ImageView) this.d.findViewById(R.id.J1);
            imageView2.setOnClickListener(new tr(this, imageView2, imageView));
            ((ImageView) this.d.findViewById(R.id.a1)).setOnClickListener(new ur(this));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final /* synthetic */ void J(View view) {
        E();
        CallTranslateActivity.f3();
    }

    public final /* synthetic */ void K(View view) {
        E();
        CallTranslateActivity.f3();
        z();
    }

    public final /* synthetic */ void L(View view) {
        E();
        SubtitleTranslationActivity.o2();
    }

    public final /* synthetic */ void M(View view) {
        E();
        SubtitleTranslationActivity.o2();
        z();
    }

    public final /* synthetic */ void N(VoicePlayModel voicePlayModel, View view) {
        if (voicePlayModel.getVoiceModel() != null) {
            Intent intent = new Intent(this, (Class<?>) VoicePlayActivity.class);
            intent.putExtra("voiceModel", voicePlayModel.getVoiceModel());
            intent.putExtra("dominantColor", voicePlayModel.getDominantColor());
            intent.putExtra("vibrantColor", voicePlayModel.getVibrantColor());
            intent.putExtra("FloatingWindow", true);
            intent.addFlags(268435456);
            startActivity(intent);
        }
    }

    public final /* synthetic */ void O(ImageView imageView, ImageView imageView2, View view) {
        Boolean bool = (Boolean) xg4.f().x().e();
        boolean zBooleanValue = bool == null ? false : bool.booleanValue();
        xg4.f().V(Boolean.valueOf(!zBooleanValue));
        ExoPlayer exoPlayer = this.e;
        if (exoPlayer != null) {
            if (zBooleanValue) {
                exoPlayer.pause();
                imageView.setImageResource(R.drawable.q);
                k0();
            } else {
                imageView.setImageResource(R.drawable.p);
                this.e.play();
                j0(imageView2);
            }
        }
    }

    public final /* synthetic */ void P(View view) {
        Y();
    }

    public final /* synthetic */ void Q() {
        this.o.l();
        if (this.p.size() > 1) {
            this.n.x1(this.p.size() - 1);
        }
    }

    public final /* synthetic */ void R() {
        new m42().K(new BleServices$a(this));
    }

    public final /* synthetic */ void S() {
        this.l.V(0, this.j.getHeight());
    }

    public final /* synthetic */ void T() {
        this.m.V(0, this.k.getHeight());
    }

    public final void U() {
        if (this.o == null || this.n == null) {
            return;
        }
        q.b0(new sr(this));
    }

    public final void W() {
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) getSystemService("accessibility");
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                return;
            }
            AccessibilityEvent.obtain().setEventType(8);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void X(VoiceModel voiceModel) {
        if (voiceModel == null) {
            return;
        }
        try {
            String strA = new m42().A(voiceModel.getVoiceMgrId(), voiceModel.getVoiceFileId());
            if (strA == null) {
                return;
            }
            if (this.e == null) {
                this.e = new ExoPlayer.b(this).e();
            }
            this.e.l(new wy3.b(A()).b(eu2.a(Uri.parse(strA))));
            this.e.setRepeatMode(1);
            this.e.prepare();
            this.e.j(true);
            this.e.play();
            xg4.f().V(Boolean.TRUE);
            this.h.removeCallbacks(this.i);
            this.h.post(this.i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void Y() {
        try {
            ExoPlayer exoPlayer = this.e;
            if (exoPlayer != null) {
                exoPlayer.release();
                this.e = null;
            }
            if (this.d == null || this.c == null) {
                return;
            }
            Z();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void Z() {
        try {
            if (this.d.isAttachedToWindow()) {
                this.c.removeViewImmediate(this.d);
            }
        } catch (Exception unused) {
        }
        this.d = null;
    }

    public final void a0() {
        try {
            pw3.A(null);
            new Thread(new wr(this)).start();
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
    }

    public final void b0(Runnable runnable) {
        this.b.post(runnable);
    }

    public final void i0() {
        WindowManager.LayoutParams windowManager.LayoutParams = new WindowManager.LayoutParams(getResources().getDisplayMetrics().widthPixels - (((int) (getResources().getDisplayMetrics().density * 10.0f)) * 2), -2, 2038, 8, -3);
        windowManager.LayoutParams.gravity = 49;
        windowManager.LayoutParams.y = 100;
        this.d.setOnTouchListener(new BleServices$e(this, windowManager.LayoutParams));
        this.c.addView(this.d, windowManager.LayoutParams);
    }

    public final void j0(ImageView imageView) {
        try {
            if (this.f == null) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
                this.f = valueAnimatorOfFloat;
                valueAnimatorOfFloat.setDuration(20000L);
                this.f.setRepeatCount(-1);
                this.f.setInterpolator(new LinearInterpolator());
                this.f.addUpdateListener(new xr(imageView));
            } else {
                float rotation = imageView.getRotation() % 360.0f;
                this.f.setFloatValues(rotation, 360.0f + rotation);
            }
            this.f.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void k0() {
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
    }

    public final void l0(String str) {
        View view = this.d;
        if (view != null) {
            TextView textView = this.j;
            if (textView == null) {
                textView = (TextView) view.findViewById(R.id.k8);
                this.j = textView;
            }
            textView.setText(str);
            NestedScrollView nestedScrollViewFindViewById = this.l;
            if (nestedScrollViewFindViewById == null) {
                nestedScrollViewFindViewById = this.d.findViewById(R.id.S5);
                this.l = nestedScrollViewFindViewById;
            }
            nestedScrollViewFindViewById.post(new rr(this));
        }
    }

    public final void m0(String str, boolean z) {
        View view = this.d;
        if (view != null) {
            TextView textView = this.k;
            if (textView == null) {
                textView = (TextView) view.findViewById(R.id.k9);
                this.k = textView;
            }
            textView.setText(str);
            NestedScrollView nestedScrollViewFindViewById = this.m;
            if (nestedScrollViewFindViewById == null) {
                nestedScrollViewFindViewById = this.d.findViewById(R.id.U5);
                this.m = nestedScrollViewFindViewById;
            }
            nestedScrollViewFindViewById.post(new nr(this));
            if (z) {
                B(str);
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            q = this;
            l91.c().p(this);
            a0();
            PowerManager.WakeLock powerManager.WakeLockNewWakeLock = ((PowerManager) getSystemService("power")).newWakeLock(1, "RecordingService:WakeLock");
            this.a = powerManager.WakeLockNewWakeLock;
            powerManager.WakeLockNewWakeLock.acquire();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        l91.c().r(this);
        PowerManager.WakeLock powerManager.WakeLock = this.a;
        if (powerManager.WakeLock != null && powerManager.WakeLock.isHeld()) {
            this.a.release();
        }
        if (this.d == null || this.c == null) {
            return;
        }
        Z();
    }

    @mp4(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(jx2 jx2Var) {
        if (jx2Var.b() == 9) {
            try {
                VoicePlayModel voicePlayModelC = jx2Var.c();
                if (voicePlayModelC == null || voicePlayModelC.getVoiceModel() == null) {
                    return;
                }
                X(voicePlayModelC.getVoiceModel());
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (jx2Var.b() == 10) {
            try {
                VoicePlayModel voicePlayModelC2 = jx2Var.c();
                if (voicePlayModelC2 != null) {
                    int playState = voicePlayModelC2.getPlayState();
                    ExoPlayer exoPlayer = this.e;
                    if (exoPlayer == null) {
                        X(voicePlayModelC2.getVoiceModel());
                    } else if (playState == 0) {
                        exoPlayer.pause();
                    } else if (playState == 1) {
                        exoPlayer.play();
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        super.onRebind(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        try {
            if ("ACTION_START_RECORD".equals(intent.getAction())) {
                startForeground(1011, C());
            } else if ("ACTION_STOP_RECORD".equals(intent.getAction())) {
                stopForeground(true);
            } else if ("ACTION_SHOW_FLOATING".equals(intent.getAction())) {
                VoicePlayModel voicePlayModel = fy1.t;
                if (voicePlayModel != null) {
                    I(voicePlayModel);
                }
            } else if ("ACTION_HIDE_FLOATING".equals(intent.getAction())) {
                E();
            }
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return super.onStartCommand(intent, i, i2);
        }
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
    }

    public final void y(FaceDialogueModel faceDialogueModel) {
        this.p.add(faceDialogueModel);
    }

    public final void z() {
        for (ActivityManager.AppTask activityManager.AppTask : ((ActivityManager) getSystemService("activity")).getAppTasks()) {
            ComponentName componentName = activityManager.AppTask.getTaskInfo().baseActivity;
            Objects.requireNonNull(componentName);
            if (componentName.getPackageName().equals(getPackageName())) {
                activityManager.AppTask.moveToFront();
                return;
            }
        }
    }
}
