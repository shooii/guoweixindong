package defpackage;

import android.app.job.JobInfo$Builder;
import cn.jiguang.internal.JConstants;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class bd4 {
    public static bd4$a b() {
        return new bd4$a();
    }

    public static bd4 d(hc0 hc0Var, Map map) {
        return new dk(hc0Var, map);
    }

    public static bd4 f(hc0 hc0Var) {
        return b().a(lx3.DEFAULT, bd4$b.a().b(30000L).d(JConstants.DAY).a()).a(lx3.HIGHEST, bd4$b.a().b(1000L).d(JConstants.DAY).a()).a(lx3.VERY_LOW, bd4$b.a().b(JConstants.DAY).d(JConstants.DAY).c(i(bd4$c.NETWORK_UNMETERED, bd4$c.DEVICE_IDLE)).a()).c(hc0Var).b();
    }

    public static Set i(Object... objArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(objArr)));
    }

    public final long a(int i, long j) {
        int i2 = i - 1;
        return (long) (Math.pow(3.0d, i2) * j * Math.max(1.0d, Math.log(10000.0d) / Math.log((j > 1 ? j : 2L) * ((long) i2))));
    }

    public JobInfo$Builder c(JobInfo$Builder jobInfo$Builder, lx3 lx3Var, long j, int i) {
        jobInfo$Builder.setMinimumLatency(g(lx3Var, j, i));
        j(jobInfo$Builder, ((bd4$b) h().get(lx3Var)).c());
        return jobInfo$Builder;
    }

    public abstract hc0 e();

    public long g(lx3 lx3Var, long j, int i) {
        long jA = j - e().a();
        bd4$b bd4_b = (bd4$b) h().get(lx3Var);
        return Math.min(Math.max(a(i, bd4_b.b()), jA), bd4_b.d());
    }

    public abstract Map h();

    public final void j(JobInfo$Builder jobInfo$Builder, Set set) {
        if (set.contains(bd4$c.NETWORK_UNMETERED)) {
            jobInfo$Builder.setRequiredNetworkType(2);
        } else {
            jobInfo$Builder.setRequiredNetworkType(1);
        }
        if (set.contains(bd4$c.DEVICE_CHARGING)) {
            jobInfo$Builder.setRequiresCharging(true);
        }
        if (set.contains(bd4$c.DEVICE_IDLE)) {
            jobInfo$Builder.setRequiresDeviceIdle(true);
        }
    }
}
