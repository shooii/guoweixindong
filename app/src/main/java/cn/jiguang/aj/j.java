package cn.jiguang.aj;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
final class j {
    private final k a;

    public j(k kVar) {
        this.a = kVar;
    }

    private cn.jiguang.ak.d a(Throwable th, cn.jiguang.ak.c cVar, Thread thread, boolean z) {
        Package r0 = th.getClass().getPackage();
        String name = th.getClass().getName();
        cn.jiguang.ak.d dVar = new cn.jiguang.ak.d();
        String message = th.getMessage();
        if (r0 != null) {
            name = name.replace(r0.getName() + ".", "");
        }
        String name2 = r0 != null ? r0.getName() : null;
        List<cn.jiguang.ak.f> listA = this.a.a(th.getStackTrace());
        if (listA != null && !listA.isEmpty()) {
            if (!a(thread) && !a(listA)) {
                return null;
            }
            cn.jiguang.ak.g gVar = new cn.jiguang.ak.g(listA);
            if (z) {
                gVar.a(Boolean.TRUE);
            }
            dVar.a(gVar);
        }
        if (thread != null) {
            dVar.a(Long.valueOf(thread.getId()));
        }
        dVar.a(name);
        dVar.a(cVar);
        dVar.c(name2);
        dVar.b(message);
        return dVar;
    }

    public Deque<cn.jiguang.ak.d> b(Throwable th) {
        Thread threadCurrentThread;
        boolean zD;
        cn.jiguang.ak.c cVar;
        ArrayDeque arrayDeque = new ArrayDeque();
        HashSet hashSet = new HashSet();
        while (th != null && hashSet.add(th)) {
            if (th instanceof c) {
                c cVar2 = (c) th;
                cn.jiguang.ak.c cVarA = cVar2.a();
                Throwable thB = cVar2.b();
                threadCurrentThread = cVar2.c();
                zD = cVar2.d();
                th = thB;
                cVar = cVarA;
            } else {
                threadCurrentThread = Thread.currentThread();
                zD = false;
                cVar = null;
            }
            cn.jiguang.ak.d dVarA = a(th, cVar, threadCurrentThread, zD);
            if (dVarA != null) {
                arrayDeque.addFirst(dVarA);
            }
            th = th.getCause();
        }
        return arrayDeque;
    }

    public List<cn.jiguang.ak.d> a(Throwable th) {
        return a(b(th));
    }

    private List<cn.jiguang.ak.d> a(Deque<cn.jiguang.ak.d> deque) {
        return new ArrayList(deque);
    }

    public boolean a(Thread thread) {
        if (thread.getName() != null) {
            return thread.getName().contains("jg");
        }
        return false;
    }

    public boolean a(List<cn.jiguang.ak.f> list) {
        Iterator<cn.jiguang.ak.f> it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z = z || it.next().h().booleanValue();
            if (z) {
                break;
            }
        }
        return z;
    }
}
