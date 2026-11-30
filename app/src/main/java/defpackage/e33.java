package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class e33 extends kl0 {
    public e33(Map map) {
        map.getClass();
        b().putAll(map);
    }

    @Override // defpackage.kl0
    public Object a(kl0$c kl0_c) {
        kl0_c.getClass();
        return b().get(kl0_c);
    }

    public final void c(kl0$c kl0_c, Object obj) {
        kl0_c.getClass();
        b().put(kl0_c, obj);
    }

    public e33() {
        this(null, 1, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e33(kl0 kl0Var) {
        this(kl0Var.b());
        kl0Var.getClass();
    }

    public /* synthetic */ e33(kl0 kl0Var, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? kl0$b.c : kl0Var);
    }
}
