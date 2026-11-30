package cn.jiguang.ab;

import android.content.Context;
import cn.jiguang.av.x;
import cn.jiguang.internal.JConstants;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i implements Callable<l> {
    private LinkedHashSet<g> a = new LinkedHashSet<>();
    private k b;

    public i(k kVar) {
        this.b = kVar;
    }

    private void a(p pVar, f fVar) {
        LinkedHashSet<g> linkedHashSetA = g.a(cn.jiguang.aa.a.a());
        linkedHashSetA.removeAll(this.a);
        boolean zE = cn.jiguang.av.b.e(this.b.a);
        List listA = x.a(linkedHashSetA);
        if (zE) {
            listA = x.a((List<g>) listA);
        }
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            if (a((g) it.next(), pVar, fVar)) {
                return;
            }
        }
        g gVarA = g.a((String) cn.jiguang.e.b.a(this.b.a, cn.jiguang.e.a.b(!zE)));
        StringBuilder sb = new StringBuilder("main sis: last good sis ");
        sb.append(zE ? "v6" : "v4");
        sb.append(" address=");
        sb.append(gVarA);
        cn.jiguang.w.f.c("Sis", sb.toString());
        if (a(gVarA, pVar, fVar)) {
            return;
        }
        g gVarA2 = g.a((String) cn.jiguang.e.b.a(this.b.a, cn.jiguang.e.a.b(zE)));
        StringBuilder sb2 = new StringBuilder("main sis: last good sis ");
        sb2.append(zE ? "v4" : "v6");
        sb2.append(" address=");
        sb2.append(gVarA2);
        cn.jiguang.w.f.c("Sis", sb2.toString());
        a(gVarA2, pVar, fVar);
    }

    private void b(p pVar, f fVar) {
        LinkedHashSet<g> linkedHashSetA = a(this.b.a);
        linkedHashSetA.removeAll(this.a);
        LinkedList linkedListA = x.a(linkedHashSetA);
        cn.jiguang.w.f.c("Sis", "main sis: default sis" + linkedListA);
        Iterator it = linkedListA.iterator();
        while (it.hasNext()) {
            if (a((g) it.next(), pVar, fVar)) {
                return;
            }
        }
        LinkedHashSet<g> linkedHashSetA2 = cn.jiguang.ac.l.a().a(cn.jiguang.aa.a.c(), 10000L);
        linkedListA.clear();
        if (linkedHashSetA2 != null) {
            linkedHashSetA2.removeAll(this.a);
            linkedListA = x.a(linkedHashSetA2);
        }
        cn.jiguang.w.f.c("Sis", "main sis: sis srv" + linkedListA);
        Iterator it2 = linkedListA.iterator();
        while (it2.hasNext() && !a((g) it2.next(), pVar, fVar)) {
        }
    }

    @Override // java.util.concurrent.Callable
    public /* synthetic */ l call() {
        return a();
    }

    private LinkedHashSet<g> a(Context context) {
        LinkedHashSet<g> linkedHashSetC = g.c((String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aG()));
        return (linkedHashSetC == null || linkedHashSetC.isEmpty()) ? g.a(cn.jiguang.aa.a.b()) : linkedHashSetC;
    }

    public l a() {
        f fVar = new f();
        p pVar = new p(5, 2000, null, "ss");
        a(pVar, fVar);
        cn.jiguang.w.f.c("Sis", "main sis: after host and last good, wait Result");
        Object objA = pVar.a(JConstants.MIN);
        if (objA instanceof l) {
            return (l) objA;
        }
        b(pVar, fVar);
        cn.jiguang.w.f.c("Sis", "main sis: after default and srv, wait Result");
        Object objA2 = pVar.a(JConstants.MIN);
        pVar.a(false);
        if (objA2 instanceof l) {
            return (l) objA2;
        }
        return null;
    }

    private boolean a(g gVar, p pVar, f fVar) {
        if (pVar.a()) {
            return true;
        }
        if (gVar != null && gVar.a() && !this.a.contains(gVar)) {
            cn.jiguang.ae.b bVarA = cn.jiguang.ae.b.a();
            k kVar = this.b;
            InetAddress[] inetAddressArrB = bVarA.b(kVar.a, gVar.a, 3000L, kVar.a());
            if (inetAddressArrB != null && inetAddressArrB.length != 0) {
                for (InetAddress inetAddress : x.a(this.b.a, (LinkedList<InetAddress>) x.a((Collection) Arrays.asList(inetAddressArrB)))) {
                    if (pVar.a()) {
                        return true;
                    }
                    g gVar2 = new g(inetAddress, gVar.b);
                    if (!this.a.contains(gVar2) && fVar.a(gVar2)) {
                        this.a.add(gVar2);
                        pVar.a((Callable<?>) new o(this.b, pVar, fVar));
                        break;
                    }
                }
                this.a.add(gVar);
            }
        }
        return false;
    }
}
