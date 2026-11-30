package defpackage;

import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class e35 {
    public static a35 a = new si();
    public static ThreadLocal b = new ThreadLocal();
    public static ArrayList c = new ArrayList();

    public static void a(ViewGroup viewGroup, a35 a35Var) {
        if (c.contains(viewGroup) || !va5.O(viewGroup)) {
            return;
        }
        c.add(viewGroup);
        if (a35Var == null) {
            a35Var = a;
        }
        a35 a35VarL = a35Var.l();
        d(viewGroup, a35VarL);
        wc4.b(viewGroup, null);
        c(viewGroup, a35VarL);
    }

    public static nd b() {
        nd ndVar;
        WeakReference weakReference = (WeakReference) b.get();
        if (weakReference != null && (ndVar = (nd) weakReference.get()) != null) {
            return ndVar;
        }
        nd ndVar2 = new nd();
        b.set(new WeakReference(ndVar2));
        return ndVar2;
    }

    public static void c(ViewGroup viewGroup, a35 a35Var) {
        if (a35Var == null || viewGroup == null) {
            return;
        }
        e35$a e35_a = new e35$a(a35Var, viewGroup);
        viewGroup.addOnAttachStateChangeListener(e35_a);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(e35_a);
    }

    public static void d(ViewGroup viewGroup, a35 a35Var) {
        ArrayList arrayList = (ArrayList) b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((a35) obj).M(viewGroup);
            }
        }
        if (a35Var != null) {
            a35Var.j(viewGroup, true);
        }
        wc4.a(viewGroup);
    }
}
