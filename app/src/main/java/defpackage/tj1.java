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
public final class tj1 extends uj1 {
    public final BiConsumer z;

    public tj1(String str, Type type, Class cls, int i, long j, String str2, Locale locale, Object obj, eg2 eg2Var, Field field, Method method, BiConsumer biConsumer) {
        super(str, type, cls, i, j, str2, locale, obj, eg2Var, method, field, s93.c(str2, locale));
        this.z = biConsumer;
    }

    @Override // defpackage.uj1
    public void C(Object obj, Instant instant) {
        F(obj, Date.from(instant));
    }

    @Override // defpackage.uj1
    public void D(Object obj, LocalDateTime localDateTime) {
        F(obj, Date.from(localDateTime.toInstant(bo0.a.getRules().getOffset(localDateTime))));
    }

    @Override // defpackage.uj1
    public void E(Object obj, ZonedDateTime zonedDateTime) {
        F(obj, new Date(zonedDateTime.toInstant().toEpochMilli()));
    }

    @Override // defpackage.uj1
    public void F(Object obj, Date date) {
        BiConsumer biConsumer = this.z;
        if (biConsumer != null) {
            biConsumer.accept(obj, date);
            return;
        }
        if (obj == null) {
            ge2.a("set ", this.b, " error, object is null");
            return;
        }
        Method method = this.g;
        if (method != null) {
            try {
                method.invoke(obj, date);
                return;
            } catch (Exception e) {
                sj1.a("set ", this.b, e);
                return;
            }
        }
        long j = this.i;
        if (j != -1) {
            md2.a.putObject(obj, j, date);
            return;
        }
        try {
            this.h.set(obj, date);
        } catch (Exception e2) {
            sj1.a("set ", this.b, e2);
        }
    }

    @Override // defpackage.uj1
    public void G(Object obj) {
        F(obj, null);
    }

    @Override // defpackage.ri1
    public void b(Object obj, long j) {
        F(obj, new Date(j));
    }

    @Override // defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        F(obj, (Date) this.w.readObject(xf2Var, this.d, this.b, this.e));
    }
}
