package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class re2$i extends re2$g {
    public final long[] g;
    public final boolean h;

    public re2$i(String str, long j, String[] strArr, long[] jArr, Function function, long[] jArr2, boolean z) {
        super(str, j, strArr, jArr, function);
        this.g = jArr2;
        this.h = z;
    }

    @Override // defpackage.re2$g
    public boolean i(Object obj) {
        boolean z;
        int i = 0;
        if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
            long jLongValue = ((Number) obj).longValue();
            long[] jArr = this.g;
            int length = jArr.length;
            while (i < length) {
                if (jArr[i] == jLongValue) {
                    z = this.h;
                } else {
                    i++;
                }
            }
            return this.h;
        }
        if ((obj instanceof Float) || (obj instanceof Double)) {
            double dDoubleValue = ((Number) obj).doubleValue();
            long[] jArr2 = this.g;
            int length2 = jArr2.length;
            while (i < length2) {
                if (jArr2[i] == dDoubleValue) {
                    z = this.h;
                } else {
                    i++;
                }
            }
            return this.h;
        }
        if (obj instanceof BigDecimal) {
            BigDecimal bigDecimal = (BigDecimal) obj;
            long jLongValue2 = bigDecimal.longValue();
            long[] jArr3 = this.g;
            int length3 = jArr3.length;
            while (i < length3) {
                long j = jArr3[i];
                if (j == jLongValue2 && bigDecimal.compareTo(BigDecimal.valueOf(j)) == 0) {
                    z = this.h;
                } else {
                    i++;
                }
            }
            return this.h;
        }
        if (!(obj instanceof BigInteger)) {
            return this.h;
        }
        BigInteger bigInteger = (BigInteger) obj;
        long jLongValue3 = bigInteger.longValue();
        long[] jArr4 = this.g;
        int length4 = jArr4.length;
        while (i < length4) {
            long j2 = jArr4[i];
            if (j2 == jLongValue3 && bigInteger.equals(BigInteger.valueOf(j2))) {
                z = this.h;
            } else {
                i++;
            }
        }
        return this.h;
        return !z;
    }

    @Override // defpackage.re2$g
    public boolean j() {
        return this.h;
    }
}
