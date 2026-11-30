package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import defpackage.f2;
import defpackage.x1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l extends x1 {
    public final RecyclerView d;
    public final l$a e;

    public l(RecyclerView recyclerView) {
        this.d = recyclerView;
        x1 x1VarN = n();
        if (x1VarN == null || !(x1VarN instanceof l$a)) {
            this.e = new l$a(this);
        } else {
            this.e = (l$a) x1VarN;
        }
    }

    @Override // defpackage.x1
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || o()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().K0(accessibilityEvent);
        }
    }

    @Override // defpackage.x1
    public void g(View view, f2 f2Var) {
        super.g(view, f2Var);
        if (o() || this.d.getLayoutManager() == null) {
            return;
        }
        this.d.getLayoutManager().M0(f2Var);
    }

    @Override // defpackage.x1
    public boolean j(View view, int i, Bundle bundle) {
        if (super.j(view, i, bundle)) {
            return true;
        }
        if (o() || this.d.getLayoutManager() == null) {
            return false;
        }
        return this.d.getLayoutManager().g1(i, bundle);
    }

    public x1 n() {
        return this.e;
    }

    public boolean o() {
        return this.d.q0();
    }
}
