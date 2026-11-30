package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class qz3 {
    public final boolean a;

    public qz3(boolean z) {
        this.a = z;
    }

    public void a(z74[] z74VarArr) {
        if (!this.a || z74VarArr == null || z74VarArr.length < 3) {
            return;
        }
        z74 z74Var = z74VarArr[0];
        z74VarArr[0] = z74VarArr[2];
        z74VarArr[2] = z74Var;
    }
}
