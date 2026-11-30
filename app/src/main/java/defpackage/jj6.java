package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class jj6 extends pj6 {
    public jj6(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // defpackage.pj6
    public final double a(Object obj, long j) {
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // defpackage.pj6
    public final float b(Object obj, long j) {
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // defpackage.pj6
    public final void c(Object obj, long j, boolean z) {
        if (sj6.h) {
            sj6.n(obj, j, z);
        } else {
            sj6.o(obj, j, z);
        }
    }

    @Override // defpackage.pj6
    public final void d(Object obj, long j, byte b) {
        if (sj6.h) {
            sj6.p(obj, j, b);
        } else {
            sj6.q(obj, j, b);
        }
    }

    @Override // defpackage.pj6
    public final void e(Object obj, long j, double d) {
        this.a.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // defpackage.pj6
    public final void f(Object obj, long j, float f) {
        this.a.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // defpackage.pj6
    public final boolean g(Object obj, long j) {
        return sj6.h ? sj6.y(obj, j) : sj6.z(obj, j);
    }
}
