package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class cx0 {
    public static /* synthetic */ Object a(yl2 yl2Var, Executor executor, boolean z, Collection collection, iy$a iy_a) {
        iy_a.a(new bx0(yl2Var), executor);
        vw1.j(yl2Var, new cx0$a(z, iy_a), executor);
        return "surfaceList[" + collection + "]";
    }

    public static /* synthetic */ void b(yl2 yl2Var) {
        yl2Var.cancel(true);
    }

    public static void c(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((zw0) it.next()).e();
        }
    }

    public static void d(List list) throws zw0$a {
        if (list.isEmpty()) {
            return;
        }
        int i = 0;
        do {
            try {
                ((zw0) list.get(i)).l();
                i++;
            } catch (zw0$a e) {
                for (int i2 = i - 1; i2 >= 0; i2--) {
                    ((zw0) list.get(i2)).e();
                }
                throw e;
            }
        } while (i < list.size());
    }

    public static yl2 e(Collection collection, boolean z, long j, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(vw1.s(((zw0) it.next()).j()));
        }
        return iy.a(new ax0(vw1.q(j, scheduledExecutorService, vw1.w(arrayList)), executor, z, collection));
    }
}
