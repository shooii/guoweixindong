package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.AdapterView$OnItemClickListener;
import android.widget.ListAdapter;
import defpackage.y14;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c implements i, AdapterView$OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public e c;
    public ExpandedMenuView d;
    public int e;
    public int f;
    public int g;
    public i$a h;
    public c$a i;

    public c(Context context, int i) {
        this(i, 0);
        this.a = context;
        this.b = LayoutInflater.from(context);
    }

    public ListAdapter a() {
        c$a c_a = this.i;
        if (c_a != null) {
            return c_a;
        }
        c$a c_a2 = new c$a(this);
        this.i = c_a2;
        return c_a2;
    }

    @Override // androidx.appcompat.view.menu.i
    public void b(e eVar, boolean z) {
        i$a i_a = this.h;
        if (i_a != null) {
            i_a.b(eVar, z);
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean c(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public void d(i$a i_a) {
        this.h = i_a;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean e(l lVar) {
        if (!lVar.hasVisibleItems()) {
            return false;
        }
        new f(lVar).d(null);
        i$a i_a = this.h;
        if (i_a == null) {
            return true;
        }
        i_a.c(lVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.i
    public void f(boolean z) {
        c$a c_a = this.i;
        if (c_a != null) {
            c_a.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean g() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean h(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public void i(Context context, e eVar) {
        if (this.f != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f);
            this.a = contextThemeWrapper;
            this.b = LayoutInflater.from(contextThemeWrapper);
        } else if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = eVar;
        c$a c_a = this.i;
        if (c_a != null) {
            c_a.notifyDataSetChanged();
        }
    }

    public j j(ViewGroup viewGroup) {
        if (this.d == null) {
            this.d = (ExpandedMenuView) this.b.inflate(y14.g, viewGroup, false);
            c$a c_a = this.i;
            if (c_a == null) {
                c_a = new c$a(this);
                this.i = c_a;
            }
            this.d.setAdapter((ListAdapter) c_a);
            this.d.setOnItemClickListener(this);
        }
        return this.d;
    }

    @Override // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.M(this.i.b(i), this, 0);
    }

    public c(int i, int i2) {
        this.g = i;
        this.f = i2;
    }
}
