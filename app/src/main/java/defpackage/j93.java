package defpackage;

import java.lang.reflect.Type;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class j93 extends gd3 {
    public static final j93 c = new j93();
    public static final long d = wq1.a("BitSet");

    public j93() {
        super(BitSet.class);
    }

    public BitSet a(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.Z0()) {
            return null;
        }
        if (!xf2Var.S0((byte) -110) || xf2Var.G2() == d) {
            return BitSet.valueOf(xf2Var.D1());
        }
        he2.a(xf2Var.s0(xf2Var.m0()));
        return null;
    }

    public BitSet b(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.Z0()) {
            return null;
        }
        return BitSet.valueOf(xf2Var.D1());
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
    public /* bridge */ /* synthetic */ Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return a(xf2Var, type, obj, j);
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        return b(xf2Var, type, obj, j);
    }
}
