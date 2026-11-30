package com.umeng.commonsdk.utils;

import android.os.Handler;
import android.os.Handler$Callback;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class a {
    private static final int e = 1;
    private final long a;
    private final long b;
    private long c;
    private HandlerThread f;
    private Handler g;
    private boolean d = false;
    private Handler$Callback h = new a$1(this);

    public a(long j, long j2) {
        this.a = j;
        this.b = j2;
        if (d()) {
            this.g = new Handler(this.h);
            return;
        }
        HandlerThread handlerThread = new HandlerThread("CountDownTimerThread");
        this.f = handlerThread;
        handlerThread.start();
        this.g = new Handler(this.f.getLooper(), this.h);
    }

    public static /* synthetic */ HandlerThread c(a aVar) {
        return aVar.f;
    }

    private boolean d() {
        return Looper.getMainLooper().getThread().equals(Thread.currentThread());
    }

    public static /* synthetic */ Handler e(a aVar) {
        return aVar.g;
    }

    public final synchronized void a() {
        this.d = true;
        this.g.removeMessages(1);
    }

    public abstract void a(long j);

    public final synchronized a b() {
        this.d = false;
        if (this.a <= 0) {
            c();
            return this;
        }
        this.c = SystemClock.elapsedRealtime() + this.a;
        Handler handler = this.g;
        handler.sendMessage(handler.obtainMessage(1));
        return this;
    }

    public abstract void c();

    public static /* synthetic */ boolean a(a aVar) {
        return aVar.d;
    }

    public static /* synthetic */ long d(a aVar) {
        return aVar.b;
    }

    public static /* synthetic */ long b(a aVar) {
        return aVar.c;
    }
}
