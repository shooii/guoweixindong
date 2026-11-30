package defpackage;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class uc3 extends gd3 {
    public static final uc3 c = new uc3();
    public static final long d = wq1.a("S");

    public uc3() {
        super(Short.class);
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
        Integer numS1 = xf2Var.S1();
        if (numS1 == null) {
            return null;
        }
        return Short.valueOf(numS1.shortValue());
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        Integer numS1 = xf2Var.S1();
        if (numS1 == null) {
            return null;
        }
        return Short.valueOf(numS1.shortValue());
    }
}
