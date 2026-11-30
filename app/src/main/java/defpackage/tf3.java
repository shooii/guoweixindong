package defpackage;

import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tf3 extends xh3 {
    public static final tf3 c = new tf3(null);
    public static final byte[] d = wd2.b("AtomicLong");
    public final Class b;

    public tf3(Class cls) {
        this.b = cls;
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.H1();
        } else {
            ig2Var.q1(((Number) obj).longValue());
        }
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.H1();
            return;
        }
        AtomicLong atomicLong = (AtomicLong) obj;
        if (ig2Var.m0(atomicLong, type)) {
            ig2Var.b2(d, -1591858996898070466L);
        }
        ig2Var.q1(atomicLong.longValue());
    }
}
