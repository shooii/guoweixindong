package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class uj1 extends ri1 {
    public final w63 w;
    public final boolean x;
    public final boolean y;

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    public uj1(String str, Type type, Class cls, int i, long j, String str2, Locale locale, Object obj, eg2 eg2Var, Method method, Field field, w63 w63Var) {
        boolean z;
        super(str, type, cls, i, j, str2, locale, obj, eg2Var, method, field);
        this.w = w63Var;
        boolean z2 = false;
        if (str2 != null) {
            z = true;
            if (!str2.equals("millis")) {
                if (str2.equals("unixtime")) {
                    z = false;
                    z2 = true;
                } else {
                    z = false;
                }
            }
        } else {
            z = false;
        }
        this.x = z2;
        this.y = z;
    }

    @Override // defpackage.ri1
    public boolean B(Class cls) {
        return cls == Date.class || cls == String.class;
    }

    public abstract void C(Object obj, Instant instant);

    public abstract void D(Object obj, LocalDateTime localDateTime);

    public abstract void E(Object obj, ZonedDateTime zonedDateTime);

    public abstract void F(Object obj, Date date);

    public abstract void G(Object obj);

    @Override // defpackage.ri1
    public void c(Object obj, Object obj2) {
        if (obj2 == null) {
            G(obj);
            return;
        }
        if (obj2 instanceof String) {
            String str = (String) obj2;
            if (str.isEmpty() || "null".equals(str)) {
                G(obj);
                return;
            }
            if ((this.f == null || this.x || this.y) && h52.i(str)) {
                long j = Long.parseLong(str);
                if (this.x) {
                    j *= 1000;
                }
                b(obj, j);
                return;
            }
            obj2 = bo0.v(str, this.f, bo0.a);
        }
        if (obj2 instanceof Date) {
            F(obj, (Date) obj2);
            return;
        }
        if (obj2 instanceof Instant) {
            C(obj, (Instant) obj2);
            return;
        }
        if (obj2 instanceof Long) {
            b(obj, ((Long) obj2).longValue());
            return;
        }
        if (obj2 instanceof LocalDateTime) {
            D(obj, (LocalDateTime) obj2);
        } else if (obj2 instanceof ZonedDateTime) {
            E(obj, (ZonedDateTime) obj2);
        } else {
            le2.a("not support value ", obj2.getClass());
        }
    }

    @Override // defpackage.ri1
    public final w63 n(xf2$c xf2_c) {
        return this.w;
    }

    @Override // defpackage.ri1
    public final w63 t(xf2 xf2Var) {
        return this.w;
    }

    @Override // defpackage.ri1
    public final Object y(xf2 xf2Var) {
        return this.w.readObject(xf2Var, this.d, this.b, this.e);
    }
}
