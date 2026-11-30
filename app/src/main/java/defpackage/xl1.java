package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.time.OffsetDateTime;
import java.util.Locale;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xl1 extends tl1 {
    public xl1(String str, Type type, Class cls, int i, long j, String str2, Locale locale, Object obj, eg2 eg2Var, Method method, Field field, BiConsumer biConsumer) {
        super(str, type, cls, i, j, str2, locale, obj, eg2Var, method, field, biConsumer);
        this.w = pc3.c(str2, locale);
    }

    @Override // defpackage.tl1, defpackage.ri1
    public w63 n(xf2$c xf2_c) {
        return this.w;
    }

    @Override // defpackage.tl1, defpackage.ri1
    public w63 t(xf2 xf2Var) {
        return this.w;
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        c(obj, this.f != null ? (OffsetDateTime) this.w.readObject(xf2Var) : xf2Var.B2());
    }
}
