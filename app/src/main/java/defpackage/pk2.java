package defpackage;

import androidx.lifecycle.g$b;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class pk2 {
    public static final Object f = new Object();
    public static pk2 g;
    public final Object a = new Object();
    public final Map b = new HashMap();
    public final Map c = new HashMap();
    public final ArrayDeque d = new ArrayDeque();
    public c40 e;

    public static pk2 c() {
        pk2 pk2Var;
        synchronized (f) {
            try {
                pk2Var = g;
                if (pk2Var == null) {
                    pk2Var = new pk2();
                    g = pk2Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return pk2Var;
    }

    public void a(kk2 kk2Var, lf4 lf4Var, c40 c40Var) {
        synchronized (this.a) {
            try {
                hw3.a(!lf4Var.j().isEmpty());
                this.e = c40Var;
                uk2 uk2VarT = kk2Var.t();
                pk2$b pk2_bE = e(uk2VarT);
                if (pk2_bE == null) {
                    return;
                }
                Set set = (Set) this.c.get(pk2_bE);
                c40 c40Var2 = this.e;
                if (c40Var2 == null || c40Var2.e() != 2) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        kk2 kk2Var2 = (kk2) hw3.g((kk2) this.b.get((pk2$a) it.next()));
                        if (!kk2Var2.equals(kk2Var) && !kk2Var2.u().isEmpty()) {
                            if (kk2Var2.w() || lf4Var.l()) {
                                throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner. Please unbind first.");
                            }
                            kk2Var2.y();
                        }
                    }
                }
                try {
                    kk2Var.r(lf4Var);
                    if (uk2VarT.getLifecycle().b().isAtLeast(g$b.STARTED)) {
                        j(uk2VarT);
                    }
                } catch (q60$a e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public kk2 b(uk2 uk2Var, q60 q60Var) {
        synchronized (this.a) {
            try {
                hw3.b(this.b.get(pk2$a.a(uk2Var, q60Var.I())) == null, "LifecycleCamera already exists for the given LifecycleOwner and set of cameras");
                kk2 kk2Var = new kk2(uk2Var, q60Var);
                if (q60Var.N().isEmpty()) {
                    kk2Var.x();
                }
                if (uk2Var.getLifecycle().b() == g$b.DESTROYED) {
                    return kk2Var;
                }
                h(kk2Var);
                return kk2Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public kk2 d(uk2 uk2Var, u40 u40Var) {
        kk2 kk2Var;
        synchronized (this.a) {
            kk2Var = (kk2) this.b.get(pk2$a.a(uk2Var, u40Var));
        }
        return kk2Var;
    }

    public final pk2$b e(uk2 uk2Var) {
        synchronized (this.a) {
            try {
                for (pk2$b pk2_b : this.c.keySet()) {
                    if (uk2Var.equals(pk2_b.a())) {
                        return pk2_b;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Collection f() {
        Collection collectionUnmodifiableCollection;
        synchronized (this.a) {
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.b.values());
        }
        return collectionUnmodifiableCollection;
    }

    public final boolean g(uk2 uk2Var) {
        synchronized (this.a) {
            try {
                pk2$b pk2_bE = e(uk2Var);
                if (pk2_bE == null) {
                    return false;
                }
                Iterator it = ((Set) this.c.get(pk2_bE)).iterator();
                while (it.hasNext()) {
                    if (!((kk2) hw3.g((kk2) this.b.get((pk2$a) it.next()))).u().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(kk2 kk2Var) {
        synchronized (this.a) {
            try {
                uk2 uk2VarT = kk2Var.t();
                pk2$a pk2_aA = pk2$a.a(uk2VarT, kk2Var.s().I());
                pk2$b pk2_bE = e(uk2VarT);
                Set hashSet = pk2_bE != null ? (Set) this.c.get(pk2_bE) : new HashSet();
                hashSet.add(pk2_aA);
                this.b.put(pk2_aA, kk2Var);
                if (pk2_bE == null) {
                    pk2$b pk2_b = new pk2$b(uk2VarT, this);
                    this.c.put(pk2_b, hashSet);
                    uk2VarT.getLifecycle().a(pk2_b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void i(Set set) {
        synchronized (this.a) {
            if (set == null) {
                try {
                    set = this.b.keySet();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (pk2$a pk2_a : set) {
                if (this.b.containsKey(pk2_a)) {
                    n((kk2) this.b.get(pk2_a));
                }
            }
        }
    }

    public void j(uk2 uk2Var) {
        synchronized (this.a) {
            try {
                if (g(uk2Var)) {
                    if (this.d.isEmpty()) {
                        this.d.push(uk2Var);
                    } else {
                        c40 c40Var = this.e;
                        if (c40Var == null || c40Var.e() != 2) {
                            uk2 uk2Var2 = (uk2) this.d.peek();
                            if (!uk2Var.equals(uk2Var2)) {
                                l(uk2Var2);
                                this.d.remove(uk2Var);
                                this.d.push(uk2Var);
                            }
                        }
                    }
                    p(uk2Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void k(uk2 uk2Var) {
        synchronized (this.a) {
            try {
                this.d.remove(uk2Var);
                l(uk2Var);
                if (!this.d.isEmpty()) {
                    p((uk2) this.d.peek());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l(uk2 uk2Var) {
        synchronized (this.a) {
            try {
                pk2$b pk2_bE = e(uk2Var);
                if (pk2_bE == null) {
                    return;
                }
                Iterator it = ((Set) this.c.get(pk2_bE)).iterator();
                while (it.hasNext()) {
                    ((kk2) hw3.g((kk2) this.b.get((pk2$a) it.next()))).x();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void m(Set set) {
        synchronized (this.a) {
            if (set == null) {
                try {
                    set = this.b.keySet();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                kk2 kk2Var = (kk2) this.b.get((pk2$a) it.next());
                if (kk2Var != null) {
                    kk2Var.y();
                    k(kk2Var.t());
                }
            }
        }
    }

    public final void n(kk2 kk2Var) {
        synchronized (this.a) {
            try {
                uk2 uk2VarT = kk2Var.t();
                pk2$a pk2_aA = pk2$a.a(uk2VarT, kk2Var.s().I());
                this.b.remove(pk2_aA);
                HashSet hashSet = new HashSet();
                for (pk2$b pk2_b : this.c.keySet()) {
                    if (uk2VarT.equals(pk2_b.a())) {
                        Set set = (Set) this.c.get(pk2_b);
                        set.remove(pk2_aA);
                        if (set.isEmpty()) {
                            hashSet.add(pk2_b.a());
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    o((uk2) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o(uk2 uk2Var) {
        synchronized (this.a) {
            try {
                pk2$b pk2_bE = e(uk2Var);
                if (pk2_bE == null) {
                    return;
                }
                k(uk2Var);
                Iterator it = ((Set) this.c.get(pk2_bE)).iterator();
                while (it.hasNext()) {
                    this.b.remove((pk2$a) it.next());
                }
                this.c.remove(pk2_bE);
                pk2_bE.a().getLifecycle().c(pk2_bE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void p(uk2 uk2Var) {
        synchronized (this.a) {
            try {
                Iterator it = ((Set) this.c.get(e(uk2Var))).iterator();
                while (it.hasNext()) {
                    kk2 kk2Var = (kk2) this.b.get((pk2$a) it.next());
                    if (!((kk2) hw3.g(kk2Var)).u().isEmpty()) {
                        kk2Var.z();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
