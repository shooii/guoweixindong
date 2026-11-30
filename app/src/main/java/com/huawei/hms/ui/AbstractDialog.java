package com.huawei.hms.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.AlertDialog$Builder;
import android.content.Context;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.UIUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class AbstractDialog {
    private Activity a;
    private AlertDialog b;
    private AbstractDialog$Callback c;

    public void cancel() {
        AlertDialog alertDialog = this.b;
        if (alertDialog != null) {
            alertDialog.cancel();
        }
    }

    public void dismiss() {
        AlertDialog alertDialog = this.b;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.b.dismiss();
    }

    public void fireCancel() {
        AbstractDialog$Callback abstractDialog$Callback = this.c;
        if (abstractDialog$Callback != null) {
            abstractDialog$Callback.onCancel(this);
        }
    }

    public void fireDoWork() {
        AbstractDialog$Callback abstractDialog$Callback = this.c;
        if (abstractDialog$Callback != null) {
            abstractDialog$Callback.onDoWork(this);
        }
    }

    public Activity getActivity() {
        return this.a;
    }

    public int getDialogThemeId() {
        return UIUtil.getDialogThemeId(getActivity());
    }

    public AlertDialog onCreateDialog(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getActivity(), getDialogThemeId());
        String strOnGetTitleString = onGetTitleString(activity);
        if (strOnGetTitleString != null) {
            alertDialog$Builder.setTitle(strOnGetTitleString);
        }
        String strOnGetMessageString = onGetMessageString(activity);
        if (strOnGetMessageString != null) {
            alertDialog$Builder.setMessage(strOnGetMessageString);
        }
        String strOnGetPositiveButtonString = onGetPositiveButtonString(activity);
        if (strOnGetPositiveButtonString != null) {
            alertDialog$Builder.setPositiveButton(strOnGetPositiveButtonString, new AbstractDialog$a(this));
        }
        String strOnGetNegativeButtonString = onGetNegativeButtonString(activity);
        if (strOnGetNegativeButtonString != null) {
            alertDialog$Builder.setNegativeButton(strOnGetNegativeButtonString, new AbstractDialog$b(this));
        }
        return alertDialog$Builder.create();
    }

    public abstract String onGetMessageString(Context context);

    public abstract String onGetNegativeButtonString(Context context);

    public abstract String onGetPositiveButtonString(Context context);

    public abstract String onGetTitleString(Context context);

    public void setMessage(CharSequence charSequence) {
        AlertDialog alertDialog = this.b;
        if (alertDialog != null) {
            alertDialog.setMessage(charSequence);
        }
    }

    public void setTitle(CharSequence charSequence) {
        AlertDialog alertDialog = this.b;
        if (alertDialog != null) {
            alertDialog.setTitle(charSequence);
        }
    }

    public void show(Activity activity, AbstractDialog$Callback abstractDialog$Callback) {
        this.a = activity;
        this.c = abstractDialog$Callback;
        if (activity == null || activity.isFinishing()) {
            HMSLog.e("AbstractDialog", "In show, The activity is null or finishing.");
            return;
        }
        AlertDialog alertDialogOnCreateDialog = onCreateDialog(this.a);
        this.b = alertDialogOnCreateDialog;
        alertDialogOnCreateDialog.setCanceledOnTouchOutside(false);
        this.b.setOnCancelListener(new AbstractDialog$c(this));
        this.b.setOnKeyListener(new AbstractDialog$d(this));
        UIUtil.enableFocusedForButtonsInTV(this.b);
        this.b.show();
    }
}
