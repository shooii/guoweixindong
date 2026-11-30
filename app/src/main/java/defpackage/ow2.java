package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.w;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.model.AiMeetingModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ow2 extends ws1 {
    public TextView f0;

    public static /* synthetic */ void O1(ow2 ow2Var, AiMeetingModel aiMeetingModel) {
        ow2Var.R1(aiMeetingModel);
    }

    public static /* synthetic */ void P1(ow2 ow2Var, AiMeetingModel aiMeetingModel) {
        ow2Var.S1(aiMeetingModel);
    }

    private void Q1(View view) {
        this.f0 = (TextView) view.findViewById(R$id.d8);
    }

    private /* synthetic */ void R1(AiMeetingModel aiMeetingModel) {
        this.f0.setText(aiMeetingModel.getSummary());
    }

    private void T1() {
        ((xg4) new w(v1()).b(xg4.class)).a().h(Z(), new mw2(this));
    }

    public void S0(View view, Bundle bundle) {
        super.S0(view, bundle);
        T1();
    }

    public final /* synthetic */ void S1(AiMeetingModel aiMeetingModel) {
        if (aiMeetingModel.getSummary() != null) {
            m().runOnUiThread(new nw2(this, aiMeetingModel));
        }
    }

    public View x0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R$layout.y0, viewGroup, false);
        Q1(viewInflate);
        return viewInflate;
    }
}
