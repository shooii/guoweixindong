package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class xd6 implements re6 {
    public final re6[] a;

    public xd6(re6... re6VarArr) {
        this.a = re6VarArr;
    }

    @Override // defpackage.re6
    public final oe6 a(Class cls) {
        for (int i = 0; i < 2; i++) {
            re6 re6Var = this.a[i];
            if (re6Var.b(cls)) {
                return re6Var.a(cls);
            }
        }
        zu.a("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.re6
    public final boolean b(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
