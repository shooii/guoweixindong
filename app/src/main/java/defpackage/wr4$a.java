package defpackage;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wr4$a implements a64 {
    public final /* synthetic */ wr4 a;

    public wr4$a(wr4 wr4Var) {
        this.a = wr4Var;
    }

    @Override // defpackage.a64
    public Set a() {
        Set<wr4> setP1 = this.a.P1();
        HashSet hashSet = new HashSet(setP1.size());
        for (wr4 wr4Var : setP1) {
            if (wr4Var.S1() != null) {
                hashSet.add(wr4Var.S1());
            }
        }
        return hashSet;
    }

    public String toString() {
        return super.toString() + "{fragment=" + this.a + "}";
    }
}
