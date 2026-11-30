package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$drawable;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.model.EffectModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class u61 extends BaseAdapter {
    public LayoutInflater a;
    public List b;
    public int c = -1;
    public Context d;

    public u61(Context context, List list) {
        this.a = null;
        this.d = context;
        this.a = LayoutInflater.from(context);
        this.b = list;
    }

    public void a(int i) {
        this.c = i;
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
        u61$a u61_a;
        if (view == null) {
            view = this.a.inflate(R$layout.K0, viewGroup, false);
            u61_a = new u61$a(this, null);
            u61_a.a = (LinearLayout) view.findViewById(R$id.s0);
            u61_a.b = (ImageView) view.findViewById(R$id.r0);
            u61_a.c = (TextView) view.findViewById(R$id.t0);
            view.setTag(u61_a);
        } else {
            u61_a = (u61$a) view.getTag();
        }
        EffectModel effectModel = (EffectModel) getItem(i);
        u61_a.b.setImageResource(effectModel.getIconSrc());
        u61_a.c.setText(effectModel.getName());
        u61_a.a.setBackground(this.d.getDrawable(this.c == i ? R$drawable.l : R$drawable.k));
        return view;
    }
}
