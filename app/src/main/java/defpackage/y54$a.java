package defpackage;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class y54$a implements a64 {
    public final /* synthetic */ y54 a;

    public y54$a(y54 y54Var) {
        this.a = y54Var;
    }

    @Override // defpackage.a64
    public Set a() {
        Set<y54> setB = this.a.b();
        HashSet hashSet = new HashSet(setB.size());
        for (y54 y54Var : setB) {
            if (y54Var.e() != null) {
                hashSet.add(y54Var.e());
            }
        }
        return hashSet;
    }

    public String toString() {
        return super.toString() + "{fragment=" + this.a + "}";
    }
}
