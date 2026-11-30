package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface p34 extends bi0 {
    @Override // defpackage.bi0
    default Set a(bi0$a bi0_a) {
        return m().a(bi0_a);
    }

    @Override // defpackage.bi0
    default Object b(bi0$a bi0_a, Object obj) {
        return m().b(bi0_a, obj);
    }

    @Override // defpackage.bi0
    default Set c() {
        return m().c();
    }

    @Override // defpackage.bi0
    default Object d(bi0$a bi0_a) {
        return m().d(bi0_a);
    }

    @Override // defpackage.bi0
    default boolean e(bi0$a bi0_a) {
        return m().e(bi0_a);
    }

    @Override // defpackage.bi0
    default bi0$c f(bi0$a bi0_a) {
        return m().f(bi0_a);
    }

    @Override // defpackage.bi0
    default Object g(bi0$a bi0_a, bi0$c bi0_c) {
        return m().g(bi0_a, bi0_c);
    }

    @Override // defpackage.bi0
    default void h(String str, bi0$b bi0_b) {
        m().h(str, bi0_b);
    }

    bi0 m();
}
