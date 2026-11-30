package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class re2$j extends re2$g {
    public final re2$s g;
    public final long h;

    public re2$j(String str, long j, String[] strArr, long[] jArr, Function function, re2$s re2_s, long j2) {
        super(str, j, strArr, jArr, function);
        this.g = re2_s;
        this.h = j2;
    }

    @Override // defpackage.if2
    public void e(oe2$a oe2_a, Object obj) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj2 = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        if (!(obj2 instanceof List)) {
            he2.a("UnsupportedOperation ");
            return;
        }
        List list = (List) obj2;
        for (int i = 0; i < list.size(); i++) {
            if (f(oe2_a, list.get(i))) {
                list.set(i, obj);
            }
        }
    }

    @Override // defpackage.re2$g
    public boolean i(Object obj) {
        long jLongValue;
        int iCompareTo;
        boolean z = obj instanceof Boolean;
        if (z || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
            if (z) {
                jLongValue = ((Boolean) obj).booleanValue() ? 1L : 0L;
            } else {
                jLongValue = ((Number) obj).longValue();
            }
            switch (re2$a.a[this.g.ordinal()]) {
                case 1:
                    return jLongValue == this.h;
                case 2:
                    return jLongValue != this.h;
                case 3:
                    return jLongValue > this.h;
                case 4:
                    return jLongValue >= this.h;
                case 5:
                    return jLongValue < this.h;
                case 6:
                    return jLongValue <= this.h;
                default:
                    p71.a();
                    return false;
            }
        }
        if (obj instanceof BigDecimal) {
            iCompareTo = ((BigDecimal) obj).compareTo(BigDecimal.valueOf(this.h));
        } else if (obj instanceof BigInteger) {
            iCompareTo = ((BigInteger) obj).compareTo(BigInteger.valueOf(this.h));
        } else if (obj instanceof Float) {
            iCompareTo = ((Float) obj).compareTo(Float.valueOf(this.h));
        } else if (obj instanceof Double) {
            iCompareTo = ((Double) obj).compareTo(Double.valueOf(this.h));
        } else {
            if (!(obj instanceof String)) {
                p71.a();
                return false;
            }
            String str = (String) obj;
            if (h52.i(str)) {
                try {
                    iCompareTo = Long.compare(Long.parseLong(str), this.h);
                } catch (Exception unused) {
                    iCompareTo = str.compareTo(Long.toString(this.h));
                }
            } else {
                iCompareTo = str.compareTo(Long.toString(this.h));
            }
        }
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

    public String toString() {
        StringBuilder sb = new StringBuilder("[?(");
        Object obj = this.d;
        if (obj == null) {
            obj = "@";
        }
        sb.append(obj);
        sb.append('.');
        sb.append(this.b);
        sb.append(' ');
        sb.append(this.g);
        sb.append(' ');
        sb.append(this.h);
        sb.append(")]");
        return sb.toString();
    }
}
