package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.function.BiConsumer;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class tl1 extends ri1 {
    public w63 w;
    public final BiConsumer x;

    public tl1(String str, Type type, Class cls, int i, long j, String str2, Locale locale, Object obj, eg2 eg2Var, Method method, Field field, BiConsumer biConsumer) {
        super(str, type, cls, i, j, str2, locale, obj, eg2Var, method, field);
        this.x = biConsumer;
    }

    @Override // defpackage.ri1
    public void A(xf2 xf2Var, Object obj) {
        if (!this.m && xf2Var.o0() != -110) {
            long jH = xf2Var.b0().h();
            if ((xf2$d.IgnoreNoneSerializable.mask & jH) != 0) {
                xf2Var.P2();
                return;
            } else if ((jH & xf2$d.ErrorOnNoneSerializable.mask) != 0) {
                he2.a("not support none-Serializable");
                return;
            }
        }
        if (this.w == null) {
            this.w = xf2Var.b0().j(this.d);
        }
        if (!xf2Var.E0()) {
            c(obj, this.w.readJSONBObject(xf2Var, this.d, this.b, this.e));
            return;
        }
        String strD2 = xf2Var.D2();
        if ("..".equals(strD2)) {
            c(obj, obj);
        } else {
            g(xf2Var, obj, strD2);
        }
    }

    @Override // defpackage.ri1
    public void a(Object obj, int i) {
        c(obj, Integer.valueOf(i));
    }

    @Override // defpackage.ri1
    public void b(Object obj, long j) {
        c(obj, Long.valueOf(j));
    }

    @Override // defpackage.ri1
    public void c(Object obj, Object obj2) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(obj2);
        }
        if (obj2 != null || (this.e & xf2$d.IgnoreSetNullValue.mask) == 0) {
            if (this.c == Character.TYPE && (obj2 instanceof String)) {
                String str = (String) obj2;
                obj2 = str.length() > 0 ? Character.valueOf(str.charAt(0)) : (char) 0;
            }
            if (obj2 != null && !this.c.isInstance(obj2)) {
                obj2 = c55.c(obj2, this.d);
            }
            try {
                BiConsumer biConsumer = this.x;
                if (biConsumer != null) {
                    biConsumer.accept(obj, obj2);
                    return;
                }
                Method method = this.g;
                if (method != null) {
                    method.invoke(obj, obj2);
                } else {
                    md2.a.putObject(obj, this.i, obj2);
                }
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder("set ");
                sb.append(this.x != null ? super.toString() : this.b);
                sb.append(" error");
                throw new ae2(sb.toString(), e);
            }
        }
    }

    @Override // defpackage.ri1
    public w63 k() {
        return this.w;
    }

    @Override // defpackage.ri1
    public w63 n(xf2$c xf2_c) {
        if (this.p != null) {
            return this.p;
        }
        w63 w63VarJ = ri1.j(this.d, this.c, this.f, this.k);
        if (w63VarJ != null) {
            this.p = w63VarJ;
            return w63VarJ;
        }
        if (Map.class.isAssignableFrom(this.c)) {
            w63 w63VarD = hc3.d(this.d, this.c, this.e);
            this.p = w63VarD;
            return w63VarD;
        }
        boolean zIsAssignableFrom = Collection.class.isAssignableFrom(this.c);
        Type type = this.d;
        if (zIsAssignableFrom) {
            w63 w63VarN = qb3.n(type, this.c, this.e);
            this.p = w63VarN;
            return w63VarN;
        }
        w63 w63VarJ2 = xf2_c.j(type);
        this.p = w63VarJ2;
        return w63VarJ2;
    }

    @Override // defpackage.ri1
    public w63 t(xf2 xf2Var) {
        w63 w63Var = this.w;
        if (w63Var != null) {
            return w63Var;
        }
        if (this.p != null) {
            return this.p;
        }
        w63 w63VarJ = ri1.j(this.d, this.c, this.f, this.k);
        if (w63VarJ != null) {
            this.p = w63VarJ;
            return w63VarJ;
        }
        Class cls = this.c;
        if (cls != null && Map.class.isAssignableFrom(cls)) {
            w63 w63VarD = hc3.d(this.d, this.c, this.e);
            this.p = w63VarD;
            return w63VarD;
        }
        Class cls2 = this.c;
        if (cls2 == null || !Collection.class.isAssignableFrom(cls2)) {
            w63 w63VarJ0 = xf2Var.j0(this.d);
            this.p = w63VarJ0;
            return w63VarJ0;
        }
        w63 w63VarN = qb3.n(this.d, this.c, this.e);
        this.p = w63VarN;
        return w63VarN;
    }

    @Override // defpackage.ri1
    public void x(xf2 xf2Var, Object obj) {
        w63 w63VarT = this.w;
        if (w63VarT == null) {
            w63VarT = t(xf2Var);
            this.w = w63VarT;
        }
        if ((w63VarT instanceof m83) && this.h != null) {
            ri1 fieldReader = this.w.getFieldReader(xf2Var.c0());
            if (fieldReader != null) {
                try {
                    Object objCreateInstance = this.h.get(obj);
                    if (objCreateInstance == null) {
                        objCreateInstance = this.w.createInstance(this.e);
                        c(obj, objCreateInstance);
                    }
                    fieldReader.z(xf2Var, objCreateInstance);
                    return;
                } catch (Exception e) {
                    od2.a("read unwrapped field error", e);
                    return;
                }
            }
        }
        xf2Var.P2();
    }

    @Override // defpackage.ri1
    public Object y(xf2 xf2Var) {
        if (this.w == null) {
            this.w = t(xf2Var);
        }
        boolean zA0 = xf2Var.A0();
        w63 w63Var = this.w;
        Object jSONBObject = zA0 ? w63Var.readJSONBObject(xf2Var, this.d, this.b, this.e) : w63Var.readObject(xf2Var, this.d, this.b, this.e);
        Function buildFunction = this.w.getBuildFunction();
        return buildFunction != null ? buildFunction.apply(jSONBObject) : jSONBObject;
    }

    @Override // defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        String str;
        Object object;
        if (!this.m) {
            long jH = xf2Var.b0().h();
            if ((xf2$d.IgnoreNoneSerializable.mask & jH) != 0) {
                xf2Var.P2();
                return;
            } else if ((jH & xf2$d.ErrorOnNoneSerializable.mask) != 0) {
                he2.a("not support none-Serializable");
                return;
            }
        }
        w63 w63VarJ = this.w;
        if (w63VarJ == null) {
            w63VarJ = ri1.j(this.d, this.c, this.f, this.k);
            if (w63VarJ != null) {
                this.w = w63VarJ;
            } else {
                w63VarJ = xf2Var.b0().j(this.d);
                this.w = w63VarJ;
            }
        }
        if (xf2Var.E0()) {
            String strD2 = xf2Var.D2();
            if ("..".equals(strD2)) {
                c(obj, obj);
                return;
            } else {
                g(xf2Var, obj, strD2);
                return;
            }
        }
        try {
            if (xf2Var.Z0()) {
                Class cls = this.c;
                if (cls == OptionalInt.class) {
                    object = OptionalInt.empty();
                } else if (cls == OptionalLong.class) {
                    object = OptionalLong.empty();
                } else if (cls == OptionalDouble.class) {
                    object = OptionalDouble.empty();
                } else {
                    object = cls == Optional.class ? Optional.empty() : null;
                }
            } else if (!xf2Var.A0()) {
                object = w63VarJ.readObject(xf2Var, this.d, this.b, this.e);
            } else if (this.c == Object.class) {
                w63 w63VarT = xf2Var.T(Object.class, 0L, this.e);
                object = w63VarT != null ? w63VarT.readJSONBObject(xf2Var, this.d, this.b, this.e) : xf2Var.w1();
            } else {
                object = w63VarJ.readJSONBObject(xf2Var, this.d, this.b, this.e);
            }
            c(obj, object);
            if (this.r) {
                xp.x0(object, obj);
            }
        } catch (fg2 e) {
            throw e;
        } catch (Exception | IllegalAccessError e2) {
            Member member = this.h;
            if (member == null) {
                member = this.g;
            }
            if (member != null) {
                str = "read field '" + member.getDeclaringClass().getName() + "." + member.getName();
            } else {
                str = "read field " + this.b + " error";
            }
            od2.a(xf2Var.s0(str), e2);
        }
    }
}
