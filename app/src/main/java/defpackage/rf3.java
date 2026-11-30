package defpackage;

import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class rf3 extends xh3 {
    public static final rf3 c = new rf3(null);
    public static final byte[] d = wd2.b("AtomicInteger");
    public final Class b;

    public rf3(Class cls) {
        this.b = cls;
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.H1();
        } else {
            ig2Var.m1(((AtomicInteger) obj).intValue());
        }
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.H1();
            return;
        }
        AtomicInteger atomicInteger = (AtomicInteger) obj;
        if (ig2Var.m0(atomicInteger, type)) {
            ig2Var.b2(d, 7576651708426282938L);
        }
        ig2Var.m1(atomicInteger.intValue());
    }
}
