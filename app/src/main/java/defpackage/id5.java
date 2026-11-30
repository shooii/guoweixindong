package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.bumptech.glide.a;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.model.VoiceModel;
import net.bitdynamic.bitdynamicapp.model.VoiceTypeModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class id5 extends ws1 {
    public GridView f0;
    public jd5 g0;

    public static /* synthetic */ void O1(id5 id5Var, AdapterView adapterView, View view, int i, long j) {
        id5Var.Q1(adapterView, view, i, j);
    }

    private void P1(View view) {
        this.f0 = (GridView) view.findViewById(R$id.K);
        jd5 jd5Var = new jd5(w1());
        this.g0 = jd5Var;
        this.f0.setAdapter((ListAdapter) jd5Var);
        VoiceTypeModel voiceTypeModel = (VoiceTypeModel) t().getSerializable("VoiceType");
        if (voiceTypeModel != null) {
            this.g0.a();
            this.g0.notifyDataSetChanged();
            S1(voiceTypeModel.getVoiceTypeId());
        }
        this.f0.setOnItemClickListener(new gd5(this));
    }

    public static id5 R1(VoiceTypeModel voiceTypeModel) {
        id5 id5Var = new id5();
        Bundle bundle = new Bundle();
        bundle.putSerializable("VoiceType", voiceTypeModel);
        id5Var.C1(bundle);
        return id5Var;
    }

    public final /* synthetic */ void Q1(AdapterView adapterView, View view, int i, long j) {
        VoiceModel voiceModel = (VoiceModel) this.g0.getItem(i);
        if (voiceModel.isValid()) {
            a.t(this).i().U(64, 64).E0(voiceModel.getVoiceMgrImage()).v0(new id5$a(this, voiceModel));
        }
    }

    public final void S1(String str) {
        List list;
        if (!fy1.z.containsKey(str) || (list = (List) fy1.z.get(str)) == null || list.isEmpty()) {
            return;
        }
        this.g0.c(list);
        this.g0.notifyDataSetChanged();
    }

    public View x0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R$layout.B0, viewGroup, false);
        P1(viewInflate);
        return viewInflate;
    }
}
