package defpackage;

import java.math.BigDecimal;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ef2$b extends ef2$a {
    public final BigDecimal a;

    public ef2$b(BigDecimal bigDecimal) {
        this.a = bigDecimal;
    }

    @Override // defpackage.ef2$a
    public boolean a(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof BigDecimal) {
            return this.a.equals(((BigDecimal) obj).stripTrailingZeros());
        }
        if ((obj instanceof Float) || (obj instanceof Double)) {
            return this.a.equals(new BigDecimal(((Number) obj).doubleValue()).stripTrailingZeros());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (c55.v(str)) {
                return this.a.equals(new BigDecimal(str).stripTrailingZeros());
            }
        }
        return false;
    }
}
