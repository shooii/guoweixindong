package cn.jiguang.aj;

import android.content.Context;
import android.os.Debug;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
final class a extends Thread {
    private final boolean a;
    private final a$a b;
    private final e c;
    private final long d;
    private final AtomicLong e;
    private final AtomicBoolean f;
    private final Context g;
    private final cn.jiguang.au.b h;

    public a(long j, boolean z, a$a a_a, e eVar, Context context) {
        this.e = new AtomicLong(0L);
        this.f = new AtomicBoolean(false);
        this.h = new a$1(this);
        this.a = z;
        this.b = a_a;
        this.d = j;
        this.c = eVar;
        this.g = context;
    }

    public static /* synthetic */ AtomicLong a(a aVar) {
        return aVar.e;
    }

    public static /* synthetic */ AtomicBoolean b(a aVar) {
        return aVar.f;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        setName("jg_anr_watchdog");
        long j = this.d;
        while (!isInterrupted()) {
            if (!i.a()) {
                cn.jiguang.w.f.c("ANRWatchDog", "isSentrySample1 false");
                return;
            }
            boolean z = this.e.get() == 0;
            this.e.addAndGet(j);
            if (z) {
                this.c.a(this.h);
            }
            try {
                Thread.sleep(j);
                if (this.e.get() != 0 && !this.f.get()) {
                    if (!this.a && (Debug.isDebuggerConnected() || Debug.waitingForDebugger())) {
                        cn.jiguang.w.f.i("ANRWatchDog", "An ANR was detected but ignored because the debugger is connected.");
                    } else {
                        if (!i.a()) {
                            cn.jiguang.w.f.c("ANRWatchDog", "isSentrySample2 false");
                            return;
                        }
                        cn.jiguang.w.f.i("ANRWatchDog", "Raising ANR");
                        this.b.a(new cn.jiguang.ak.a("Application Not Responding for at least " + this.d + " ms.", this.c.a()));
                        j = this.d;
                    }
                    this.f.set(true);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                cn.jiguang.w.f.i("ANRWatchDog", String.format("Interrupted: %s", e.getMessage()));
                return;
            }
        }
    }

    public a(long j, boolean z, a$a a_a, Context context) {
        this(j, z, a_a, new f(), context);
    }
}
