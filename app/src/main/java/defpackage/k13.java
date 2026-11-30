package defpackage;

import android.content.DialogInterface;
import android.content.DialogInterface$OnDismissListener;
import net.bitdynamic.bitdynamicapp.view.MoreTranslateActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class k13 implements DialogInterface$OnDismissListener {
    public final /* synthetic */ MoreTranslateActivity a;

    public /* synthetic */ k13(MoreTranslateActivity moreTranslateActivity) {
        this.a = moreTranslateActivity;
    }

    @Override // android.content.DialogInterface$OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        MoreTranslateActivity.K0(this.a, dialogInterface);
    }
}
