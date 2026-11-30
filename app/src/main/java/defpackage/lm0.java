package defpackage;

import android.content.DialogInterface;
import android.content.DialogInterface$OnDismissListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class lm0 implements DialogInterface$OnDismissListener {
    public final /* synthetic */ mm0 a;

    public /* synthetic */ lm0(mm0 mm0Var) {
        this.a = mm0Var;
    }

    @Override // android.content.DialogInterface$OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        mm0.a(this.a, dialogInterface);
    }
}
