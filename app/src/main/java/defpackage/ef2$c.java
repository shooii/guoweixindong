package defpackage;

import java.math.BigDecimal;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ef2$c extends ef2$a {
    public final long a;
    public transient BigDecimal b;

    public ef2$c(long j) {
        this.a = j;
    }

    @Override // defpackage.ef2$a
    public boolean a(Object obj) {
        if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Byte) || (obj instanceof Short)) {
            return ((Number) obj).longValue() == this.a;
        }
        if ((obj instanceof Float) || (obj instanceof Double)) {
            return ((Number) obj).doubleValue() == ((double) this.a);
        }
        if (!(obj instanceof BigDecimal)) {
            return false;
        }
        BigDecimal bigDecimalStripTrailingZeros = ((BigDecimal) obj).stripTrailingZeros();
        BigDecimal bigDecimalValueOf = this.b;
        if (bigDecimalValueOf == null) {
            bigDecimalValueOf = BigDecimal.valueOf(this.a);
            this.b = bigDecimalValueOf;
        }
        return bigDecimalValueOf.equals(bigDecimalStripTrailingZeros);
    }
}
