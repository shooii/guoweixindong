package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class jg0$a extends jg0 {
    public jg0$a() {
        super(null);
    }

    @Override // defpackage.jg0
    public jg0 d(int i, int i2) {
        return l(Integer.compare(i, i2));
    }

    @Override // defpackage.jg0
    public jg0 e(long j, long j2) {
        return l(Long.compare(j, j2));
    }

    @Override // defpackage.jg0
    public jg0 f(Comparable comparable, Comparable comparable2) {
        return l(comparable.compareTo(comparable2));
    }

    @Override // defpackage.jg0
    public jg0 g(Object obj, Object obj2, Comparator comparator) {
        return l(comparator.compare(obj, obj2));
    }

    @Override // defpackage.jg0
    public jg0 h(boolean z, boolean z2) {
        return l(Boolean.compare(z, z2));
    }

    @Override // defpackage.jg0
    public jg0 i(boolean z, boolean z2) {
        return l(Boolean.compare(z2, z));
    }

    @Override // defpackage.jg0
    public int j() {
        return 0;
    }

    public jg0 l(int i) {
        if (i < 0) {
            return jg0.a();
        }
        return i > 0 ? jg0.b() : jg0.c();
    }
}
