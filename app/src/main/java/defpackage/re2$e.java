package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class re2$e extends re2$g {
    public final re2$s g;
    public final BigDecimal h;

    public re2$e(String str, long j, re2$s re2_s, BigDecimal bigDecimal) {
        super(str, j);
        this.g = re2_s;
        this.h = bigDecimal;
    }

    @Override // defpackage.re2$g
    public boolean i(Object obj) {
        BigDecimal bigDecimalValueOf;
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            bigDecimalValueOf = ((Boolean) obj).booleanValue() ? BigDecimal.ONE : BigDecimal.ZERO;
        } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
            bigDecimalValueOf = BigDecimal.valueOf(((Number) obj).longValue());
        } else if (obj instanceof BigDecimal) {
            bigDecimalValueOf = (BigDecimal) obj;
        } else {
            if (!(obj instanceof BigInteger)) {
                p71.a();
                return false;
            }
            bigDecimalValueOf = new BigDecimal((BigInteger) obj);
        }
        int iCompareTo = bigDecimalValueOf.compareTo(this.h);
        switch (re2$a.a[this.g.ordinal()]) {
            case 1:
                return iCompareTo == 0;
            case 2:
                return iCompareTo != 0;
            case 3:
                return iCompareTo > 0;
            case 4:
                return iCompareTo >= 0;
            case 5:
                return iCompareTo < 0;
            case 6:
                return iCompareTo <= 0;
            default:
                p71.a();
                return false;
        }
    }

    @Override // defpackage.re2$g
    public boolean j() {
        return this.g == re2$s.NE;
    }
}
