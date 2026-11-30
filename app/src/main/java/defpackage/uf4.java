package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class uf4 extends tf4 {
    public static Set d() {
        return x71.INSTANCE;
    }

    public static final Set e(Set set) {
        set.getClass();
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : tf4.c(set.iterator().next());
        }
        return d();
    }

    public static Set f(Object... objArr) {
        objArr.getClass();
        return be.I(objArr);
    }
}
