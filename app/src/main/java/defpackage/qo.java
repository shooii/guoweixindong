package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import net.bitdynamic.bitdynamicapp.view.BasicFullScreenDialogActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class qo implements View$OnClickListener {
    public final /* synthetic */ BasicFullScreenDialogActivity a;
    public final /* synthetic */ String b;

    public /* synthetic */ qo(BasicFullScreenDialogActivity basicFullScreenDialogActivity, String str) {
        this.a = basicFullScreenDialogActivity;
        this.b = str;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        BasicFullScreenDialogActivity.F0(this.a, this.b, view);
    }
}
