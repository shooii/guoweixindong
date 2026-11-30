package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class da2 extends eg2 {
    public final boolean o;
    public final long p;
    public final boolean q;
    public final long r;
    public final boolean s;
    public final long t;
    public final Long u;

    public da2(ie2 ie2Var) {
        super(ie2Var);
        this.o = "integer".equalsIgnoreCase(ie2Var.getString("type")) || ie2Var.getBooleanValue("required");
        Object obj = ie2Var.get("exclusiveMinimum");
        long longValue = ie2Var.getLongValue("minimum", Long.MIN_VALUE);
        Boolean bool = Boolean.TRUE;
        if (obj == bool) {
            this.q = true;
            this.p = longValue;
        } else if (obj instanceof Number) {
            this.q = true;
            this.p = ie2Var.getLongValue("exclusiveMinimum");
        } else {
            this.p = longValue;
            this.q = false;
        }
        long longValue2 = ie2Var.getLongValue("maximum", Long.MIN_VALUE);
        Object obj2 = ie2Var.get("exclusiveMaximum");
        if (obj2 == bool) {
            this.s = true;
            this.r = longValue2;
        } else if (obj2 instanceof Number) {
            this.s = true;
            this.r = ie2Var.getLongValue("exclusiveMaximum");
        } else {
            this.s = false;
            this.r = longValue2;
        }
        this.t = ie2Var.getLongValue("multipleOf", 0L);
        this.u = ie2Var.getLong("const");
    }

    @Override // defpackage.eg2
    public eg2$b k() {
        return eg2$b.Integer;
    }

    @Override // defpackage.eg2
    public ie2 s() {
        ie2 ie2Var = new ie2();
        ie2Var.put("type", "integer");
        long j = this.p;
        if (j != Long.MIN_VALUE) {
            ie2Var.put(this.q ? "exclusiveMinimum" : "minimum", Long.valueOf(j));
        }
        long j2 = this.r;
        if (j2 != Long.MIN_VALUE) {
            ie2Var.put(this.s ? "exclusiveMaximum" : "maximum", Long.valueOf(j2));
        }
        long j3 = this.t;
        if (j3 != 0) {
            ie2Var.put("multipleOf", Long.valueOf(j3));
        }
        Long l = this.u;
        if (l != null) {
            ie2Var.put("const", l);
        }
        return ie2Var;
    }

    @Override // defpackage.eg2
    public h85 u(long j) {
        boolean z;
        boolean z2;
        long j2 = this.p;
        if (j2 != Long.MIN_VALUE && (!(z2 = this.q) ? j >= j2 : j > j2)) {
            return new h85(false, z2 ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", Long.valueOf(j2), Long.valueOf(j));
        }
        long j3 = this.r;
        if (j3 != Long.MIN_VALUE && (!(z = this.s) ? j <= j3 : j < j3)) {
            return new h85(false, z ? "exclusiveMaximum not match, expect >= %s, but %s" : "maximum not match, expect >= %s, but %s", Long.valueOf(j3), Long.valueOf(j));
        }
        long j4 = this.t;
        if (j4 != 0 && j % j4 != 0) {
            return new h85(false, "multipleOf not match, expect multipleOf %s, but %s", Long.valueOf(j4), Long.valueOf(j));
        }
        Long l = this.u;
        return (l == null || l.longValue() == j) ? eg2.e : new h85(false, "const not match, expect %s, but %s", this.u, Long.valueOf(j));
    }

    @Override // defpackage.eg2
    public h85 x(Integer num) {
        boolean z;
        boolean z2;
        if (num == null) {
            return this.o ? eg2.f : eg2.e;
        }
        long jLongValue = num.longValue();
        long j = this.p;
        if (j != Long.MIN_VALUE && (!(z2 = this.q) ? jLongValue >= j : jLongValue > j)) {
            return new h85(false, z2 ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", Long.valueOf(j), num);
        }
        long j2 = this.r;
        if (j2 != Long.MIN_VALUE && (!(z = this.s) ? jLongValue <= j2 : jLongValue < j2)) {
            return new h85(false, z ? "exclusiveMaximum not match, expect >= %s, but %s" : "maximum not match, expect >= %s, but %s", Long.valueOf(j2), num);
        }
        long j3 = this.t;
        if (j3 != 0 && jLongValue % j3 != 0) {
            return new h85(false, "multipleOf not match, expect multipleOf %s, but %s", Long.valueOf(j3), Long.valueOf(jLongValue));
        }
        Long l = this.u;
        return (l == null || l.longValue() == jLongValue) ? eg2.e : new h85(false, "const not match, expect %s, but %s", this.u, num);
    }

    @Override // defpackage.eg2
    public h85 y(Long l) {
        boolean z;
        boolean z2;
        if (l == null) {
            return this.o ? eg2.f : eg2.e;
        }
        long jLongValue = l.longValue();
        long j = this.p;
        if (j != Long.MIN_VALUE && (!(z2 = this.q) ? jLongValue >= j : jLongValue > j)) {
            return new h85(false, z2 ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", Long.valueOf(j), l);
        }
        long j2 = this.r;
        if (j2 != Long.MIN_VALUE && (!(z = this.s) ? jLongValue <= j2 : jLongValue < j2)) {
            return new h85(false, z ? "exclusiveMaximum not match, expect >= %s, but %s" : "maximum not match, expect >= %s, but %s", Long.valueOf(j2), l);
        }
        long j3 = this.t;
        if (j3 != 0 && jLongValue % j3 != 0) {
            return new h85(false, "multipleOf not match, expect multipleOf %s, but %s", Long.valueOf(j3), l);
        }
        Long l2 = this.u;
        return (l2 == null || l2.longValue() == jLongValue) ? eg2.e : new h85(false, "const not match, expect %s, but %s", this.u, l);
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00e1, code lost:
    
        if (r11.u.longValue() == java.lang.Long.parseLong(r1)) goto L68;
     */
    @Override // defpackage.eg2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h85 z(Object obj) {
        boolean z;
        boolean z2;
        if (obj == null) {
            return this.o ? eg2.f : eg2.e;
        }
        Class<?> cls = obj.getClass();
        if (cls == Byte.class || cls == Short.class || cls == Integer.class || cls == Long.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class) {
            boolean zS = cls == BigInteger.class ? c55.s((BigInteger) obj) : true;
            long jLongValue = ((Number) obj).longValue();
            long j = this.p;
            if (j != Long.MIN_VALUE && (!(z2 = this.q) ? jLongValue >= j : jLongValue > j)) {
                return new h85(false, z2 ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", Long.valueOf(j), obj);
            }
            long j2 = this.r;
            if (j2 != Long.MIN_VALUE && (!(z = this.s) ? jLongValue <= j2 : jLongValue < j2)) {
                return new h85(false, z ? "exclusiveMaximum not match, expect >= %s, but %s" : "maximum not match, expect >= %s, but %s", Long.valueOf(j2), obj);
            }
            long j3 = this.t;
            if (j3 != 0 && jLongValue % j3 != 0) {
                return new h85(false, "multipleOf not match, expect multipleOf %s, but %s", Long.valueOf(j3), obj);
            }
            Long l = this.u;
            return (l == null || (l.longValue() == jLongValue && zS)) ? eg2.e : new h85(false, "const not match, expect %s, but %s", this.u, obj);
        }
        if (obj instanceof BigDecimal) {
            BigDecimal bigDecimal = (BigDecimal) obj;
            if (c55.u(bigDecimal)) {
                BigInteger bigInteger = bigDecimal.toBigInteger();
                return (this.u == null || (c55.s(bigInteger) && this.u.longValue() == bigInteger.longValue())) ? eg2.e : new h85(false, "const not match, expect %s, but %s", this.u, obj);
            }
            Long l2 = this.u;
            if (l2 != null) {
                return new h85(false, "const not match, expect %s, but %s", l2, obj);
            }
        }
        if (this.u != null) {
            if (obj instanceof Float) {
                if (this.u.longValue() != ((Float) obj).floatValue()) {
                    return new h85(false, "const not match, expect %s, but %s", this.u, obj);
                }
            } else if (obj instanceof Double) {
                if (this.u.longValue() != ((Double) obj).doubleValue()) {
                    return new h85(false, "const not match, expect %s, but %s", this.u, obj);
                }
            } else if (obj instanceof String) {
                String str = (String) obj;
                if (c55.t(str) && str.length() < 21) {
                }
                return new h85(false, "const not match, expect %s, but %s", this.u, obj);
            }
        }
        return this.o ? new h85(false, "expect type %s, but %s", eg2$b.Integer, cls) : eg2.e;
    }
}
