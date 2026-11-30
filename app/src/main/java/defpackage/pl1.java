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
public final class pl1 extends uj1 {
    public final BiConsumer z;

    public pl1(String str, Type type, Class cls, int i, long j, String str2, Locale locale, Object obj, eg2 eg2Var, Field field, Method method, BiConsumer biConsumer) {
        Locale locale2;
        wb3 wb3Var;
        if (str2 != null) {
            locale2 = locale;
            wb3Var = new wb3(str2, locale2);
        } else {
            locale2 = locale;
            wb3Var = wb3.p;
        }
        super(str, type, cls, i, j, str2, locale2, obj, eg2Var, method, field, wb3Var);
        this.z = biConsumer;
    }

    @Override // defpackage.uj1, defpackage.ri1
    public boolean B(Class cls) {
        Class cls2 = this.c;
        return cls2 == Instant.class || cls2 == Long.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.time.LocalDateTime] */
    @Override // defpackage.uj1
    public void C(Object obj, Instant instant) {
        D(obj, instant.atZone(bo0.a).toLocalDateTime());
    }

    @Override // defpackage.uj1
    public void D(Object obj, LocalDateTime localDateTime) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(localDateTime);
        }
        if (obj == null) {
            ge2.a("set ", this.b, " error, object is null");
            return;
        }
        if (localDateTime != null || (this.e & xf2$d.IgnoreSetNullValue.mask) == 0) {
            long j = this.i;
            if (j != -1) {
                md2.a.putObject(obj, j, localDateTime);
                return;
            }
            try {
                this.h.set(obj, localDateTime);
            } catch (Exception e) {
                sj1.a("set ", this.b, e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.time.LocalDateTime] */
    @Override // defpackage.uj1
    public void E(Object obj, ZonedDateTime zonedDateTime) {
        D(obj, zonedDateTime.toLocalDateTime());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.time.LocalDateTime] */
    @Override // defpackage.uj1
    public void F(Object obj, Date date) {
        D(obj, date.toInstant().atZone(bo0.a).toLocalDateTime());
    }

    @Override // defpackage.uj1
    public void G(Object obj) {
        D(obj, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.time.LocalDateTime] */
    @Override // defpackage.ri1
    public void b(Object obj, long j) {
        D(obj, Instant.ofEpochMilli(j).atZone(bo0.a).toLocalDateTime());
    }

    @Override // defpackage.uj1, defpackage.ri1
    public /* bridge */ /* synthetic */ void c(Object obj, Object obj2) {
        super.c(obj, obj2);
    }

    @Override // defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        D(obj, (LocalDateTime) this.w.readObject(xf2Var, this.d, this.b, this.e));
    }
}
