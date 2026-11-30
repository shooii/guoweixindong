package defpackage;

import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class co3$a extends co3 {
    public final AtomicInteger a = new AtomicInteger(0);
    public final ConcurrentMap b = rt3.g(new cr2()).i();

    public final Integer a(Object obj) {
        Integer numValueOf = (Integer) this.b.get(obj);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(this.a.getAndIncrement());
            Integer num = (Integer) this.b.putIfAbsent(obj, numValueOf);
            if (num != null) {
                return num;
            }
        }
        return numValueOf;
    }

    public int b(Object obj) {
        return System.identityHashCode(obj);
    }

    @Override // defpackage.co3, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        if (obj == obj2) {
            return 0;
        }
        if (obj == null) {
            return -1;
        }
        if (obj2 == null) {
            return 1;
        }
        int iB = b(obj);
        int iB2 = b(obj2);
        if (iB != iB2) {
            return iB < iB2 ? -1 : 1;
        }
        int iCompareTo = a(obj).compareTo(a(obj2));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        mj5.a();
        return 0;
    }

    public String toString() {
        return "Ordering.arbitrary()";
    }
}
