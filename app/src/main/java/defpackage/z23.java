package defpackage;

import android.content.Context;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class z23 implements u25 {
    public final Collection b;

    public z23(u25... u25VarArr) {
        if (u25VarArr.length != 0) {
            this.b = Arrays.asList(u25VarArr);
        } else {
            xm5.a("MultiTransformation must contain at least one Transformation");
            throw null;
        }
    }

    @Override // defpackage.u25
    public u64 a(Context context, u64 u64Var, int i, int i2) {
        Iterator it = this.b.iterator();
        u64 u64Var2 = u64Var;
        while (it.hasNext()) {
            u64 u64VarA = ((u25) it.next()).a(context, u64Var2, i, i2);
            if (u64Var2 != null && !u64Var2.equals(u64Var) && !u64Var2.equals(u64VarA)) {
                u64Var2.n();
            }
            u64Var2 = u64VarA;
        }
        return u64Var2;
    }

    @Override // defpackage.fi2
    public void b(MessageDigest messageDigest) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((u25) it.next()).b(messageDigest);
        }
    }

    @Override // defpackage.fi2
    public boolean equals(Object obj) {
        if (obj instanceof z23) {
            return this.b.equals(((z23) obj).b);
        }
        return false;
    }

    @Override // defpackage.fi2
    public int hashCode() {
        return this.b.hashCode();
    }
}
