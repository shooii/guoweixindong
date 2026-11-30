package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class l91 {
    public static volatile l91 s;
    public static final n91 t = new n91();
    public static final Map u = new HashMap();
    public final Map a;
    public final Map b;
    public final Map c;
    public final ThreadLocal d;
    public final wq2 e;
    public final yv3 f;
    public final lm g;
    public final te h;
    public final rp4 i;
    public final ExecutorService j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final int q;
    public final un2 r;

    public l91(n91 n91Var) {
        this.d = new l91$a(this);
        this.r = n91Var.a();
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new ConcurrentHashMap();
        wq2 wq2VarB = n91Var.b();
        this.e = wq2VarB;
        this.f = wq2VarB != null ? wq2VarB.a(this) : null;
        this.g = new lm(this);
        this.h = new te(this);
        List list = n91Var.j;
        this.q = list != null ? list.size() : 0;
        this.i = new rp4(n91Var.j, n91Var.h, n91Var.g);
        this.l = n91Var.a;
        this.m = n91Var.b;
        this.n = n91Var.c;
        this.o = n91Var.d;
        this.k = n91Var.e;
        this.p = n91Var.f;
        this.j = n91Var.i;
    }

    public static void a(List list, Class[] clsArr) {
        for (Class cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                a(list, cls.getInterfaces());
            }
        }
    }

    public static l91 c() {
        l91 l91Var;
        l91 l91Var2 = s;
        if (l91Var2 != null) {
            return l91Var2;
        }
        synchronized (l91.class) {
            try {
                l91Var = s;
                if (l91Var == null) {
                    l91Var = new l91();
                    s = l91Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return l91Var;
    }

    public static List j(Class cls) {
        List arrayList;
        Map map = u;
        synchronized (map) {
            try {
                arrayList = (List) map.get(cls);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    for (Class superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                        arrayList.add(superclass);
                        a(arrayList, superclass.getInterfaces());
                    }
                    u.put(cls, arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public final void b(sp4 sp4Var, Object obj) {
        if (obj != null) {
            o(sp4Var, obj, i());
        }
    }

    public ExecutorService d() {
        return this.j;
    }

    public un2 e() {
        return this.r;
    }

    public final void f(sp4 sp4Var, Object obj, Throwable th) {
        if (!(obj instanceof op4)) {
            if (this.k) {
                throw new o91("Invoking subscriber failed", th);
            }
            if (this.l) {
                this.r.a(Level.SEVERE, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + sp4Var.a.getClass(), th);
            }
            if (this.n) {
                k(new op4(this, th, obj, sp4Var.a));
                return;
            }
            return;
        }
        if (this.l) {
            un2 un2Var = this.r;
            Level level = Level.SEVERE;
            un2Var.a(level, "SubscriberExceptionEvent subscriber " + sp4Var.a.getClass() + " threw an exception", th);
            op4 op4Var = (op4) obj;
            this.r.a(level, "Initial event " + op4Var.c + " caused exception in " + op4Var.d, op4Var.b);
        }
    }

    public void g(hq3 hq3Var) {
        Object obj = hq3Var.a;
        sp4 sp4Var = hq3Var.b;
        hq3.b(hq3Var);
        if (sp4Var.c) {
            h(sp4Var, obj);
        }
    }

    public void h(sp4 sp4Var, Object obj) {
        try {
            sp4Var.b.a.invoke(sp4Var.a, obj);
        } catch (IllegalAccessException e) {
            wk0.a("Unexpected exception", e);
        } catch (InvocationTargetException e2) {
            f(sp4Var, obj, e2.getCause());
        }
    }

    public final boolean i() {
        wq2 wq2Var = this.e;
        return wq2Var == null || wq2Var.b();
    }

    public void k(Object obj) {
        l91$c l91_c = (l91$c) this.d.get();
        List list = l91_c.a;
        list.add(obj);
        if (l91_c.b) {
            return;
        }
        l91_c.c = i();
        l91_c.b = true;
        if (l91_c.f) {
            throw new o91("Internal error. Abort state was not reset");
        }
        while (!list.isEmpty()) {
            try {
                l(list.remove(0), l91_c);
            } catch (Throwable th) {
                l91_c.b = false;
                l91_c.c = false;
                throw th;
            }
        }
        l91_c.b = false;
        l91_c.c = false;
    }

    public final void l(Object obj, l91$c l91_c) {
        boolean zM;
        Class<?> cls = obj.getClass();
        if (this.p) {
            List listJ = j(cls);
            int size = listJ.size();
            zM = false;
            for (int i = 0; i < size; i++) {
                zM |= m(obj, l91_c, (Class) listJ.get(i));
            }
        } else {
            zM = m(obj, l91_c, cls);
        }
        if (zM) {
            return;
        }
        if (this.m) {
            this.r.b(Level.FINE, "No subscribers registered for event " + cls);
        }
        if (!this.o || cls == y43.class || cls == op4.class) {
            return;
        }
        k(new y43(this, obj));
    }

    public final boolean m(Object obj, l91$c l91_c, Class cls) {
        CopyOnWriteArrayList<sp4> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) this.a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (sp4 sp4Var : copyOnWriteArrayList) {
            l91_c.e = obj;
            l91_c.d = sp4Var;
            try {
                o(sp4Var, obj, l91_c.c);
                boolean z = l91_c.f;
                l91_c.e = null;
                l91_c.d = null;
                l91_c.f = false;
                if (z) {
                    return true;
                }
            } catch (Throwable th) {
                l91_c.e = null;
                l91_c.d = null;
                l91_c.f = false;
                throw th;
            }
        }
        return true;
    }

    public void n(Object obj) {
        synchronized (this.c) {
            this.c.put(obj.getClass(), obj);
        }
        k(obj);
    }

    public final void o(sp4 sp4Var, Object obj, boolean z) {
        int i = l91$b.a[sp4Var.b.b.ordinal()];
        if (i == 1) {
            h(sp4Var, obj);
            return;
        }
        if (i == 2) {
            if (z) {
                h(sp4Var, obj);
                return;
            } else {
                this.f.a(sp4Var, obj);
                return;
            }
        }
        if (i == 3) {
            yv3 yv3Var = this.f;
            if (yv3Var != null) {
                yv3Var.a(sp4Var, obj);
                return;
            } else {
                h(sp4Var, obj);
                return;
            }
        }
        if (i != 4) {
            if (i == 5) {
                this.h.a(sp4Var, obj);
                return;
            } else {
                ik5.a("Unknown thread mode: ", sp4Var.b.b);
                return;
            }
        }
        if (z) {
            this.g.a(sp4Var, obj);
        } else {
            h(sp4Var, obj);
        }
    }

    public void p(Object obj) {
        if (l9.c() && !l9.a()) {
            tl5.a("It looks like you are using EventBus on Android, make sure to add the \"eventbus\" Android library to your dependencies.");
            return;
        }
        List listA = this.i.a(obj.getClass());
        synchronized (this) {
            try {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    q(obj, (qp4) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void q(Object obj, qp4 qp4Var) {
        Class cls = qp4Var.c;
        sp4 sp4Var = new sp4(obj, qp4Var);
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.a.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            this.a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(sp4Var)) {
            throw new o91("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i = 0; i <= size; i++) {
            if (i == size || qp4Var.d > ((sp4) copyOnWriteArrayList.get(i)).b.d) {
                copyOnWriteArrayList.add(i, sp4Var);
                break;
            }
        }
        List arrayList = (List) this.b.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.b.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (qp4Var.e) {
            boolean z = this.p;
            Map map = this.c;
            if (!z) {
                b(sp4Var, map.get(cls));
                return;
            }
            for (Map$Entry map$Entry : map.entrySet()) {
                if (cls.isAssignableFrom((Class) map$Entry.getKey())) {
                    b(sp4Var, map$Entry.getValue());
                }
            }
        }
    }

    public synchronized void r(Object obj) {
        try {
            List list = (List) this.b.get(obj);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    s(obj, (Class) it.next());
                }
                this.b.remove(obj);
            } else {
                this.r.b(Level.WARNING, "Subscriber to unregister was not registered before: " + obj.getClass());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void s(Object obj, Class cls) {
        List list = (List) this.a.get(cls);
        if (list != null) {
            int size = list.size();
            int i = 0;
            while (i < size) {
                sp4 sp4Var = (sp4) list.get(i);
                if (sp4Var.a == obj) {
                    sp4Var.c = false;
                    list.remove(i);
                    i--;
                    size--;
                }
                i++;
            }
        }
    }

    public String toString() {
        return "EventBus[indexCount=" + this.q + ", eventInheritance=" + this.p + "]";
    }

    public l91() {
        this(t);
    }
}
