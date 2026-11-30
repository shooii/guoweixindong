package androidx.appcompat.view.menu;

import android.R$attr;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView$OnItemClickListener;
import android.widget.ListView;
import defpackage.tz4;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ExpandedMenuView extends ListView implements e$b, j, AdapterView$OnItemClickListener {
    public static final int[] c = {R$attr.background, R$attr.divider};
    public e a;
    public int b;

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        tz4 tz4VarU = tz4.u(context, attributeSet, c, i, 0);
        if (tz4VarU.r(0)) {
            setBackgroundDrawable(tz4VarU.f(0));
        }
        if (tz4VarU.r(1)) {
            setDivider(tz4VarU.f(1));
        }
        tz4VarU.v();
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(e eVar) {
        this.a = eVar;
    }

    @Override // androidx.appcompat.view.menu.e$b
    public boolean b(g gVar) {
        return this.a.L(gVar, 0);
    }

    public int getWindowAnimations() {
        return this.b;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        b((g) getAdapter().getItem(i));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.listViewStyle);
    }
}
