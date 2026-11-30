package defpackage;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface b50 extends r20, c75$c {
    default z30 a() {
        return g();
    }

    default v40 b() {
        return l();
    }

    gi3 c();

    a40 g();

    default u30 h() {
        return x30.a();
    }

    void j(Collection collection);

    void k(Collection collection);

    w40 l();

    default boolean m() {
        return b().i() == 0;
    }

    default boolean p() {
        return true;
    }

    yl2 release();

    default void o() {
    }

    default void d(u30 u30Var) {
    }

    default void i(boolean z) {
    }

    default void q(boolean z) {
    }
}
