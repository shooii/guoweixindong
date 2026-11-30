package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.view.AiDynamicMainActivity;
import net.bitdynamic.bitdynamicapp.view.AiMeetingListActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class n extends ws1 {
    public LinearLayout f0;
    public LinearLayout g0;

    public static /* synthetic */ void O1(n nVar, View view) {
        nVar.S1(view);
    }

    public static /* synthetic */ void P1(n nVar, View view) {
        nVar.R1(view);
    }

    private /* synthetic */ void R1(View view) {
        T1(2);
    }

    private /* synthetic */ void S1(View view) {
        t32.a5();
        fj3.h().q();
        K1(new Intent((Context) m(), (Class<?>) AiMeetingListActivity.class));
    }

    public final void Q1(View view) {
        this.f0 = (LinearLayout) view.findViewById(R$id.F2);
        this.g0 = (LinearLayout) view.findViewById(R$id.Z3);
        this.f0.setVisibility(sp0.g ? 0 : 8);
        this.f0.setOnClickListener(new l(this));
        this.g0.setOnClickListener(new m(this));
    }

    public final void T1(int i) {
        fj3.h().q();
        Intent intent = new Intent((Context) m(), (Class<?>) AiDynamicMainActivity.class);
        intent.putExtra("aiModel", i);
        K1(intent);
    }

    public View x0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R$layout.u0, viewGroup, false);
        Q1(viewInflate);
        return viewInflate;
    }
}
