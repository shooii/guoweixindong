package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.R$layout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class h11 extends BaseAdapter {
    public LayoutInflater a;
    public List b;
    public Context c;

    public h11(Context context, List list) {
        this.a = null;
        this.b = new ArrayList();
        this.c = context;
        if (this.a == null) {
            this.a = LayoutInflater.from(context);
        }
        this.b = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.b.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        h11$a h11_a;
        if (view == null) {
            view = this.a.inflate(R$layout.D0, viewGroup, false);
            h11_a = new h11$a(null);
            h11_a.a = (TextView) view.findViewById(R$id.U6);
            h11_a.b = (TextView) view.findViewById(R$id.V6);
            view.setTag(h11_a);
        } else {
            h11_a = (h11$a) view.getTag();
        }
        cj2 cj2Var = (cj2) getItem(i);
        h11_a.a.setText(cj2Var.getName());
        h11_a.b.setText(cj2Var.getEnName());
        return view;
    }
}
