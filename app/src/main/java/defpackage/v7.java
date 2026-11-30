package defpackage;

import android.app.Dialog;
import android.view.View;
import android.view.View$OnClickListener;
import net.bitdynamic.bitdynamicapp.view.AiMeetingSummaryActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class v7 implements View$OnClickListener {
    public final /* synthetic */ Dialog a;

    public /* synthetic */ v7(Dialog dialog) {
        this.a = dialog;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        AiMeetingSummaryActivity.J0(this.a, view);
    }
}
