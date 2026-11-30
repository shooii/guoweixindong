package defpackage;

import java.lang.reflect.Type;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fa3 extends gd3 {
    public final Function c;

    public fa3(Class cls, Function function) {
        super(cls);
        this.c = function;
    }

    @Override // defpackage.gd3, defpackage.w63
    public /* bridge */ /* synthetic */ Object createInstance(long j) {
        return super.createInstance(j);
    }

    @Override // defpackage.gd3, defpackage.w63
    public /* bridge */ /* synthetic */ Class getObjectClass() {
        return super.getObjectClass();
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        String strE2 = xf2Var.E2();
        if (strE2 == null || strE2.isEmpty()) {
            return null;
        }
        return this.c.apply(strE2);
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        String strE2 = xf2Var.E2();
        if (strE2 == null) {
            return null;
        }
        return this.c.apply(strE2);
    }
}
