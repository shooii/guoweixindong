package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class x81 extends eg2 {
    public final Set o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.math.BigDecimal] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.math.BigInteger] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Integer] */
    public x81(Object... objArr) {
        super(null, null);
        this.o = new LinkedHashSet(objArr.length);
        for (?? StripTrailingZeros : objArr) {
            if (StripTrailingZeros instanceof BigDecimal) {
                StripTrailingZeros = ((BigDecimal) StripTrailingZeros).stripTrailingZeros();
                if (StripTrailingZeros.scale() == 0) {
                    StripTrailingZeros = StripTrailingZeros.toBigInteger();
                    if (StripTrailingZeros.compareTo(c55.H) >= 0 && StripTrailingZeros.compareTo(c55.I) <= 0) {
                        StripTrailingZeros = Integer.valueOf(StripTrailingZeros.intValue());
                    } else if (StripTrailingZeros.compareTo(c55.J) >= 0 && StripTrailingZeros.compareTo(c55.K) <= 0) {
                        StripTrailingZeros = Long.valueOf(StripTrailingZeros.longValue());
                    }
                }
            }
            this.o.add(StripTrailingZeros);
        }
    }

    @Override // defpackage.eg2
    public eg2$b k() {
        return eg2$b.Enum;
    }

    @Override // defpackage.eg2
    public h85 z(Object obj) {
        if (obj instanceof BigDecimal) {
            BigDecimal bigDecimal = (BigDecimal) obj;
            BigDecimal bigDecimalStripTrailingZeros = bigDecimal.stripTrailingZeros();
            long jLongValue = bigDecimal.longValue();
            if (bigDecimal.compareTo(BigDecimal.valueOf(jLongValue)) == 0) {
                obj = Long.valueOf(jLongValue);
            } else {
                obj = bigDecimal.scale() == 0 ? bigDecimal.unscaledValue() : bigDecimalStripTrailingZeros;
            }
        } else if (obj instanceof BigInteger) {
            BigInteger bigInteger = (BigInteger) obj;
            if (bigInteger.compareTo(c55.J) >= 0 && bigInteger.compareTo(c55.K) <= 0) {
                obj = Long.valueOf(bigInteger.longValue());
            }
        }
        if (obj instanceof Long) {
            long jLongValue2 = ((Long) obj).longValue();
            if (jLongValue2 >= -2147483648L && jLongValue2 <= 2147483647L) {
                obj = Integer.valueOf((int) jLongValue2);
            }
        }
        if (this.o.contains(obj)) {
            return eg2.e;
        }
        return obj == null ? eg2.f : new h85(false, "expect type %s, but %s", eg2$b.Enum, obj.getClass());
    }
}
