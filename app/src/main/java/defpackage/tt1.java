package defpackage;

import android.util.Log;
import androidx.lifecycle.w;
import androidx.lifecycle.w$c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tt1 extends hb5 {
    public static final w$c r = new tt1$a();
    public final boolean n;
    public final HashMap k = new HashMap();
    public final HashMap l = new HashMap();
    public final HashMap m = new HashMap();
    public boolean o = false;
    public boolean p = false;
    public boolean q = false;

    public tt1(boolean z) {
        this.n = z;
    }

    public static tt1 g(nb5 nb5Var) {
        return (tt1) new w(nb5Var, r).b(tt1.class);
    }

    public void a(ws1 ws1Var) {
        if (this.q) {
            if (qt1.G0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.k.containsKey(ws1Var.f)) {
                return;
            }
            this.k.put(ws1Var.f, ws1Var);
            if (qt1.G0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + ws1Var);
            }
        }
    }

    public void b(ws1 ws1Var, boolean z) {
        if (qt1.G0(3)) {
            Objects.toString(ws1Var);
        }
        d(ws1Var.f, z);
    }

    public void c(String str, boolean z) {
        qt1.G0(3);
        d(str, z);
    }

    public final void d(String str, boolean z) {
        tt1 tt1Var = (tt1) this.l.get(str);
        if (tt1Var != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(tt1Var.l.keySet());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    tt1Var.c((String) obj, true);
                }
            }
            tt1Var.onCleared();
            this.l.remove(str);
        }
        nb5 nb5Var = (nb5) this.m.get(str);
        if (nb5Var != null) {
            nb5Var.a();
            this.m.remove(str);
        }
    }

    public ws1 e(String str) {
        return (ws1) this.k.get(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && tt1.class == obj.getClass()) {
            tt1 tt1Var = (tt1) obj;
            if (this.k.equals(tt1Var.k) && this.l.equals(tt1Var.l) && this.m.equals(tt1Var.m)) {
                return true;
            }
        }
        return false;
    }

    public tt1 f(ws1 ws1Var) {
        tt1 tt1Var = (tt1) this.l.get(ws1Var.f);
        if (tt1Var != null) {
            return tt1Var;
        }
        tt1 tt1Var2 = new tt1(this.n);
        this.l.put(ws1Var.f, tt1Var2);
        return tt1Var2;
    }

    public Collection h() {
        return new ArrayList(this.k.values());
    }

    public int hashCode() {
        return (((this.k.hashCode() * 31) + this.l.hashCode()) * 31) + this.m.hashCode();
    }

    public nb5 i(ws1 ws1Var) {
        nb5 nb5Var = (nb5) this.m.get(ws1Var.f);
        if (nb5Var != null) {
            return nb5Var;
        }
        nb5 nb5Var2 = new nb5();
        this.m.put(ws1Var.f, nb5Var2);
        return nb5Var2;
    }

    public boolean j() {
        return this.o;
    }

    public void k(ws1 ws1Var) {
        if (this.q) {
            if (qt1.G0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.k.remove(ws1Var.f) == null || !qt1.G0(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + ws1Var);
        }
    }

    public void l(boolean z) {
        this.q = z;
    }

    public boolean m(ws1 ws1Var) {
        if (this.k.containsKey(ws1Var.f)) {
            return this.n ? this.o : !this.p;
        }
        return true;
    }

    @Override // defpackage.hb5
    public void onCleared() {
        if (qt1.G0(3)) {
            toString();
        }
        this.o = true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.k.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.l.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.m.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
