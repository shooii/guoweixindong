package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$color;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.model.VoiceTypeModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class be5 extends ws1 {
    public LinearLayout f0;
    public ViewPager2 g0;
    public ld5 h0;
    public List i0 = new ArrayList();

    public static /* synthetic */ void O1(be5 be5Var) {
        be5Var.X1();
    }

    public static /* synthetic */ void P1(be5 be5Var, View view, int i, View view2) {
        be5Var.V1(view, i, view2);
    }

    public static /* synthetic */ void Q1(be5 be5Var) {
        be5Var.W1();
    }

    private View R1(String str) {
        View viewInflate = LayoutInflater.from(m()).inflate(R$layout.n1, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R$id.E0);
        textView.setText(str);
        viewInflate.setTag(textView);
        return viewInflate;
    }

    private void U1(View view) {
        this.f0 = (LinearLayout) view.findViewById(R$id.i6);
        ViewPager2 viewPager2FindViewById = view.findViewById(R$id.b);
        this.g0 = viewPager2FindViewById;
        viewPager2FindViewById.post(new yd5(this));
    }

    public static be5 Y1(VoiceTypeModel voiceTypeModel) {
        be5 be5Var = new be5();
        Bundle bundle = new Bundle();
        bundle.putSerializable("VoiceType", voiceTypeModel);
        be5Var.C1(bundle);
        return be5Var;
    }

    public final void S1() {
        this.f0.removeAllViews();
        for (int i = 0; i < this.i0.size(); i++) {
            View viewR1 = R1(((VoiceTypeModel) this.i0.get(i)).getVoiceTypeName());
            viewR1.setOnClickListener(new ae5(this, viewR1, i));
            if (i == 0) {
                Z1(viewR1, i);
            }
            this.f0.addView(viewR1);
        }
    }

    public final void T1() {
        for (int i = 0; i < this.f0.getChildCount(); i++) {
            View childAt = this.f0.getChildAt(i);
            childAt.setSelected(false);
            ((TextView) childAt.findViewById(R$id.E0)).setTextColor(m().getColor(R$color.s));
        }
    }

    public final /* synthetic */ void V1(View view, int i, View view2) {
        T1();
        Z1(view, i);
    }

    public final /* synthetic */ void W1() {
        S1();
        this.h0.T(this.i0);
        this.h0.l();
    }

    public final /* synthetic */ void X1() {
        List<VoiceTypeModel> childrens;
        if (m() != null) {
            ld5 ld5Var = new ld5(m());
            this.h0 = ld5Var;
            this.g0.setAdapter(ld5Var);
        }
        this.i0.clear();
        VoiceTypeModel voiceTypeModel = (VoiceTypeModel) t().getSerializable("VoiceType");
        if (voiceTypeModel == null || (childrens = voiceTypeModel.getChildrens()) == null || childrens.size() <= 0) {
            return;
        }
        this.i0.addAll(childrens);
        m().runOnUiThread(new zd5(this));
    }

    public final void Z1(View view, int i) {
        view.setSelected(true);
        ((TextView) view.findViewById(R$id.E0)).setTextColor(m().getColor(R$color.b));
        this.g0.setCurrentItem(i);
    }

    public View x0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R$layout.C0, viewGroup, false);
        U1(viewInflate);
        return viewInflate;
    }
}
