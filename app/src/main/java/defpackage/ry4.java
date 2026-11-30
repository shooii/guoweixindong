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
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.model.ThirdAppModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ry4 extends BaseAdapter {
    public LayoutInflater a;
    public List b;
    public int c = -1;
    public Context d;

    public ry4(Context context, List list) {
        this.a = null;
        this.d = context;
        this.a = LayoutInflater.from(context);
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
        ry4$a ry4_a;
        if (view == null) {
            view = this.a.inflate(R$layout.G0, viewGroup, false);
            ry4_a = new ry4$a(this, null);
            ry4_a.a = (LinearLayout) view.findViewById(R$id.V);
            ry4_a.b = (ImageView) view.findViewById(R$id.U);
            ry4_a.c = (TextView) view.findViewById(R$id.W);
            view.setTag(ry4_a);
        } else {
            ry4_a = (ry4$a) view.getTag();
        }
        ThirdAppModel thirdAppModel = (ThirdAppModel) getItem(i);
        ry4_a.b.setImageResource(thirdAppModel.getIconSrc());
        ry4_a.c.setText(thirdAppModel.getName());
        return view;
    }
}
