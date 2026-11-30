package defpackage;

import java.lang.reflect.Parameter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lk1 extends wl1 {
    public lk1(String str, Class cls, String str2, Parameter parameter, int i, long j, String str3, eg2 eg2Var) {
        super(str, cls, cls, str2, parameter, i, j, str3, eg2Var);
    }

    @Override // defpackage.tl1, defpackage.ri1
    public Object y(xf2 xf2Var) {
        Integer numS1 = xf2Var.S1();
        if (numS1 == null) {
            return null;
        }
        return Short.valueOf(numS1.shortValue());
    }
}
