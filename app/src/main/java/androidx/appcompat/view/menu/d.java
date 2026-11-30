package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d extends BaseAdapter {
    public e a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public d(e eVar, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = eVar;
        this.f = i;
        a();
    }

    public void a() {
        g gVarV = this.a.v();
        if (gVarV != null) {
            ArrayList arrayListZ = this.a.z();
            int size = arrayListZ.size();
            for (int i = 0; i < size; i++) {
                if (((g) arrayListZ.get(i)) == gVarV) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    public e b() {
        return this.a;
    }

    public g c(int i) {
        boolean z = this.d;
        e eVar = this.a;
        ArrayList arrayListZ = z ? eVar.z() : eVar.E();
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (g) arrayListZ.get(i);
    }

    public void d(boolean z) {
        this.c = z;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        boolean z = this.d;
        e eVar = this.a;
        ArrayList arrayListZ = z ? eVar.z() : eVar.E();
        return this.b < 0 ? arrayListZ.size() : arrayListZ.size() - 1;
    }

    @Override // android.widget.Adapter
    public /* bridge */ /* synthetic */ Object getItem(int i) {
        return c(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.e.inflate(this.f, viewGroup, false);
        }
        int groupId = c(i).getGroupId();
        int i2 = i - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.a.F() && groupId != (i2 >= 0 ? c(i2).getGroupId() : groupId));
        j$a j_a = (j$a) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        j_a.c(c(i), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
