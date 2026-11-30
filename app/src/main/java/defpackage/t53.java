package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class t53 extends eg2 {
    public final BigDecimal o;
    public final long p;
    public final boolean q;
    public final BigDecimal r;
    public final long s;
    public final boolean t;
    public final BigDecimal u;
    public final long v;
    public final boolean w;

    public t53(ie2 ie2Var) {
        super(ie2Var);
        this.w = "number".equals(ie2Var.get("type"));
        Object obj = ie2Var.get("exclusiveMinimum");
        BigDecimal bigDecimal = ie2Var.getBigDecimal("minimum");
        Boolean bool = Boolean.TRUE;
        if (obj == bool) {
            this.o = bigDecimal;
            this.q = true;
        } else if (obj instanceof Number) {
            bigDecimal = ie2Var.getBigDecimal("exclusiveMinimum");
            this.o = bigDecimal;
            this.q = true;
        } else {
            this.o = bigDecimal;
            this.q = false;
        }
        if (bigDecimal == null || bigDecimal.compareTo(BigDecimal.valueOf(bigDecimal.longValue())) != 0) {
            this.p = Long.MIN_VALUE;
        } else {
            this.p = bigDecimal.longValue();
        }
        BigDecimal bigDecimal2 = ie2Var.getBigDecimal("maximum");
        Object obj2 = ie2Var.get("exclusiveMaximum");
        if (obj2 == bool) {
            this.r = bigDecimal2;
            this.t = true;
        } else if (obj2 instanceof Number) {
            bigDecimal2 = ie2Var.getBigDecimal("exclusiveMaximum");
            this.r = bigDecimal2;
            this.t = true;
        } else {
            this.r = bigDecimal2;
            this.t = false;
        }
        if (bigDecimal2 == null || bigDecimal2.compareTo(BigDecimal.valueOf(bigDecimal2.longValue())) != 0) {
            this.s = Long.MIN_VALUE;
        } else {
            this.s = bigDecimal2.longValue();
        }
        BigDecimal bigDecimal3 = ie2Var.getBigDecimal("multipleOf");
        this.u = bigDecimal3;
        if (bigDecimal3 == null) {
            this.v = Long.MIN_VALUE;
            return;
        }
        long jLongValue = bigDecimal3.longValue();
        if (bigDecimal3.compareTo(BigDecimal.valueOf(jLongValue)) == 0) {
            this.v = jLongValue;
        } else {
            this.v = Long.MIN_VALUE;
        }
    }

    @Override // defpackage.eg2
    public eg2$b k() {
        return eg2$b.Number;
    }

    @Override // defpackage.eg2
    public ie2 s() {
        ie2 ie2VarOf = ie2.of("type", (Object) "number");
        long j = this.p;
        if (j != Long.MIN_VALUE) {
            ie2VarOf.put(this.q ? "exclusiveMinimum" : "minimum", Long.valueOf(j));
        } else {
            BigDecimal bigDecimal = this.o;
            if (bigDecimal != null) {
                ie2VarOf.put(this.q ? "exclusiveMinimum" : "minimum", bigDecimal);
            }
        }
        if (this.s != Long.MIN_VALUE) {
            ie2VarOf.put(this.t ? "exclusiveMaximum" : "maximum", Long.valueOf(this.p));
        } else {
            BigDecimal bigDecimal2 = this.r;
            if (bigDecimal2 != null) {
                ie2VarOf.put(this.t ? "exclusiveMaximum" : "maximum", bigDecimal2);
            }
        }
        long j2 = this.v;
        if (j2 != Long.MIN_VALUE) {
            ie2VarOf.put("multipleOf", Long.valueOf(j2));
            return ie2VarOf;
        }
        BigDecimal bigDecimal3 = this.u;
        if (bigDecimal3 != null) {
            ie2VarOf.put("multipleOf", bigDecimal3);
        }
        return ie2VarOf;
    }

    @Override // defpackage.eg2
    public h85 t(double d) {
        BigDecimal bigDecimal = this.o;
        if (bigDecimal != null) {
            long j = this.p;
            if (j != Long.MIN_VALUE) {
                boolean z = this.q;
                double d2 = j;
                if (!z ? d < d2 : d <= d2) {
                    return new h85(false, z ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", bigDecimal, Double.valueOf(d));
                }
            } else {
                double dDoubleValue = bigDecimal.doubleValue();
                boolean z2 = this.q;
                if (!z2 ? d < dDoubleValue : d <= dDoubleValue) {
                    return new h85(false, z2 ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", this.o, Double.valueOf(d));
                }
            }
        }
        BigDecimal bigDecimal2 = this.r;
        if (bigDecimal2 != null) {
            long j2 = this.s;
            if (j2 != Long.MIN_VALUE) {
                boolean z3 = this.t;
                double d3 = j2;
                if (!z3 ? d > d3 : d >= d3) {
                    return new h85(false, z3 ? "exclusiveMaximum not match, expect >= %s, but %s" : "maximum not match, expect >= %s, but %s", bigDecimal2, Double.valueOf(d));
                }
            } else {
                double dDoubleValue2 = bigDecimal2.doubleValue();
                boolean z4 = this.t;
                if (!z4 ? d > dDoubleValue2 : d >= dDoubleValue2) {
                    return new h85(false, z4 ? "exclusiveMaximum not match, expect >= %s, but %s" : "maximum not match, expect >= %s, but %s", this.r, Double.valueOf(d));
                }
            }
        }
        BigDecimal bigDecimal3 = this.u;
        if (bigDecimal3 != null) {
            long j3 = this.v;
            if (j3 != Long.MIN_VALUE && d % j3 != 0.0d) {
                return new h85(false, "multipleOf not match, expect multipleOf %s, but %s", bigDecimal3, Double.valueOf(d));
            }
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(d);
            if (bigDecimalValueOf.divideAndRemainder(this.u)[1].abs().compareTo(BigDecimal.ZERO) > 0) {
                return new h85(false, "multipleOf not match, expect multipleOf %s, but %s", this.u, bigDecimalValueOf);
            }
        }
        return eg2.e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0075, code lost:
    
        if (r7 == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0077, code lost:
    
        r8 = "exclusiveMaximum not match, expect >= %s, but %s";
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0083, code lost:
    
        return new defpackage.h85(false, r8, r4, java.lang.Long.valueOf(r11));
     */
    @Override // defpackage.eg2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h85 u(long j) {
        BigDecimal bigDecimalValueOf;
        BigDecimal bigDecimal = this.o;
        if (bigDecimal != null) {
            long j2 = this.p;
            if (j2 != Long.MIN_VALUE) {
                boolean z = this.q;
                if (!z ? j < j2 : j <= j2) {
                    return new h85(false, z ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", bigDecimal, Long.valueOf(j));
                }
                bigDecimalValueOf = null;
            } else {
                bigDecimalValueOf = BigDecimal.valueOf(j);
                boolean z2 = this.q;
                BigDecimal bigDecimal2 = this.o;
                if (!z2 ? bigDecimal2.compareTo(bigDecimalValueOf) > 0 : bigDecimal2.compareTo(bigDecimalValueOf) >= 0) {
                    return new h85(false, this.q ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", this.o, Long.valueOf(j));
                }
            }
        } else {
            bigDecimalValueOf = null;
        }
        BigDecimal bigDecimal3 = this.r;
        if (bigDecimal3 != null) {
            long j3 = this.s;
            String str = "maximum not match, expect >= %s, but %s";
            if (j3 == Long.MIN_VALUE) {
                if (bigDecimalValueOf == null) {
                    bigDecimalValueOf = BigDecimal.valueOf(j);
                }
                boolean z3 = this.t;
                BigDecimal bigDecimal4 = this.r;
                if (!z3 ? bigDecimal4.compareTo(bigDecimalValueOf) < 0 : bigDecimal4.compareTo(bigDecimalValueOf) <= 0) {
                    return new h85(false, this.t ? "exclusiveMaximum not match, expect >= %s, but %s" : "maximum not match, expect >= %s, but %s", this.r, Long.valueOf(j));
                }
            } else if ((r7 = this.t)) {
            }
        }
        BigDecimal bigDecimal5 = this.u;
        if (bigDecimal5 != null) {
            long j4 = this.v;
            if (j4 != Long.MIN_VALUE && j % j4 != 0) {
                return new h85(false, "multipleOf not match, expect multipleOf %s, but %s", bigDecimal5, bigDecimalValueOf);
            }
            if (bigDecimalValueOf == null) {
                bigDecimalValueOf = BigDecimal.valueOf(j);
            }
            if (bigDecimalValueOf.divideAndRemainder(this.u)[1].abs().compareTo(BigDecimal.ZERO) > 0) {
                return new h85(false, "multipleOf not match, expect multipleOf %s, but %s", this.u, Long.valueOf(j));
            }
        }
        return eg2.e;
    }

    @Override // defpackage.eg2
    public h85 v(Double d) {
        return d == null ? eg2.e : t(d.doubleValue());
    }

    @Override // defpackage.eg2
    public h85 w(Float f) {
        return f == null ? eg2.e : t(f.doubleValue());
    }

    @Override // defpackage.eg2
    public h85 x(Integer num) {
        return num == null ? eg2.e : u(num.longValue());
    }

    @Override // defpackage.eg2
    public h85 y(Long l) {
        return l == null ? eg2.e : u(l.longValue());
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0086, code lost:
    
        if (r4.t == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0088, code lost:
    
        r1 = "exclusiveMaximum not match, expect >= %s, but %s";
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x008b, code lost:
    
        r1 = "maximum not match, expect >= %s, but %s";
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0096, code lost:
    
        return new defpackage.h85(false, r1, r4.r, r5);
     */
    @Override // defpackage.eg2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h85 z(Object obj) {
        BigDecimal bigDecimal;
        if (obj == null) {
            return this.w ? eg2.f : eg2.e;
        }
        if (!(obj instanceof Number)) {
            return this.w ? eg2.j : eg2.e;
        }
        Number number = (Number) obj;
        if ((number instanceof Byte) || (number instanceof Short) || (number instanceof Integer) || (number instanceof Long)) {
            return u(number.longValue());
        }
        if ((number instanceof Float) || (number instanceof Double)) {
            return t(number.doubleValue());
        }
        if (number instanceof BigInteger) {
            bigDecimal = new BigDecimal((BigInteger) number);
        } else {
            if (!(number instanceof BigDecimal)) {
                return new h85(false, "expect type %s, but %s", eg2$b.Number, obj.getClass());
            }
            bigDecimal = (BigDecimal) number;
        }
        BigDecimal bigDecimal2 = this.o;
        if (bigDecimal2 != null && (!this.q ? bigDecimal2.compareTo(bigDecimal) <= 0 : bigDecimal2.compareTo(bigDecimal) < 0)) {
            return new h85(false, this.q ? "exclusiveMinimum not match, expect >= %s, but %s" : "minimum not match, expect >= %s, but %s", this.o, obj);
        }
        BigDecimal bigDecimal3 = this.r;
        if (bigDecimal3 != null) {
            if (this.t) {
            }
        }
        BigDecimal bigDecimal4 = this.u;
        return (bigDecimal4 == null || bigDecimal.divideAndRemainder(bigDecimal4)[1].abs().compareTo(BigDecimal.ZERO) <= 0) ? eg2.e : new h85(false, "multipleOf not match, expect multipleOf %s, but %s", this.u, bigDecimal);
    }
}
