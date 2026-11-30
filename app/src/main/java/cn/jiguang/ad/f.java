package cn.jiguang.ad;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f {
    private Context a;
    private cn.jiguang.ah.a b;
    private long c;

    private f() {
        this.b = new f$1(this);
        this.a = cn.jiguang.av.c.a();
    }

    private void c(Context context) {
        cn.jiguang.w.f.c("PeriodWorker", "periodTask...");
        if (cn.jiguang.v.h.b()) {
            cn.jiguang.w.f.d("PeriodWorker", "[key-step]Your sdk is disabled already, no receiver task can be handled.");
            return;
        }
        b(context);
        Bundle bundle = new Bundle();
        bundle.putBoolean("force", false);
        bundle.putLong("delay_time", 0L);
        a(context, false);
        g.a().a(bundle);
        b.a().a(context, 19, 0, "periodTask");
        cn.jiguang.i.a.a(context, "periodtask", null);
    }

    public void a(Context context, boolean z) {
        cn.jiguang.w.f.f("PeriodWorker", "PeriodWorker resume");
        if (this.c > 0 && SystemClock.elapsedRealtime() > this.c + ((long) ((g.a().f() + 5) * 1000))) {
            cn.jiguang.w.f.f("PeriodWorker", "schedule time is expired, execute now");
            a(context);
            c(context);
        } else if (!z) {
            cn.jiguang.w.f.c("PeriodWorker", "need not change period task");
        } else {
            a(context);
            b(context);
        }
    }

    public void b() {
        this.c = SystemClock.elapsedRealtime();
        a.a(this.a);
        cn.jiguang.ah.b.a().a(8000, g.a().f() * 1000, this.b);
    }

    public /* synthetic */ f(f$1 f_1) {
        this();
    }

    private void b(Context context) {
        this.c = SystemClock.elapsedRealtime();
        if (((Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aq())).booleanValue()) {
            a.a(context);
        } else {
            a.b(context);
        }
    }

    public static f a() {
        return f$a.a();
    }

    public void a(Context context) {
        this.a = cn.jiguang.av.c.a(context);
        cn.jiguang.ah.b.a().a(8000, g.a().f() * 1000, this.b);
    }

    public static /* synthetic */ Context a(f fVar) {
        return fVar.a;
    }

    public static /* synthetic */ void a(f fVar, Context context) {
        fVar.c(context);
    }
}
