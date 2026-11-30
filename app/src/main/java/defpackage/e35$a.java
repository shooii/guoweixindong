package defpackage;

import android.view.View;
import android.view.View$OnAttachStateChangeListener;
import android.view.ViewGroup;
import android.view.ViewTreeObserver$OnPreDrawListener;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e35$a implements ViewTreeObserver$OnPreDrawListener, View$OnAttachStateChangeListener {
    public a35 a;
    public ViewGroup b;

    public e35$a(a35 a35Var, ViewGroup viewGroup) {
        this.a = a35Var;
        this.b = viewGroup;
    }

    public final void a() {
        this.b.getViewTreeObserver().removeOnPreDrawListener(this);
        this.b.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver$OnPreDrawListener
    public boolean onPreDraw() {
        a();
        if (!e35.c.remove(this.b)) {
            return true;
        }
        nd ndVarB = e35.b();
        ArrayList arrayList = (ArrayList) ndVarB.get(this.b);
        ArrayList arrayList2 = null;
        if (arrayList == null) {
            arrayList = new ArrayList();
            ndVarB.put(this.b, arrayList);
        } else if (arrayList.size() > 0) {
            arrayList2 = new ArrayList(arrayList);
        }
        arrayList.add(this.a);
        this.a.a(new e35$a$a(this, ndVarB));
        int i = 0;
        this.a.j(this.b, false);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ((a35) obj).Q(this.b);
            }
        }
        this.a.N(this.b);
        return true;
    }

    @Override // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        a();
        e35.c.remove(this.b);
        ArrayList arrayList = (ArrayList) e35.b().get(this.b);
        if (arrayList != null && arrayList.size() > 0) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((a35) obj).Q(this.b);
            }
        }
        this.a.k(true);
    }

    @Override // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
