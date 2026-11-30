package cn.jiguang.commons.p006h;

import cn.jiguang.commons.p004f.j;
import cn.jiguang.commons.w.a;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i {
    private final AtomicReference a;
    private final j c;

    private i() {
        this.a = new AtomicReference(i$e.STOPPED);
        this.c = a();
        h();
        a.a("DataCollectionScheduler", "datacollectionscheduler initialized:285000ms");
    }

    private void a(i$e i_e) {
        i$e i_e2 = (i$e) this.a.getAndSet(i_e);
        if (i_e2 != i_e) {
            a.a("DataCollectionScheduler", "scheduler state changed:" + i_e2 + " to " + i_e);
        }
    }

    public static i c() {
        return i$c.a();
    }

    private void d() {
        a.a("DataCollectionScheduler", "data collection scheduler started");
        a(i$e.RUNNING);
    }

    private void e() {
        a.a("DataCollectionScheduler", "data collection scheduler stopped");
        a(i$e.STOPPED);
    }

    private void g() {
        a.a("DataCollectionScheduler", "performing scheduled task");
        try {
            j.j().c(new i$b(this));
        } catch (Exception e) {
            a.a("DataCollectionScheduler", "error in scheduled task:" + e.getMessage(), e);
        }
    }

    private void h() {
        this.c.a(new i$a(this));
    }

    public boolean f() {
        return this.a.get() == i$e.RUNNING;
    }

    public void i() {
        i$e i_e = (i$e) this.a.get();
        i$e i_e2 = i$e.RUNNING;
        if (i_e == i_e2) {
            a.a("DataCollectionScheduler", "data collection scheduler already running");
        } else if (!gx3.a(this.a, i_e, i_e2)) {
            a.a("DataCollectionScheduler", "failed to start scheduler, state changed");
        } else {
            a.a("DataCollectionScheduler", "starting data collection scheduler");
            this.c.f();
        }
    }

    public void j() {
        i$e i_e = (i$e) this.a.get();
        i$e i_e2 = i$e.STOPPED;
        if (i_e == i_e2) {
            a.a("DataCollectionScheduler", "data collection scheduler already stopped");
        } else if (!gx3.a(this.a, i_e, i_e2)) {
            a.a("DataCollectionScheduler", "failed to stop scheduler, state changed");
        } else {
            a.a("DataCollectionScheduler", "stopping data collection scheduler");
            this.c.h();
        }
    }

    public static /* synthetic */ void c(i iVar) {
        iVar.d();
    }

    public static /* synthetic */ void d(i iVar) {
        iVar.e();
    }

    public /* synthetic */ i(i$a i_a) {
        this();
    }

    private j a() {
        return new j(285000L, false);
    }

    public static /* synthetic */ void a(i iVar) {
        iVar.g();
    }
}
