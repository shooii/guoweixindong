package defpackage;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ph0 extends p0 implements kh0 {
    public static final gz3 g = oh0.a();
    public final Map a;
    public final Map b;
    public final Map c;
    public final List d;
    public final m91 e;
    public final AtomicReference f;

    public ph0(Executor executor, Iterable iterable, Collection collection) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.f = new AtomicReference();
        m91 m91Var = new m91(executor);
        this.e = m91Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(qg0.l(m91Var, m91.class, np4.class, oz3.class));
        arrayList.add(qg0.l(this, kh0.class, new Class[0]));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            qg0 qg0Var = (qg0) it.next();
            if (qg0Var != null) {
                arrayList.add(qg0Var);
            }
        }
        this.d = h(iterable);
        e(arrayList);
    }

    public static ph0$b d(Executor executor) {
        return new ph0$b(executor);
    }

    public static List h(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static /* synthetic */ Object i(ph0 ph0Var, qg0 qg0Var) {
        return qg0Var.d().a(new s74(qg0Var, ph0Var));
    }

    public static /* synthetic */ void j(in3 in3Var, gz3 gz3Var) {
        in3Var.d(gz3Var);
    }

    public static /* synthetic */ void k(tj2 tj2Var, gz3 gz3Var) {
        tj2Var.a(gz3Var);
    }

    @Override // defpackage.eh0
    public synchronized gz3 a(Class cls) {
        tj2 tj2Var = (tj2) this.c.get(cls);
        if (tj2Var != null) {
            return tj2Var;
        }
        return g;
    }

    @Override // defpackage.p0, defpackage.eh0
    public /* bridge */ /* synthetic */ Set b(Class cls) {
        return super.b(cls);
    }

    @Override // defpackage.eh0
    public synchronized gz3 c(Class cls) {
        gw3.c(cls, "Null interface requested.");
        return (gz3) this.b.get(cls);
    }

    public final void e(List list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((gz3) it.next()).get();
                    if (componentRegistrar != null) {
                        list.addAll(componentRegistrar.a());
                        it.remove();
                    }
                } catch (tc2 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            if (this.a.isEmpty()) {
                vm0.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.a.keySet());
                arrayList2.addAll(list);
                vm0.a(arrayList2);
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                qg0 qg0Var = (qg0) it2.next();
                this.a.put(qg0Var, new kj2(lh0.a(this, qg0Var)));
            }
            arrayList.addAll(n(list));
            arrayList.addAll(o());
            m();
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        l();
    }

    public final void f(Map map, boolean z) {
        for (Map$Entry map$Entry : map.entrySet()) {
            qg0 qg0Var = (qg0) map$Entry.getKey();
            gz3 gz3Var = (gz3) map$Entry.getValue();
            if (qg0Var.h() || (qg0Var.i() && z)) {
                gz3Var.get();
            }
        }
        this.e.a();
    }

    public void g(boolean z) {
        HashMap map;
        if (gx3.a(this.f, (Object) null, Boolean.valueOf(z))) {
            synchronized (this) {
                map = new HashMap(this.a);
            }
            f(map, z);
        }
    }

    @Override // defpackage.p0, defpackage.eh0
    public /* bridge */ /* synthetic */ Object get(Class cls) {
        return super.get(cls);
    }

    public final void l() {
        Boolean bool = (Boolean) this.f.get();
        if (bool != null) {
            f(this.a, bool.booleanValue());
        }
    }

    public final void m() {
        for (qg0 qg0Var : this.a.keySet()) {
            for (lx0 lx0Var : qg0Var.c()) {
                if (lx0Var.f() && !this.c.containsKey(lx0Var.b())) {
                    this.c.put(lx0Var.b(), tj2.b(Collections.EMPTY_SET));
                } else if (this.b.containsKey(lx0Var.b())) {
                    continue;
                } else {
                    if (lx0Var.e()) {
                        throw new wz2(String.format("Unsatisfied dependency for component %s: %s", qg0Var, lx0Var.b()));
                    }
                    if (!lx0Var.f()) {
                        this.b.put(lx0Var.b(), in3.a());
                    }
                }
            }
        }
    }

    public final List n(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qg0 qg0Var = (qg0) it.next();
            if (qg0Var.j()) {
                gz3 gz3Var = (gz3) this.a.get(qg0Var);
                for (Class cls : qg0Var.e()) {
                    boolean zContainsKey = this.b.containsKey(cls);
                    Map map = this.b;
                    if (zContainsKey) {
                        arrayList.add(mh0.a((in3) ((gz3) map.get(cls)), gz3Var));
                    } else {
                        map.put(cls, gz3Var);
                    }
                }
            }
        }
        return arrayList;
    }

    public final List o() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map$Entry map$Entry : this.a.entrySet()) {
            qg0 qg0Var = (qg0) map$Entry.getKey();
            if (!qg0Var.j()) {
                gz3 gz3Var = (gz3) map$Entry.getValue();
                for (Class cls : qg0Var.e()) {
                    if (!map.containsKey(cls)) {
                        map.put(cls, new HashSet());
                    }
                    ((Set) map.get(cls)).add(gz3Var);
                }
            }
        }
        for (Map$Entry map$Entry2 : map.entrySet()) {
            boolean zContainsKey = this.c.containsKey(map$Entry2.getKey());
            Map map2 = this.c;
            if (zContainsKey) {
                tj2 tj2Var = (tj2) map2.get(map$Entry2.getKey());
                Iterator it = ((Set) map$Entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(nh0.a(tj2Var, (gz3) it.next()));
                }
            } else {
                map2.put((Class) map$Entry2.getKey(), tj2.b((Collection) map$Entry2.getValue()));
            }
        }
        return arrayList;
    }

    public /* synthetic */ ph0(Executor executor, Iterable iterable, Collection collection, ph0$a ph0_a) {
        this(executor, iterable, collection);
    }
}
