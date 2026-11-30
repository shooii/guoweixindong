package defpackage;

import android.app.AlertDialog;
import android.app.AlertDialog$Builder;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.DialogInterface$OnCancelListener;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class sr4 extends l11 {
    public Dialog v0;
    public DialogInterface$OnCancelListener w0;
    public Dialog x0;

    public static sr4 a2(Dialog dialog, DialogInterface$OnCancelListener dialogInterface$OnCancelListener) {
        sr4 sr4Var = new sr4();
        Dialog dialog2 = (Dialog) ew3.l(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        sr4Var.v0 = dialog2;
        if (dialogInterface$OnCancelListener != null) {
            sr4Var.w0 = dialogInterface$OnCancelListener;
        }
        return sr4Var;
    }

    public Dialog T1(Bundle bundle) {
        Dialog dialog = this.v0;
        if (dialog != null) {
            return dialog;
        }
        X1(false);
        Dialog dialog2 = this.x0;
        if (dialog2 != null) {
            return dialog2;
        }
        AlertDialog alertDialogCreate = new AlertDialog$Builder((Context) ew3.k(v())).create();
        this.x0 = alertDialogCreate;
        return alertDialogCreate;
    }

    public void Z1(qt1 qt1Var, String str) {
        super.Z1(qt1Var, str);
    }

    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface$OnCancelListener dialogInterface$OnCancelListener = this.w0;
        if (dialogInterface$OnCancelListener != null) {
            dialogInterface$OnCancelListener.onCancel(dialogInterface);
        }
    }
}
