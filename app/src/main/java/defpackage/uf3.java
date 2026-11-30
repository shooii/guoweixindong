package defpackage;

import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class uf3 extends xh3 {
    public static final uf3 b = new uf3();

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.K0();
            return;
        }
        AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
        ig2Var.C0();
        for (int i = 0; i < atomicLongArray.length(); i++) {
            if (i != 0) {
                ig2Var.T0();
            }
            ig2Var.q1(atomicLongArray.get(i));
        }
        ig2Var.e();
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.K0();
            return;
        }
        AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
        ig2Var.D0(atomicLongArray.length());
        for (int i = 0; i < atomicLongArray.length(); i++) {
            ig2Var.q1(atomicLongArray.get(i));
        }
    }
}
