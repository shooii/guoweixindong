package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface a40 extends z30 {
    public static final a40 a = new a40$b();

    void a(mf4$b mf4_b);

    void c();

    void d(bi0 bi0Var);

    yl2 e(List list, int i, int i2);

    void h(int i);

    bi0 k();

    default yl2 l(int i, int i2) {
        return vw1.p(new a40$a(this));
    }

    void o();

    default a40 b() {
        return this;
    }

    default void i(i62$i i62_i) {
    }
}
