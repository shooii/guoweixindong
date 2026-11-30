package defpackage;

import androidx.lifecycle.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class r50 {
    public static final r50$a l = new r50$a(null);
    public final Executor a;
    public final Object b;
    public r40 c;
    public y50 d;
    public gi3 e;
    public final r50$b f;
    public volatile List g;
    public final AtomicBoolean h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;
    public final Map k;

    public r50(Executor executor) {
        executor.getClass();
        this.a = executor;
        this.b = new Object();
        this.f = new r50$b(this);
        this.g = hf0.k();
        this.h = new AtomicBoolean(false);
        this.i = new CopyOnWriteArrayList();
        this.j = new CopyOnWriteArrayList();
        this.k = new LinkedHashMap();
    }

    public static void a(r50 r50Var, String str, d60 d60Var) {
        if (!r50Var.h.get()) {
            wn2.a("CameraPresencePrvdr", "Ignore camera state change handling since already stop monitoring");
            return;
        }
        if ((d60Var != null ? d60Var.c() : null) == null) {
            if ((d60Var != null ? d60Var.d() : null) != d60$c.CLOSED) {
                return;
            }
        }
        StringBuilder sb = new StringBuilder("Camera ");
        sb.append(str);
        sb.append(" state changed to ");
        sb.append(d60Var.d());
        sb.append(" with error: ");
        d60$b d60_bC = d60Var.c();
        sb.append(d60_bC != null ? Integer.valueOf(d60_bC.d()) : null);
        sb.append(". Triggering refresh.");
        wn2.l("CameraPresencePrvdr", sb.toString());
        gi3 gi3Var = r50Var.e;
        if (gi3Var != null) {
            gi3Var.a();
        }
    }

    public static void b(List list, aj3 aj3Var, String str) {
        Object next;
        l lVarC;
        try {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!nc2.a(((w40) next).g(), str));
            w40 w40Var = (w40) next;
            if (w40Var == null || (lVarC = w40Var.c()) == null) {
                return;
            }
            lVarC.m(aj3Var);
        } catch (IllegalArgumentException unused) {
        }
    }

    public static void c(w40 w40Var, aj3 aj3Var) {
        w40Var.c().i(aj3Var);
    }

    public static void d(b50 b50Var, aj3 aj3Var) {
        b50Var.l().c().m(aj3Var);
    }

    public static final /* synthetic */ r40 e(r50 r50Var) {
        return r50Var.c;
    }

    public static final /* synthetic */ gi3 f(r50 r50Var) {
        return r50Var.e;
    }

    public static final /* synthetic */ AtomicBoolean g(r50 r50Var) {
        return r50Var.h;
    }

    public static final /* synthetic */ void h(r50 r50Var, List list) {
        r50Var.o(list);
    }

    public final void i(ha2 ha2Var) {
        ha2Var.getClass();
        this.i.add(ha2Var);
    }

    public final void j() {
        synchronized (this.b) {
            if (this.k.isEmpty()) {
                return;
            }
            Map mapP = lr2.p(this.k);
            this.k.clear();
            y55 y55Var = y55.a;
            y50 y50Var = this.d;
            if (y50Var != null) {
                LinkedHashSet linkedHashSetM = y50Var.m();
                linkedHashSetM.getClass();
                ArrayList arrayList = new ArrayList(if0.u(linkedHashSetM, 10));
                Iterator it = linkedHashSetM.iterator();
                while (it.hasNext()) {
                    arrayList.add(((b50) it.next()).l());
                }
                wn2.a("CameraPresencePrvdr", "Clearing all " + mapP.size() + " state observers.");
                ArrayList arrayList2 = new ArrayList(mapP.size());
                for (Map$Entry map$Entry : mapP.entrySet()) {
                    b70.c().execute(new q50(arrayList, (aj3) map$Entry.getValue(), (String) map$Entry.getKey()));
                    arrayList2.add(y55.a);
                }
            }
        }
    }

    public final void k(String str) {
        y50 y50Var = this.d;
        if (y50Var == null) {
            return;
        }
        try {
            b50 b50VarL = y50Var.l(str);
            b50VarL.getClass();
            w40 w40VarL = b50VarL.l();
            w40VarL.getClass();
            q(w40VarL);
        } catch (IllegalArgumentException unused) {
            wn2.l("CameraPresencePrvdr", "CameraInternal not found for " + str + ". Cannot setup state observer.");
        }
    }

    public final void l(Set set) {
        Iterator it = this.j.iterator();
        if (it.hasNext()) {
            ch5.a(it.next());
            throw null;
        }
    }

    public final void m(Set set) {
        Iterator it = this.j.iterator();
        if (it.hasNext()) {
            ch5.a(it.next());
            throw null;
        }
    }

    public final void n(Set set, Set set2) {
        if (!set.isEmpty()) {
            wn2.e("CameraPresencePrvdr", "Notifying " + set.size() + " cameras added.");
            l(set);
        }
        if (set2.isEmpty()) {
            return;
        }
        wn2.e("CameraPresencePrvdr", "Notifying " + set2.size() + " cameras removed.");
        m(set2);
    }

    public final void o(List list) {
        List listJ0 = pf0.j0(this.g);
        if (nc2.a(list, listJ0)) {
            return;
        }
        List list2 = listJ0;
        Set setN0 = pf0.n0(list2);
        List list3 = list;
        Set setN1 = pf0.n0(list3);
        Set setG = vf4.g(setN1, setN0);
        Set setG2 = vf4.g(setN0, setN1);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(if0.u(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList2.add(((u40) it.next()).c());
        }
        try {
            Iterator it2 = setG2.iterator();
            while (it2.hasNext()) {
                p(((u40) it2.next()).c());
            }
            y50 y50Var = this.d;
            if (y50Var != null) {
                wn2.a("CameraPresencePrvdr", "Updating CameraRepository...");
                y50Var.f(arrayList2);
                arrayList.add(y50Var);
                wn2.a("CameraPresencePrvdr", "CameraRepository updated successfully.");
            }
            if (!this.i.isEmpty()) {
                wn2.a("CameraPresencePrvdr", "Updating " + this.i.size() + " dependent listeners...");
                for (ha2 ha2Var : this.i) {
                    ha2Var.f(arrayList2);
                    arrayList.add(ha2Var);
                }
            }
            this.g = list;
            Iterator it3 = setG.iterator();
            while (it3.hasNext()) {
                k(((u40) it3.next()).c());
            }
            n(setG, setG2);
        } catch (Exception e) {
            wn2.d("CameraPresencePrvdr", "A core module failed to update. Rolling back changes.", e);
            ArrayList arrayList3 = new ArrayList(if0.u(list2, 10));
            Iterator it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList3.add(((u40) it4.next()).c());
            }
            for (ha2 ha2Var2 : nf0.J(arrayList)) {
                try {
                    ha2Var2.f(arrayList3);
                } catch (Exception e2) {
                    wn2.d("CameraPresencePrvdr", "Failed to rollback listener: " + ha2Var2, e2);
                }
            }
            Iterator it5 = setG2.iterator();
            while (it5.hasNext()) {
                k(((u40) it5.next()).c());
            }
            Iterator it6 = setG.iterator();
            while (it6.hasNext()) {
                p(((u40) it6.next()).c());
            }
        }
    }

    public final void p(String str) {
        synchronized (this.b) {
            aj3 aj3Var = (aj3) this.k.remove(str);
            y50 y50Var = this.d;
            if (aj3Var != null && y50Var != null) {
                try {
                    b50 b50VarL = y50Var.l(str);
                    b50VarL.getClass();
                    b70.c().execute(new n50(b50VarL, aj3Var));
                    wn2.a("CameraPresencePrvdr", "Removed state observer for: " + str);
                } catch (IllegalArgumentException unused) {
                }
            }
            y55 y55Var = y55.a;
        }
    }

    public final void q(w40 w40Var) {
        String strG = w40Var.g();
        strG.getClass();
        if (this.h.get()) {
            synchronized (this.b) {
                if (this.k.containsKey(strG)) {
                    return;
                }
                o50 o50Var = new o50(this, strG);
                b70.c().execute(new p50(w40Var, o50Var));
                this.k.put(strG, o50Var);
                wn2.a("CameraPresencePrvdr", "Registered state observer for camera: " + strG);
                y55 y55Var = y55.a;
            }
        }
    }

    public final void r() {
        if (!this.h.getAndSet(false)) {
            wn2.a("CameraPresencePrvdr", "Shutdown called when not monitoring. Ignoring.");
            return;
        }
        wn2.e("CameraPresencePrvdr", "Shutting down CameraPresenceProvider monitoring.");
        gi3 gi3Var = this.e;
        if (gi3Var != null) {
            gi3Var.b(this.f);
        }
        j();
        this.i.clear();
        this.j.clear();
        this.g = hf0.k();
        this.c = null;
        this.d = null;
    }

    public final void s(r40 r40Var, y50 y50Var) {
        r40Var.getClass();
        y50Var.getClass();
        if (this.h.compareAndSet(false, true)) {
            wn2.e("CameraPresencePrvdr", "Starting CameraPresenceProvider monitoring.");
            Set<String> setD = r40Var.d();
            setD.getClass();
            ArrayList arrayList = new ArrayList(if0.u(setD, 10));
            for (String str : setD) {
                u40$a u40_a = u40.c;
                str.getClass();
                arrayList.add(u40$a.d(u40_a, str, null, null, 6, null));
            }
            this.g = arrayList;
            this.c = r40Var;
            this.d = y50Var;
            gi3 gi3VarC = r40Var.c();
            this.e = gi3VarC;
            if (gi3VarC != null) {
                gi3VarC.c(this.a, this.f);
            }
        }
    }
}
