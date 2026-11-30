package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e35$a$a extends d35 {
    public final /* synthetic */ nd a;
    public final /* synthetic */ e35$a b;

    public e35$a$a(e35$a e35_a, nd ndVar) {
        this.b = e35_a;
        this.a = ndVar;
    }

    @Override // defpackage.a35$f
    public void b(a35 a35Var) {
        ((ArrayList) this.a.get(this.b.b)).remove(a35Var);
        a35Var.O(this);
    }
}
