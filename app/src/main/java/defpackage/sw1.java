package defpackage;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class sw1 implements iy$c {
    public final /* synthetic */ yl2 a;
    public final /* synthetic */ ScheduledExecutorService b;
    public final /* synthetic */ long c;

    public /* synthetic */ sw1(yl2 yl2Var, ScheduledExecutorService scheduledExecutorService, long j) {
        this.a = yl2Var;
        this.b = scheduledExecutorService;
        this.c = j;
    }

    @Override // defpackage.iy$c
    public final Object a(iy$a iy_a) {
        return vw1.d(this.a, this.b, this.c, iy_a);
    }
}
