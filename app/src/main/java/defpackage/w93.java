package defpackage;

import cn.jpush.android.service.WakedResultReceiver;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class w93 implements w63 {
    public static final long j = wq1.a("0");
    public static final long k = wq1.a(WakedResultReceiver.CONTEXT_KEY);
    public final Class b;
    public final long c;
    public final Enum d;
    public final Enum e;
    public long f;
    public long g;
    public long h;
    public long i;

    public w93(Class cls, Enum[] enumArr, Enum[] enumArr2, long[] jArr) {
        this.b = cls;
        this.c = wq1.a(c55.o(cls));
        this.d = enumArr2[0];
        this.e = enumArr2[1];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < jArr.length; i3++) {
            long j2 = jArr[i3];
            Enum r3 = enumArr[i3];
            if (r3 == this.d) {
                int i4 = i + 1;
                if (i == 0) {
                    this.f = j2;
                } else {
                    this.g = j2;
                }
                i = i4;
            } else if (r3 == this.e) {
                int i5 = i2 + 1;
                if (i2 == 0) {
                    this.h = j2;
                } else {
                    this.i = j2;
                }
                i2 = i5;
            }
        }
    }

    public Enum a(String str) {
        if (str == null) {
            return null;
        }
        return b(wq1.a(str));
    }

    public Enum b(long j2) {
        if (this.f == j2 || this.g == j2) {
            return this.d;
        }
        if (this.h == j2 || this.i == j2) {
            return this.e;
        }
        return null;
    }

    public Enum c(int i) {
        if (i == 0) {
            return this.d;
        }
        if (i != 1) {
            return null;
        }
        return this.e;
    }

    @Override // defpackage.w63
    public Class getObjectClass() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009c  */
    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j2) {
        Enum r5;
        int iL0 = xf2Var.l0();
        int iO0 = xf2Var.o0();
        if (iO0 == -110) {
            xf2Var.N0();
            if (xf2Var.G2() != this.c) {
                he2.a(xf2Var.s0("not support enumType : " + xf2Var.m0()));
                return null;
            }
        }
        if (iO0 < -16 || iO0 > 72) {
            long jI2 = xf2Var.I2();
            if (this.f == jI2 || this.g == jI2 || j == jI2) {
                r5 = this.d;
            } else if (this.h == jI2 || this.i == jI2 || k == jI2) {
                r5 = this.e;
            } else {
                long jH0 = xf2Var.h0();
                if (this.f == jH0 || this.g == jH0) {
                    r5 = this.d;
                } else if (this.h == jH0 || this.i == jH0) {
                    r5 = this.e;
                } else {
                    r5 = null;
                }
            }
        } else {
            if (iO0 <= 47) {
                xf2Var.N0();
            } else {
                iO0 = xf2Var.T1();
            }
            if (iO0 == 0) {
                r5 = this.d;
            } else if (iO0 == 1) {
                r5 = this.e;
            } else {
                r5 = null;
            }
        }
        if (r5 != null || xf2Var.l0() != iL0 || !(type instanceof ParameterizedType) || !List.class.isAssignableFrom((Class) ((ParameterizedType) type).getRawType())) {
            return r5;
        }
        he2.a(w93.class.getSimpleName().concat(" parses error, JSONReader not forward when field type belongs to collection to avoid OOM"));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0021  */
    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j2) {
        Enum r4;
        int iL0 = xf2Var.l0();
        if (xf2Var.z0()) {
            int iT1 = xf2Var.T1();
            if (iT1 == 0) {
                r4 = this.d;
            } else if (iT1 == 1) {
                r4 = this.e;
            } else {
                r4 = null;
            }
        } else if (xf2Var.a1()) {
            r4 = null;
        } else {
            long jI2 = xf2Var.I2();
            if (this.f == jI2 || this.g == jI2 || j == jI2) {
                r4 = this.d;
            } else if (this.h == jI2 || this.i == jI2 || k == jI2) {
                r4 = this.e;
            } else {
                long jH0 = xf2Var.h0();
                if (this.f == jH0 || this.g == jH0) {
                    r4 = this.d;
                } else if (this.h == jH0 || this.i == jH0) {
                    r4 = this.e;
                } else {
                    r4 = null;
                }
            }
        }
        if (r4 != null || xf2Var.l0() != iL0 || !(type instanceof ParameterizedType) || !List.class.isAssignableFrom((Class) ((ParameterizedType) type).getRawType())) {
            return r4;
        }
        he2.a(w93.class.getSimpleName().concat(" parses error, JSONReader not forward when field type belongs to collection to avoid OOM"));
        return null;
    }
}
