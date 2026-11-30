package androidx.appcompat.view.menu;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$a extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ c b;

    public c$a(c cVar) {
        this.b = cVar;
        a();
    }

    public void a() {
        g gVarV = this.b.c.v();
        if (gVarV != null) {
            ArrayList arrayListZ = this.b.c.z();
            int size = arrayListZ.size();
            for (int i = 0; i < size; i++) {
                if (((g) arrayListZ.get(i)) == gVarV) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    public g b(int i) {
        ArrayList arrayListZ = this.b.c.z();
        int i2 = i + this.b.e;
        int i3 = this.a;
        if (i3 >= 0 && i2 >= i3) {
            i2++;
        }
        return (g) arrayListZ.get(i2);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        int size = this.b.c.z().size() - this.b.e;
        return this.a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public /* bridge */ /* synthetic */ Object getItem(int i) {
        return b(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            c cVar = this.b;
            view = cVar.b.inflate(cVar.g, viewGroup, false);
        }
        ((j$a) view).c(b(i), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
