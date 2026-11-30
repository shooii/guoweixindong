package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.Locale;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class em1 extends uj1 {
    public final BiConsumer z;

    public em1(String str, Type type, Class cls, int i, long j, String str2, Locale locale, Object obj, eg2 eg2Var, Field field, Method method, BiConsumer biConsumer) {
        super(str, type, cls, i, j, str2, locale, obj, eg2Var, method, field, bd3.c(str2, locale));
        this.z = biConsumer;
    }

    @Override // defpackage.ri1
    public final void A(xf2 xf2Var, Object obj) {
        E(obj, xf2Var.J2());
    }

    @Override // defpackage.uj1, defpackage.ri1
    public /* bridge */ /* synthetic */ boolean B(Class cls) {
        return super.B(cls);
    }

    @Override // defpackage.uj1
    public void C(Object obj, Instant instant) {
        E(obj, ZonedDateTime.ofInstant(instant, bo0.a));
    }

    @Override // defpackage.uj1
    public void D(Object obj, LocalDateTime localDateTime) {
        E(obj, ZonedDateTime.of(localDateTime, bo0.a));
    }

    @Override // defpackage.uj1
    public void E(Object obj, ZonedDateTime zonedDateTime) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(zonedDateTime);
        }
        if (zonedDateTime != null || (this.e & xf2$d.IgnoreSetNullValue.mask) == 0) {
            if (obj == null) {
                ge2.a("set ", this.b, " error, object is null");
                return;
            }
            BiConsumer biConsumer = this.z;
            if (biConsumer != null) {
                biConsumer.accept(obj, zonedDateTime);
                return;
            }
            Method method = this.g;
            if (method != null) {
                try {
                    method.invoke(obj, zonedDateTime);
                    return;
                } catch (Exception e) {
                    sj1.a("set ", this.b, e);
                    return;
                }
            }
            long j = this.i;
            if (j != -1) {
                md2.a.putObject(obj, j, zonedDateTime);
                return;
            }
            try {
                this.h.set(obj, zonedDateTime);
            } catch (Exception e2) {
                sj1.a("set ", this.b, e2);
            }
        }
    }

    @Override // defpackage.uj1
    public void F(Object obj, Date date) {
        E(obj, ZonedDateTime.ofInstant(date.toInstant(), bo0.a));
    }

    @Override // defpackage.uj1
    public void G(Object obj) {
        E(obj, null);
    }

    @Override // defpackage.ri1
    public void b(Object obj, long j) {
        E(obj, ZonedDateTime.ofInstant(Instant.ofEpochMilli(j), bo0.a));
    }

    @Override // defpackage.uj1, defpackage.ri1
    public /* bridge */ /* synthetic */ void c(Object obj, Object obj2) {
        super.c(obj, obj2);
    }

    @Override // defpackage.ri1
    public final void z(xf2 xf2Var, Object obj) {
        E(obj, (ZonedDateTime) this.w.readObject(xf2Var, this.d, this.b, this.e));
    }
}
