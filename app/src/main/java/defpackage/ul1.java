package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ul1 extends tl1 {
    public ul1(String str, Type type, Class cls, int i, long j, String str2, Object obj, eg2 eg2Var, Field field) {
        super(str, type == null ? field.getType() : type, cls, i, j, str2, null, obj, eg2Var, null, field, null);
    }

    public void C(Object obj, byte b) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(b);
        }
        long j = this.i;
        if (j != -1 && this.c == Byte.TYPE) {
            md2.a.putByte(obj, j, b);
            return;
        }
        try {
            this.h.setByte(obj, b);
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    public void D(Object obj, char c) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(c);
        }
        long j = this.i;
        if (j != -1 && this.c == Character.TYPE) {
            md2.a.putChar(obj, j, c);
            return;
        }
        try {
            this.h.setChar(obj, c);
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    public void E(Object obj, double d) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.d(d);
        }
        long j = this.i;
        if (j != -1 && this.c == Double.TYPE) {
            md2.a.putDouble(obj, j, d);
            return;
        }
        try {
            this.h.setDouble(obj, d);
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    public void F(Object obj, float f) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.d(f);
        }
        long j = this.i;
        if (j != -1 && this.c == Float.TYPE) {
            md2.a.putFloat(obj, j, f);
            return;
        }
        try {
            this.h.setFloat(obj, f);
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    public void G(Object obj, short s) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(s);
        }
        long j = this.i;
        if (j != -1 && this.c == Short.TYPE) {
            md2.a.putShort(obj, j, s);
            return;
        }
        try {
            this.h.setShort(obj, s);
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    public void H(Object obj, boolean z) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(Boolean.valueOf(z));
        }
        long j = this.i;
        if (j != -1 && this.c == Boolean.TYPE) {
            md2.a.putBoolean(obj, j, z);
            return;
        }
        try {
            this.h.setBoolean(obj, z);
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    public final void I(Object obj, Object obj2) {
        Class cls = this.c;
        if (cls == Integer.TYPE) {
            if (obj2 instanceof Number) {
                a(obj, ((Number) obj2).intValue());
                return;
            }
        } else if (cls == Long.TYPE) {
            if (obj2 instanceof Number) {
                b(obj, ((Number) obj2).longValue());
                return;
            }
        } else if (cls == Float.TYPE) {
            if (obj2 instanceof Number) {
                F(obj, ((Number) obj2).floatValue());
                return;
            }
        } else if (cls == Double.TYPE) {
            if (obj2 instanceof Number) {
                E(obj, ((Number) obj2).doubleValue());
                return;
            }
        } else if (cls == Short.TYPE) {
            if (obj2 instanceof Number) {
                G(obj, ((Number) obj2).shortValue());
                return;
            }
        } else if (cls == Byte.TYPE) {
            if (obj2 instanceof Number) {
                C(obj, ((Number) obj2).byteValue());
                return;
            }
        } else if (cls == Character.TYPE) {
            if (obj2 instanceof Character) {
                D(obj, ((Character) obj2).charValue());
                return;
            }
        } else if (cls == Boolean.TYPE && (obj2 instanceof Boolean)) {
            H(obj, ((Boolean) obj2).booleanValue());
            return;
        }
        uf2.a("set ", this.b, " error, type not support ", obj2.getClass());
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void a(Object obj, int i) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(i);
        }
        long j = this.i;
        if (j != -1 && this.c == Integer.TYPE) {
            md2.a.putInt(obj, j, i);
            return;
        }
        try {
            this.h.setInt(obj, i);
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void b(Object obj, long j) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(j);
        }
        long j2 = this.i;
        if (j2 != -1 && this.c == Long.TYPE) {
            md2.a.putLong(obj, j2, j);
            return;
        }
        try {
            this.h.setLong(obj, j);
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(obj2);
        }
        if (obj2 == null) {
            if ((this.e & xf2$d.IgnoreSetNullValue.mask) != 0) {
                return;
            }
        } else {
            if (this.c.isPrimitive()) {
                I(obj, obj2);
                return;
            }
            Type type = this.d;
            Class cls = this.c;
            if (type != cls && Map.class.isAssignableFrom(cls) && (obj2 instanceof Map) && this.c != Map.class) {
                obj2 = n(ce2.b()).createInstance((Map) obj2, new xf2$d[0]);
            } else if (!this.c.isInstance(obj2)) {
                if (obj2 instanceof String) {
                    String str = (String) obj2;
                    Class cls2 = this.c;
                    if (cls2 == LocalDate.class) {
                        String str2 = this.f;
                        obj2 = str2 != null ? LocalDate.parse(str, DateTimeFormatter.ofPattern(str2)) : bo0.w(str);
                    } else if (cls2 == Date.class) {
                        String str3 = this.f;
                        obj2 = str3 != null ? bo0.v(str, str3, bo0.a) : bo0.u(str);
                    }
                }
                if (!this.c.isInstance(obj2)) {
                    obj2 = c55.c(obj2, this.d);
                }
            }
        }
        long j = this.i;
        if (j != -1) {
            md2.a.putObject(obj, j, obj2);
            return;
        }
        try {
            this.h.set(obj, obj2);
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }
}
