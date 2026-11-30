package androidx.appcompat.view.menu;

import android.R$id;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.View$OnAttachStateChangeListener;
import android.view.View$OnKeyListener;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.ViewTreeObserver$OnGlobalLayoutListener;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow$OnDismissListener;
import android.widget.TextView;
import defpackage.ax2;
import defpackage.t04;
import defpackage.ty1;
import defpackage.va5;
import defpackage.xw2;
import defpackage.y14;
import defpackage.zw2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b extends zw2 implements i, View$OnKeyListener, PopupWindow$OnDismissListener {
    public static final int B = y14.e;
    public boolean A;
    public final Context b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;
    public final Handler g;
    public View o;
    public View p;
    public boolean r;
    public boolean s;
    public int t;
    public int u;
    public boolean w;
    public i$a x;
    public ViewTreeObserver y;
    public PopupWindow$OnDismissListener z;
    public final List h = new ArrayList();
    public final List i = new ArrayList();
    public final ViewTreeObserver$OnGlobalLayoutListener j = new b$a(this);
    public final View$OnAttachStateChangeListener k = new b$b(this);
    public final xw2 l = new b$c(this);
    public int m = 0;
    public int n = 0;
    public boolean v = false;
    public int q = D();

    public b(Context context, View view, int i, int i2, boolean z) {
        this.b = context;
        this.o = view;
        this.d = i;
        this.e = i2;
        this.f = z;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(t04.b));
        this.g = new Handler();
    }

    public final int A(e eVar) {
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            if (eVar == ((b$d) this.i.get(i)).b) {
                return i;
            }
        }
        return -1;
    }

    public final MenuItem B(e eVar, e eVar2) {
        int size = eVar.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = eVar.getItem(i);
            if (item.hasSubMenu() && eVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    public final View C(b$d b_d, e eVar) {
        d dVar;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemB = B(b_d.b, eVar);
        if (menuItemB == null) {
            return null;
        }
        ListView listViewA = b_d.a();
        ListAdapter adapter = listViewA.getAdapter();
        int i = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            dVar = (d) headerViewListAdapter.getWrappedAdapter();
        } else {
            dVar = (d) adapter;
            headersCount = 0;
        }
        int count = dVar.getCount();
        while (true) {
            if (i >= count) {
                i = -1;
                break;
            }
            if (menuItemB == dVar.c(i)) {
                break;
            }
            i++;
        }
        if (i != -1 && (firstVisiblePosition = (i + headersCount) - listViewA.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewA.getChildCount()) {
            return listViewA.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    public final int D() {
        return va5.x(this.o) == 1 ? 0 : 1;
    }

    public final int E(int i) {
        List list = this.i;
        ListView listViewA = ((b$d) list.get(list.size() - 1)).a();
        int[] iArr = new int[2];
        listViewA.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.p.getWindowVisibleDisplayFrame(rect);
        if (this.q == 1) {
            return (iArr[0] + listViewA.getWidth()) + i > rect.right ? 0 : 1;
        }
        return iArr[0] - i < 0 ? 1 : 0;
    }

    public final void F(e eVar) {
        b$d b_d;
        View viewC;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.b);
        d dVar = new d(eVar, layoutInflaterFrom, this.f, B);
        if (!a() && this.v) {
            dVar.d(true);
        } else if (a()) {
            dVar.d(zw2.x(eVar));
        }
        int iN = zw2.n(dVar, null, this.b, this.c);
        ax2 ax2VarZ = z();
        ax2VarZ.l(dVar);
        ax2VarZ.F(iN);
        ax2VarZ.G(this.n);
        if (this.i.size() > 0) {
            List list = this.i;
            b_d = (b$d) list.get(list.size() - 1);
            viewC = C(b_d, eVar);
        } else {
            b_d = null;
            viewC = null;
        }
        if (viewC != null) {
            ax2VarZ.V(false);
            ax2VarZ.S(null);
            int iE = E(iN);
            boolean z = iE == 1;
            this.q = iE;
            ax2VarZ.D(viewC);
            if ((this.n & 5) != 5) {
                iN = z ? viewC.getWidth() : 0 - iN;
            } else if (!z) {
                iN = 0 - viewC.getWidth();
            }
            ax2VarZ.d(iN);
            ax2VarZ.N(true);
            ax2VarZ.h(0);
        } else {
            if (this.r) {
                ax2VarZ.d(this.t);
            }
            if (this.s) {
                ax2VarZ.h(this.u);
            }
            ax2VarZ.H(l());
        }
        this.i.add(new b$d(ax2VarZ, eVar, this.q));
        ax2VarZ.m();
        ListView listViewO = ax2VarZ.o();
        listViewO.setOnKeyListener(this);
        if (b_d == null && this.w && eVar.x() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(y14.l, (ViewGroup) listViewO, false);
            TextView textView = (TextView) frameLayout.findViewById(R$id.title);
            frameLayout.setEnabled(false);
            textView.setText(eVar.x());
            listViewO.addHeaderView(frameLayout, null, false);
            ax2VarZ.m();
        }
    }

    @Override // defpackage.jh4
    public boolean a() {
        return this.i.size() > 0 && ((b$d) this.i.get(0)).a.a();
    }

    @Override // androidx.appcompat.view.menu.i
    public void b(e eVar, boolean z) {
        int iA = A(eVar);
        if (iA < 0) {
            return;
        }
        int i = iA + 1;
        if (i < this.i.size()) {
            ((b$d) this.i.get(i)).b.e(false);
        }
        b$d b_d = (b$d) this.i.remove(iA);
        b_d.b.O(this);
        if (this.A) {
            b_d.a.T(null);
            b_d.a.E(0);
        }
        b_d.a.dismiss();
        int size = this.i.size();
        if (size > 0) {
            this.q = ((b$d) this.i.get(size - 1)).c;
        } else {
            this.q = D();
        }
        if (size != 0) {
            if (z) {
                ((b$d) this.i.get(0)).b.e(false);
                return;
            }
            return;
        }
        dismiss();
        i$a i_a = this.x;
        if (i_a != null) {
            i_a.b(eVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.y.removeGlobalOnLayoutListener(this.j);
            }
            this.y = null;
        }
        this.p.removeOnAttachStateChangeListener(this.k);
        this.z.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.i
    public void d(i$a i_a) {
        this.x = i_a;
    }

    @Override // defpackage.jh4
    public void dismiss() {
        int size = this.i.size();
        if (size > 0) {
            b$d[] b_dArr = (b$d[]) this.i.toArray(new b$d[size]);
            for (int i = size - 1; i >= 0; i--) {
                b$d b_d = b_dArr[i];
                if (b_d.a.a()) {
                    b_d.a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean e(l lVar) {
        for (b$d b_d : this.i) {
            if (lVar == b_d.b) {
                b_d.a().requestFocus();
                return true;
            }
        }
        if (!lVar.hasVisibleItems()) {
            return false;
        }
        j(lVar);
        i$a i_a = this.x;
        if (i_a != null) {
            i_a.c(lVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.i
    public void f(boolean z) {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            zw2.y(((b$d) it.next()).a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean g() {
        return false;
    }

    @Override // defpackage.zw2
    public void j(e eVar) {
        eVar.c(this, this.b);
        if (a()) {
            F(eVar);
        } else {
            this.h.add(eVar);
        }
    }

    @Override // defpackage.zw2
    public boolean k() {
        return false;
    }

    @Override // defpackage.jh4
    public void m() {
        if (a()) {
            return;
        }
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            F((e) it.next());
        }
        this.h.clear();
        View view = this.o;
        this.p = view;
        if (view != null) {
            boolean z = this.y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.y = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.j);
            }
            this.p.addOnAttachStateChangeListener(this.k);
        }
    }

    @Override // defpackage.jh4
    public ListView o() {
        if (this.i.isEmpty()) {
            return null;
        }
        List list = this.i;
        return ((b$d) list.get(list.size() - 1)).a();
    }

    @Override // android.widget.PopupWindow$OnDismissListener
    public void onDismiss() {
        b$d b_d;
        int size = this.i.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                b_d = null;
                break;
            }
            b_d = (b$d) this.i.get(i);
            if (!b_d.a.a()) {
                break;
            } else {
                i++;
            }
        }
        if (b_d != null) {
            b_d.b.e(false);
        }
    }

    @Override // android.view.View$OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.zw2
    public void p(View view) {
        if (this.o != view) {
            this.o = view;
            this.n = ty1.a(this.m, va5.x(view));
        }
    }

    @Override // defpackage.zw2
    public void r(boolean z) {
        this.v = z;
    }

    @Override // defpackage.zw2
    public void s(int i) {
        if (this.m != i) {
            this.m = i;
            this.n = ty1.a(i, va5.x(this.o));
        }
    }

    @Override // defpackage.zw2
    public void t(int i) {
        this.r = true;
        this.t = i;
    }

    @Override // defpackage.zw2
    public void u(PopupWindow$OnDismissListener popupWindow$OnDismissListener) {
        this.z = popupWindow$OnDismissListener;
    }

    @Override // defpackage.zw2
    public void v(boolean z) {
        this.w = z;
    }

    @Override // defpackage.zw2
    public void w(int i) {
        this.s = true;
        this.u = i;
    }

    public final ax2 z() {
        ax2 ax2Var = new ax2(this.b, null, this.d, this.e);
        ax2Var.U(this.l);
        ax2Var.L(this);
        ax2Var.K(this);
        ax2Var.D(this.o);
        ax2Var.G(this.n);
        ax2Var.J(true);
        ax2Var.I(2);
        return ax2Var;
    }
}
