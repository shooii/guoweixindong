package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class re2$l extends re2$g {
    public final long[] g;
    public final boolean h;

    public re2$l(String str, long j, String[] strArr, long[] jArr, long[] jArr2, boolean z) {
        super(str, j, strArr, jArr, null);
        this.g = jArr2;
        this.h = z;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:55:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0012 A[SYNTHETIC] */
    @Override // defpackage.re2$g
    public boolean i(Object obj) {
        BigInteger bigInteger;
        if (obj instanceof Collection) {
            Collection collection = (Collection) obj;
            for (long j : this.g) {
                Iterator it = collection.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if ((((next instanceof Byte) || (next instanceof Short) || (next instanceof Integer) || (next instanceof Long)) && ((Number) next).longValue() == j) || (((next instanceof Float) && j == ((Float) next).floatValue()) || ((next instanceof Double) && j == ((Double) next).doubleValue()))) {
                            break;
                        }
                        if (next instanceof BigDecimal) {
                            BigDecimal bigDecimal = (BigDecimal) next;
                            if (j == bigDecimal.longValue() && bigDecimal.compareTo(BigDecimal.valueOf(j)) == 0) {
                                break;
                            }
                            if (next instanceof BigInteger) {
                                bigInteger = (BigInteger) next;
                                if (j == bigInteger.longValue() && bigInteger.equals(BigInteger.valueOf(j))) {
                                    break;
                                }
                            }
                        } else if (next instanceof BigInteger) {
                            bigInteger = (BigInteger) next;
                            if (j == bigInteger.longValue()) {
                                continue;
                            }
                        }
                    }
                }
            }
            return !this.h;
        }
        return this.h;
    }
}
