package defpackage;

import android.content.DialogInterface;
import android.content.DialogInterface$OnCancelListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l11$b implements DialogInterface$OnCancelListener {
    public final /* synthetic */ l11 a;

    public l11$b(l11 l11Var) {
        this.a = l11Var;
    }

    @Override // android.content.DialogInterface$OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        if (l11.O1(this.a) != null) {
            l11 l11Var = this.a;
            l11Var.onCancel(l11.O1(l11Var));
        }
    }
}
