package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class h82$c {
    public int[] a;
    public int b = 0;

    public h82$c(int i) {
        this.a = new int[i];
    }

    public static int f(int i, int i2) {
        if (i2 < 0) {
            nj5.a("cannot store more than MAX_VALUE elements");
            return 0;
        }
        int iHighestOneBit = i + (i >> 1) + 1;
        if (iHighestOneBit < i2) {
            iHighestOneBit = Integer.highestOneBit(i2 - 1) << 1;
        }
        if (iHighestOneBit < 0) {
            return Integer.MAX_VALUE;
        }
        return iHighestOneBit;
    }

    public h82$c a(int i) {
        e(1);
        int[] iArr = this.a;
        int i2 = this.b;
        iArr[i2] = i;
        this.b = i2 + 1;
        return this;
    }

    public h82$c b(Iterable iterable) {
        if (iterable instanceof Collection) {
            return c((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            a(((Integer) it.next()).intValue());
        }
        return this;
    }

    public h82$c c(Collection collection) {
        e(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int[] iArr = this.a;
            int i = this.b;
            this.b = i + 1;
            iArr[i] = num.intValue();
        }
        return this;
    }

    public h82 d() {
        return this.b == 0 ? h82.access$200() : new h82(this.a, 0, this.b, null);
    }

    public final void e(int i) {
        int i2 = this.b + i;
        int[] iArr = this.a;
        if (i2 > iArr.length) {
            this.a = Arrays.copyOf(iArr, f(iArr.length, i2));
        }
    }
}
