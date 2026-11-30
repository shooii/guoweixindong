package defpackage;

import android.util.Pair;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i62$d implements j62 {
    public final v40 a;

    public i62$d(v40 v40Var) {
        this.a = v40Var;
    }

    public final Set a() {
        v40 v40Var = this.a;
        HashSet hashSet = null;
        if (!(v40Var instanceof k3)) {
            return null;
        }
        bi0 bi0VarA = ((k3) v40Var).a().j().a(k75$b.IMAGE_CAPTURE, 1);
        if (bi0VarA != null) {
            bi0$a bi0_a = y62.t;
            if (bi0VarA.e(bi0_a)) {
                hashSet = new HashSet();
                hashSet.add(0);
                Iterator it = ((List) bi0VarA.d(bi0_a)).iterator();
                while (it.hasNext()) {
                    if (((Integer) ((Pair) it.next()).first).intValue() == 4101) {
                        hashSet.add(1);
                        break;
                    }
                }
            }
        }
        return hashSet;
    }

    public final boolean b() {
        v40 v40Var = this.a;
        if (!(v40Var instanceof w40)) {
            return false;
        }
        w40 w40Var = (w40) v40Var;
        if (w40Var.q().contains(3)) {
            return w40Var.e().contains(32);
        }
        return false;
    }

    public final boolean c() {
        v40 v40Var = this.a;
        if (v40Var instanceof w40) {
            return ((w40) v40Var).e().contains(4101);
        }
        return false;
    }

    @Override // defpackage.j62
    public Set e() {
        Set setA = a();
        if (setA != null) {
            return setA;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(0);
        if (c()) {
            hashSet.add(1);
        }
        if (b()) {
            hashSet.add(2);
            hashSet.add(3);
        }
        return hashSet;
    }
}
