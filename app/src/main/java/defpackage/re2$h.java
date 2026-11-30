package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class re2$h extends re2$g {
    public final long g;
    public final long h;
    public final boolean i;

    public re2$h(String str, long j, long j2, long j3, boolean z) {
        super(str, j);
        this.g = j2;
        this.h = j3;
        this.i = z;
    }

    @Override // defpackage.re2$g
    public boolean i(Object obj) {
        boolean z;
        if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
            long jLongValue = ((Number) obj).longValue();
            if (jLongValue < this.g || jLongValue > this.h) {
                return this.i;
            }
            z = this.i;
        } else if ((obj instanceof Float) || (obj instanceof Double)) {
            double dDoubleValue = ((Number) obj).doubleValue();
            if (dDoubleValue < this.g || dDoubleValue > this.h) {
                return this.i;
            }
            z = this.i;
        } else if (obj instanceof BigDecimal) {
            BigDecimal bigDecimal = (BigDecimal) obj;
            int iCompareTo = bigDecimal.compareTo(BigDecimal.valueOf(this.g));
            int iCompareTo2 = bigDecimal.compareTo(BigDecimal.valueOf(this.h));
            if (iCompareTo < 0 || iCompareTo2 > 0) {
                return this.i;
            }
            z = this.i;
        } else {
            if (!(obj instanceof BigInteger)) {
                return this.i;
            }
            BigInteger bigInteger = (BigInteger) obj;
            int iCompareTo3 = bigInteger.compareTo(BigInteger.valueOf(this.g));
            int iCompareTo4 = bigInteger.compareTo(BigInteger.valueOf(this.h));
            if (iCompareTo3 < 0 || iCompareTo4 > 0) {
                return this.i;
            }
            z = this.i;
        }
        return !z;
    }

    @Override // defpackage.re2$g
    public boolean j() {
        return this.i;
    }
}
