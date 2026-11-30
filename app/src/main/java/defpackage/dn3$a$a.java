package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class dn3$a$a extends v0 {
    public final Iterator c;
    public final /* synthetic */ dn3$a d;

    public dn3$a$a(dn3$a dn3_a) {
        this.d = dn3_a;
        this.c = (Iterator) fw3.n(dn3_a.a.iterator());
    }

    @Override // defpackage.v0
    public Object a() {
        while (this.c.hasNext()) {
            dn3 dn3Var = (dn3) this.c.next();
            if (dn3Var.isPresent()) {
                return dn3Var.get();
            }
        }
        return b();
    }
}
