package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l00$h$a {
    public final ScheduledFuture a;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final /* synthetic */ l00$h c;

    public l00$h$a(l00$h l00_h) {
        this.c = l00_h;
        this.a = l00.L(l00_h.b).schedule(new n00(this), 2000L, TimeUnit.MILLISECONDS);
    }

    public static /* synthetic */ void a(l00$h$a l00_h_a) {
        l00_h_a.e();
    }

    public static /* synthetic */ void b(l00$h$a l00_h_a) {
        l00_h_a.d();
    }

    public void c() {
        this.b.set(true);
        this.a.cancel(true);
    }

    public final void d() {
        if (this.b.getAndSet(true)) {
            return;
        }
        l00.M(this.c.b).execute(new o00(this));
    }

    public final void e() {
        l00$i l00_i = this.c.b.e;
        l00$i l00_i2 = l00$i.OPENING;
        l00$h l00_h = this.c;
        if (l00_i == l00_i2) {
            l00_h.b.Z("Camera onError timeout, reopen it.");
            this.c.b.C0(l00$i.REOPENING);
            l00.N(this.c.b).e();
        } else {
            l00_h.b.Z("Camera skip reopen at state: " + this.c.b.e);
        }
    }

    public boolean f() {
        return this.b.get();
    }
}
