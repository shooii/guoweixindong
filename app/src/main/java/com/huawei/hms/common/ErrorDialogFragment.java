package com.huawei.hms.common;

import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.DialogInterface;
import android.content.DialogInterface$OnCancelListener;
import android.os.Bundle;
import com.huawei.hms.common.internal.Preconditions;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ErrorDialogFragment extends DialogFragment {
    private Dialog a = null;
    private DialogInterface$OnCancelListener b = null;

    public static ErrorDialogFragment newInstance(Dialog dialog, DialogInterface$OnCancelListener dialogInterface$OnCancelListener) {
        Preconditions.checkNotNull(dialog, "Dialog cannot be null!");
        ErrorDialogFragment errorDialogFragment = new ErrorDialogFragment();
        errorDialogFragment.a = dialog;
        dialog.setOnCancelListener(null);
        errorDialogFragment.a.setOnDismissListener(null);
        if (dialogInterface$OnCancelListener != null) {
            errorDialogFragment.b = dialogInterface$OnCancelListener;
        }
        return errorDialogFragment;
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
        if (this.a == null) {
            setShowsDialog(false);
        }
        return this.a;
    }

    @Override // android.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        Preconditions.checkNotNull(fragmentManager, "FragmentManager cannot be null!");
        super.show(fragmentManager, str);
    }

    public static ErrorDialogFragment newInstance(Dialog dialog) {
        return newInstance(dialog, null);
    }
}
