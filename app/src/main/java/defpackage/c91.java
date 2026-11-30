package defpackage;

import android.app.AlertDialog;
import android.app.AlertDialog$Builder;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.DialogInterface$OnCancelListener;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c91 extends DialogFragment {
    public Dialog a;
    public DialogInterface$OnCancelListener b;
    public Dialog c;

    public static c91 a(Dialog dialog, DialogInterface$OnCancelListener dialogInterface$OnCancelListener) {
        c91 c91Var = new c91();
        Dialog dialog2 = (Dialog) ew3.l(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        c91Var.a = dialog2;
        if (dialogInterface$OnCancelListener != null) {
            c91Var.b = dialogInterface$OnCancelListener;
        }
        return c91Var;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface$OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface$OnCancelListener dialogInterface$OnCancelListener = this.b;
        if (dialogInterface$OnCancelListener != null) {
            dialogInterface$OnCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.a;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        Dialog dialog2 = this.c;
        if (dialog2 != null) {
            return dialog2;
        }
        AlertDialog alertDialogCreate = new AlertDialog$Builder((Context) ew3.k(getActivity())).create();
        this.c = alertDialogCreate;
        return alertDialogCreate;
    }

    @Override // android.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
