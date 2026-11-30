package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hu1 extends gu1 {
    public static boolean v(a35 a35Var) {
        return (gu1.i(a35Var.y()) && gu1.i(a35Var.z()) && gu1.i(a35Var.A())) ? false : true;
    }

    @Override // defpackage.gu1
    public void a(Object obj, View view) {
        if (obj != null) {
            ((a35) obj).b(view);
        }
    }

    @Override // defpackage.gu1
    public void b(Object obj, ArrayList arrayList) {
        a35 a35Var = (a35) obj;
        if (a35Var == null) {
            return;
        }
        int i = 0;
        if (a35Var instanceof h35) {
            h35 h35Var = (h35) a35Var;
            int iI0 = h35Var.i0();
            while (i < iI0) {
                b(h35Var.h0(i), arrayList);
                i++;
            }
            return;
        }
        if (v(a35Var) || !gu1.i(a35Var.B())) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            a35Var.b((View) arrayList.get(i));
            i++;
        }
    }

    @Override // defpackage.gu1
    public void c(ViewGroup viewGroup, Object obj) {
        e35.a(viewGroup, (a35) obj);
    }

    @Override // defpackage.gu1
    public boolean e(Object obj) {
        return obj instanceof a35;
    }

    @Override // defpackage.gu1
    public Object f(Object obj) {
        if (obj != null) {
            return ((a35) obj).l();
        }
        return null;
    }

    @Override // defpackage.gu1
    public Object j(Object obj, Object obj2, Object obj3) {
        a35 a35VarN0 = (a35) obj;
        a35 a35Var = (a35) obj2;
        a35 a35Var2 = (a35) obj3;
        if (a35VarN0 != null && a35Var != null) {
            a35VarN0 = new h35().f0(a35VarN0).f0(a35Var).n0(1);
        } else if (a35VarN0 == null) {
            a35VarN0 = a35Var != null ? a35Var : null;
        }
        if (a35Var2 == null) {
            return a35VarN0;
        }
        h35 h35Var = new h35();
        if (a35VarN0 != null) {
            h35Var.f0(a35VarN0);
        }
        h35Var.f0(a35Var2);
        return h35Var;
    }

    @Override // defpackage.gu1
    public Object k(Object obj, Object obj2, Object obj3) {
        h35 h35Var = new h35();
        if (obj != null) {
            h35Var.f0((a35) obj);
        }
        if (obj2 != null) {
            h35Var.f0((a35) obj2);
        }
        if (obj3 != null) {
            h35Var.f0((a35) obj3);
        }
        return h35Var;
    }

    @Override // defpackage.gu1
    public void m(Object obj, View view, ArrayList arrayList) {
        ((a35) obj).a(new hu1$b(this, view, arrayList));
    }

    @Override // defpackage.gu1
    public void n(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((a35) obj).a(new hu1$c(this, obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // defpackage.gu1
    public void o(Object obj, Rect rect) {
        if (obj != null) {
            ((a35) obj).W(new hu1$f(this, rect));
        }
    }

    @Override // defpackage.gu1
    public void p(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            h(view, rect);
            ((a35) obj).W(new hu1$a(this, rect));
        }
    }

    @Override // defpackage.gu1
    public void q(ws1 ws1Var, Object obj, d70 d70Var, Runnable runnable) {
        a35 a35Var = (a35) obj;
        d70Var.b(new hu1$d(this, a35Var));
        a35Var.a(new hu1$e(this, runnable));
    }

    @Override // defpackage.gu1
    public void s(Object obj, View view, ArrayList arrayList) {
        h35 h35Var = (h35) obj;
        List listB = h35Var.B();
        listB.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            gu1.d(listB, (View) arrayList.get(i));
        }
        listB.add(view);
        arrayList.add(view);
        b(h35Var, arrayList);
    }

    @Override // defpackage.gu1
    public void t(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        h35 h35Var = (h35) obj;
        if (h35Var != null) {
            h35Var.B().clear();
            h35Var.B().addAll(arrayList2);
            w(h35Var, arrayList, arrayList2);
        }
    }

    @Override // defpackage.gu1
    public Object u(Object obj) {
        if (obj == null) {
            return null;
        }
        h35 h35Var = new h35();
        h35Var.f0((a35) obj);
        return h35Var;
    }

    public void w(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        a35 a35Var = (a35) obj;
        int i = 0;
        if (a35Var instanceof h35) {
            h35 h35Var = (h35) a35Var;
            int iI0 = h35Var.i0();
            while (i < iI0) {
                w(h35Var.h0(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (v(a35Var)) {
            return;
        }
        List listB = a35Var.B();
        if (listB.size() == arrayList.size() && listB.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i < size) {
                a35Var.b((View) arrayList2.get(i));
                i++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                a35Var.P((View) arrayList.get(size2));
            }
        }
    }
}
