package androidx.recyclerview.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import defpackage.va5;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c extends n {
    public static TimeInterpolator s;
    public ArrayList h = new ArrayList();
    public ArrayList i = new ArrayList();
    public ArrayList j = new ArrayList();
    public ArrayList k = new ArrayList();
    public ArrayList l = new ArrayList();
    public ArrayList m = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList o = new ArrayList();
    public ArrayList p = new ArrayList();
    public ArrayList q = new ArrayList();
    public ArrayList r = new ArrayList();

    public void Q(RecyclerView$f0 recyclerView$f0) {
        View view = recyclerView$f0.a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.o.add(recyclerView$f0);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(l()).setListener(new c$e(this, recyclerView$f0, view, viewPropertyAnimatorAnimate)).start();
    }

    public void R(c$i c_i) {
        RecyclerView$f0 recyclerView$f0 = c_i.a;
        View view = recyclerView$f0 == null ? null : recyclerView$f0.a;
        RecyclerView$f0 recyclerView$f1 = c_i.b;
        View view2 = recyclerView$f1 != null ? recyclerView$f1.a : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m());
            this.r.add(c_i.a);
            duration.translationX(c_i.e - c_i.c);
            duration.translationY(c_i.f - c_i.d);
            duration.alpha(BitmapDescriptorFactory.HUE_RED).setListener(new c$g(this, c_i, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.r.add(c_i.b);
            viewPropertyAnimatorAnimate.translationX(BitmapDescriptorFactory.HUE_RED).translationY(BitmapDescriptorFactory.HUE_RED).setDuration(m()).alpha(1.0f).setListener(new c$h(this, c_i, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    public void S(RecyclerView$f0 recyclerView$f0, int i, int i2, int i3, int i4) {
        View view = recyclerView$f0.a;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(BitmapDescriptorFactory.HUE_RED);
        }
        if (i6 != 0) {
            view.animate().translationY(BitmapDescriptorFactory.HUE_RED);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.p.add(recyclerView$f0);
        viewPropertyAnimatorAnimate.setDuration(n()).setListener(new c$f(this, recyclerView$f0, i5, view, i6, viewPropertyAnimatorAnimate)).start();
    }

    public final void T(RecyclerView$f0 recyclerView$f0) {
        View view = recyclerView$f0.a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.q.add(recyclerView$f0);
        viewPropertyAnimatorAnimate.setDuration(o()).alpha(BitmapDescriptorFactory.HUE_RED).setListener(new c$d(this, recyclerView$f0, viewPropertyAnimatorAnimate, view)).start();
    }

    public void U(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ((RecyclerView$f0) list.get(size)).a.animate().cancel();
        }
    }

    public void V() {
        if (p()) {
            return;
        }
        i();
    }

    public final void W(List list, RecyclerView$f0 recyclerView$f0) {
        for (int size = list.size() - 1; size >= 0; size--) {
            c$i c_i = (c$i) list.get(size);
            if (Y(c_i, recyclerView$f0) && c_i.a == null && c_i.b == null) {
                list.remove(c_i);
            }
        }
    }

    public final void X(c$i c_i) {
        RecyclerView$f0 recyclerView$f0 = c_i.a;
        if (recyclerView$f0 != null) {
            Y(c_i, recyclerView$f0);
        }
        RecyclerView$f0 recyclerView$f1 = c_i.b;
        if (recyclerView$f1 != null) {
            Y(c_i, recyclerView$f1);
        }
    }

    public final boolean Y(c$i c_i, RecyclerView$f0 recyclerView$f0) {
        boolean z = false;
        if (c_i.b == recyclerView$f0) {
            c_i.b = null;
        } else {
            if (c_i.a != recyclerView$f0) {
                return false;
            }
            c_i.a = null;
            z = true;
        }
        recyclerView$f0.a.setAlpha(1.0f);
        recyclerView$f0.a.setTranslationX(BitmapDescriptorFactory.HUE_RED);
        recyclerView$f0.a.setTranslationY(BitmapDescriptorFactory.HUE_RED);
        C(recyclerView$f0, z);
        return true;
    }

    public final void Z(RecyclerView$f0 recyclerView$f0) {
        if (s == null) {
            s = new ValueAnimator().getInterpolator();
        }
        recyclerView$f0.a.animate().setInterpolator(s);
        j(recyclerView$f0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$m
    public boolean g(RecyclerView$f0 recyclerView$f0, List list) {
        return !list.isEmpty() || super.g(recyclerView$f0, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$m
    public void j(RecyclerView$f0 recyclerView$f0) {
        View view = recyclerView$f0.a;
        view.animate().cancel();
        int size = this.j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((c$j) this.j.get(size)).a == recyclerView$f0) {
                view.setTranslationY(BitmapDescriptorFactory.HUE_RED);
                view.setTranslationX(BitmapDescriptorFactory.HUE_RED);
                E(recyclerView$f0);
                this.j.remove(size);
            }
        }
        W(this.k, recyclerView$f0);
        if (this.h.remove(recyclerView$f0)) {
            view.setAlpha(1.0f);
            G(recyclerView$f0);
        }
        if (this.i.remove(recyclerView$f0)) {
            view.setAlpha(1.0f);
            A(recyclerView$f0);
        }
        for (int size2 = this.n.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList = (ArrayList) this.n.get(size2);
            W(arrayList, recyclerView$f0);
            if (arrayList.isEmpty()) {
                this.n.remove(size2);
            }
        }
        for (int size3 = this.m.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList2 = (ArrayList) this.m.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (((c$j) arrayList2.get(size4)).a == recyclerView$f0) {
                    view.setTranslationY(BitmapDescriptorFactory.HUE_RED);
                    view.setTranslationX(BitmapDescriptorFactory.HUE_RED);
                    E(recyclerView$f0);
                    arrayList2.remove(size4);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.m.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = this.l.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList3 = (ArrayList) this.l.get(size5);
            if (arrayList3.remove(recyclerView$f0)) {
                view.setAlpha(1.0f);
                A(recyclerView$f0);
                if (arrayList3.isEmpty()) {
                    this.l.remove(size5);
                }
            }
        }
        this.q.remove(recyclerView$f0);
        this.o.remove(recyclerView$f0);
        this.r.remove(recyclerView$f0);
        this.p.remove(recyclerView$f0);
        V();
    }

    @Override // androidx.recyclerview.widget.RecyclerView$m
    public void k() {
        ArrayList arrayList;
        int size = this.j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            c$j c_j = (c$j) this.j.get(size);
            View view = c_j.a.a;
            view.setTranslationY(BitmapDescriptorFactory.HUE_RED);
            view.setTranslationX(BitmapDescriptorFactory.HUE_RED);
            E(c_j.a);
            this.j.remove(size);
        }
        for (int size2 = this.h.size() - 1; size2 >= 0; size2--) {
            G((RecyclerView$f0) this.h.get(size2));
            this.h.remove(size2);
        }
        int size3 = this.i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView$f0 recyclerView$f0 = (RecyclerView$f0) this.i.get(size3);
            recyclerView$f0.a.setAlpha(1.0f);
            A(recyclerView$f0);
            this.i.remove(size3);
        }
        int size4 = this.k.size();
        while (true) {
            size4--;
            arrayList = this.k;
            if (size4 < 0) {
                break;
            } else {
                X((c$i) arrayList.get(size4));
            }
        }
        arrayList.clear();
        if (p()) {
            for (int size5 = this.m.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList2 = (ArrayList) this.m.get(size5);
                for (int size6 = arrayList2.size() - 1; size6 >= 0; size6--) {
                    c$j c_j2 = (c$j) arrayList2.get(size6);
                    View view2 = c_j2.a.a;
                    view2.setTranslationY(BitmapDescriptorFactory.HUE_RED);
                    view2.setTranslationX(BitmapDescriptorFactory.HUE_RED);
                    E(c_j2.a);
                    arrayList2.remove(size6);
                    if (arrayList2.isEmpty()) {
                        this.m.remove(arrayList2);
                    }
                }
            }
            for (int size7 = this.l.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList3 = (ArrayList) this.l.get(size7);
                for (int size8 = arrayList3.size() - 1; size8 >= 0; size8--) {
                    RecyclerView$f0 recyclerView$f1 = (RecyclerView$f0) arrayList3.get(size8);
                    recyclerView$f1.a.setAlpha(1.0f);
                    A(recyclerView$f1);
                    arrayList3.remove(size8);
                    if (arrayList3.isEmpty()) {
                        this.l.remove(arrayList3);
                    }
                }
            }
            for (int size9 = this.n.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList4 = (ArrayList) this.n.get(size9);
                for (int size10 = arrayList4.size() - 1; size10 >= 0; size10--) {
                    X((c$i) arrayList4.get(size10));
                    if (arrayList4.isEmpty()) {
                        this.n.remove(arrayList4);
                    }
                }
            }
            U(this.q);
            U(this.p);
            U(this.o);
            U(this.r);
            i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$m
    public boolean p() {
        return (this.i.isEmpty() && this.k.isEmpty() && this.j.isEmpty() && this.h.isEmpty() && this.p.isEmpty() && this.q.isEmpty() && this.o.isEmpty() && this.r.isEmpty() && this.m.isEmpty() && this.l.isEmpty() && this.n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$m
    public void u() {
        boolean zIsEmpty = this.h.isEmpty();
        boolean zIsEmpty2 = this.j.isEmpty();
        boolean zIsEmpty3 = this.k.isEmpty();
        boolean zIsEmpty4 = this.i.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            T((RecyclerView$f0) obj);
        }
        this.h.clear();
        if (!zIsEmpty2) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.j);
            this.m.add(arrayList2);
            this.j.clear();
            c$a c_a = new c$a(this, arrayList2);
            if (zIsEmpty) {
                c_a.run();
            } else {
                va5.W(((c$j) arrayList2.get(0)).a.a, c_a, o());
            }
        }
        if (!zIsEmpty3) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(this.k);
            this.n.add(arrayList3);
            this.k.clear();
            c$b c_b = new c$b(this, arrayList3);
            if (zIsEmpty) {
                c_b.run();
            } else {
                va5.W(((c$i) arrayList3.get(0)).a.a, c_b, o());
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(this.i);
        this.l.add(arrayList4);
        this.i.clear();
        c$c c_c = new c$c(this, arrayList4);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            c_c.run();
        } else {
            va5.W(((RecyclerView$f0) arrayList4.get(0)).a, c_c, (!zIsEmpty ? o() : 0L) + Math.max(!zIsEmpty2 ? n() : 0L, zIsEmpty3 ? 0L : m()));
        }
    }

    @Override // androidx.recyclerview.widget.n
    public boolean w(RecyclerView$f0 recyclerView$f0) {
        Z(recyclerView$f0);
        recyclerView$f0.a.setAlpha(BitmapDescriptorFactory.HUE_RED);
        this.i.add(recyclerView$f0);
        return true;
    }

    @Override // androidx.recyclerview.widget.n
    public boolean x(RecyclerView$f0 recyclerView$f0, RecyclerView$f0 recyclerView$f1, int i, int i2, int i3, int i4) {
        if (recyclerView$f0 == recyclerView$f1) {
            return y(recyclerView$f0, i, i2, i3, i4);
        }
        float translationX = recyclerView$f0.a.getTranslationX();
        float translationY = recyclerView$f0.a.getTranslationY();
        float alpha = recyclerView$f0.a.getAlpha();
        Z(recyclerView$f0);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        recyclerView$f0.a.setTranslationX(translationX);
        recyclerView$f0.a.setTranslationY(translationY);
        recyclerView$f0.a.setAlpha(alpha);
        if (recyclerView$f1 != null) {
            Z(recyclerView$f1);
            recyclerView$f1.a.setTranslationX(-i5);
            recyclerView$f1.a.setTranslationY(-i6);
            recyclerView$f1.a.setAlpha(BitmapDescriptorFactory.HUE_RED);
        }
        this.k.add(new c$i(recyclerView$f0, recyclerView$f1, i, i2, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.n
    public boolean y(RecyclerView$f0 recyclerView$f0, int i, int i2, int i3, int i4) {
        View view = recyclerView$f0.a;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) recyclerView$f0.a.getTranslationY());
        Z(recyclerView$f0);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            E(recyclerView$f0);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.j.add(new c$j(recyclerView$f0, translationX, translationY, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.n
    public boolean z(RecyclerView$f0 recyclerView$f0) {
        Z(recyclerView$f0);
        this.h.add(recyclerView$f0);
        return true;
    }
}
