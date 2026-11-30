package defpackage;

import java.lang.reflect.Type;
import java.time.Instant;
import java.util.Map;
import java.util.function.LongFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yg2$f implements w63 {
    public final Class b;
    public final LongFunction c;

    public yg2$f(Class cls) {
        this.b = cls;
        try {
            this.c = ri2.e(cls.getConstructor(Long.TYPE));
        } catch (NoSuchMethodException e) {
            od2.a("create joda instant reader error", e);
            throw null;
        }
    }

    public Object a(long j) {
        return this.c.apply(j);
    }

    @Override // defpackage.w63
    public Object createInstance(Map map, long j) {
        Long l = (Long) map.get("millis");
        if (l != null) {
            return a(l.longValue());
        }
        Number number = (Number) map.get("epochSecond");
        if (number != null) {
            return a(number.longValue() * 1000);
        }
        he2.a("create joda instant error");
        return null;
    }

    @Override // defpackage.w63
    public Class getObjectClass() {
        return this.b;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return readObject(xf2Var, type, obj, j);
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.Z0()) {
            return null;
        }
        if (xf2Var.z0()) {
            return a(xf2Var.V1());
        }
        if (xf2Var.F0()) {
            Instant instantR1 = xf2Var.R1();
            if (instantR1 == null) {
                return null;
            }
            return a(instantR1.toEpochMilli());
        }
        if (xf2Var.D0()) {
            return createInstance(xf2Var.y2(), j);
        }
        he2.a(xf2Var.s0("not support"));
        return null;
    }
}
