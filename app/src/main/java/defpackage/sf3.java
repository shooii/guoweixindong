package defpackage;

import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class sf3 extends xh3 {
    public static final sf3 b = new sf3();

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.K0();
            return;
        }
        AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
        ig2Var.C0();
        for (int i = 0; i < atomicIntegerArray.length(); i++) {
            if (i != 0) {
                ig2Var.T0();
            }
            ig2Var.m1(atomicIntegerArray.get(i));
        }
        ig2Var.e();
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.K0();
            return;
        }
        AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
        ig2Var.D0(atomicIntegerArray.length());
        for (int i = 0; i < atomicIntegerArray.length(); i++) {
            ig2Var.m1(atomicIntegerArray.get(i));
        }
    }
}
