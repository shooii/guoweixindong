package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.a;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$drawable;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.R$string;
import net.bitdynamic.bitdynamicapp.model.VoiceModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class jd5 extends BaseAdapter {
    public LayoutInflater a;
    public List b = new ArrayList();
    public Context c;

    public jd5(Context context) {
        this.a = null;
        this.c = context;
        if (this.a == null) {
            this.a = LayoutInflater.from(context);
        }
    }

    public void a() {
        this.b.clear();
    }

    public int b(int i) {
        return (int) TypedValue.applyDimension(1, i, this.c.getResources().getDisplayMetrics());
    }

    public void c(List list) {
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
        jd5$a jd5_a;
        if (view == null) {
            view = this.a.inflate(R$layout.E0, viewGroup, false);
            int iB = (Resources.getSystem().getDisplayMetrics().widthPixels - b(50)) / 2;
            ViewGroup$LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup$LayoutParams(iB, (int) (iB * 1.6f));
            } else {
                layoutParams.width = iB;
                layoutParams.height = (int) (iB * 1.6f);
            }
            view.setLayoutParams(layoutParams);
            jd5_a = new jd5$a(this, null);
            jd5_a.a = (ImageView) view.findViewById(R$id.J0);
            jd5_a.b = (TextView) view.findViewById(R$id.L0);
            jd5_a.c = (TextView) view.findViewById(R$id.K0);
            view.setTag(jd5_a);
        } else {
            jd5_a = (jd5$a) view.getTag();
        }
        VoiceModel voiceModel = (VoiceModel) getItem(i);
        a.v(this.c).s(voiceModel.getVoiceMgrImage()).V(R$drawable.m).h(R$drawable.m).k0(new u25[]{new i90(), new g94(30)}).y0(jd5_a.a);
        jd5_a.b.setText(voiceModel.getVoiceMgrTitle());
        jd5_a.c.setText(voiceModel.getVoiceMgrPlayNum() + " " + this.c.getString(R$string.G0));
        return view;
    }
}
