package defpackage;

import android.R$attr;
import android.R$drawable;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.AlertDialog$Builder;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface$OnCancelListener;
import android.content.DialogInterface$OnClickListener;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ky1 extends ly1 {
    public String c;
    public static final Object e = new Object();
    public static final ky1 f = new ky1();
    public static final int d = ly1.a;

    public static ky1 m() {
        return f;
    }

    @Override // defpackage.ly1
    public Intent b(Context context, int i, String str) {
        return super.b(context, i, str);
    }

    @Override // defpackage.ly1
    public PendingIntent c(Context context, int i, int i2) {
        return super.c(context, i, i2);
    }

    @Override // defpackage.ly1
    public final String e(int i) {
        return super.e(i);
    }

    @Override // defpackage.ly1
    public int g(Context context) {
        return super.g(context);
    }

    @Override // defpackage.ly1
    public int h(Context context, int i) {
        return super.h(context, i);
    }

    @Override // defpackage.ly1
    public final boolean j(int i) {
        return super.j(i);
    }

    public Dialog k(Activity activity, int i, int i2, DialogInterface$OnCancelListener dialogInterface$OnCancelListener) {
        return p(activity, i, ut5.b(activity, b(activity, i, "d"), i2), dialogInterface$OnCancelListener, null);
    }

    public PendingIntent l(Context context, hi0 hi0Var) {
        return hi0Var.d() ? hi0Var.c() : c(context, hi0Var.a(), 0);
    }

    public boolean n(Activity activity, int i, int i2, DialogInterface$OnCancelListener dialogInterface$OnCancelListener) {
        Dialog dialogK = k(activity, i, i2, dialogInterface$OnCancelListener);
        if (dialogK == null) {
            return false;
        }
        s(activity, dialogK, "GooglePlayServicesErrorDialog", dialogInterface$OnCancelListener);
        return true;
    }

    public void o(Context context, int i) {
        t(context, i, null, d(context, i, 0, "n"));
    }

    public final Dialog p(Context context, int i, ut5 ut5Var, DialogInterface$OnCancelListener dialogInterface$OnCancelListener, DialogInterface$OnClickListener dialogInterface$OnClickListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.alertDialogTheme, typedValue, true);
        AlertDialog$Builder alertDialog$Builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog$Builder(context, 5) : null;
        if (alertDialog$Builder == null) {
            alertDialog$Builder = new AlertDialog$Builder(context);
        }
        alertDialog$Builder.setMessage(os5.c(context, i));
        if (dialogInterface$OnCancelListener != null) {
            alertDialog$Builder.setOnCancelListener(dialogInterface$OnCancelListener);
        }
        String strB = os5.b(context, i);
        DialogInterface$OnClickListener dialogInterface$OnClickListener2 = ut5Var;
        if (strB != null) {
            if (ut5Var == null) {
                dialogInterface$OnClickListener2 = dialogInterface$OnClickListener;
            }
            alertDialog$Builder.setPositiveButton(strB, dialogInterface$OnClickListener2);
        }
        String strF = os5.f(context, i);
        if (strF != null) {
            alertDialog$Builder.setTitle(strF);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i)), new IllegalArgumentException());
        return alertDialog$Builder.create();
    }

    public final Dialog q(Activity activity, DialogInterface$OnCancelListener dialogInterface$OnCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, R$attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.setView(progressBar);
        alertDialog$Builder.setMessage(os5.c(activity, 18));
        alertDialog$Builder.setPositiveButton("", (DialogInterface$OnClickListener) null);
        AlertDialog alertDialogCreate = alertDialog$Builder.create();
        s(activity, alertDialogCreate, "GooglePlayServicesUpdatingDialog", dialogInterface$OnCancelListener);
        return alertDialogCreate;
    }

    public final ns5 r(Context context, ms5 ms5Var) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        ns5 ns5Var = new ns5(ms5Var);
        su5.j(context, ns5Var, intentFilter);
        ns5Var.a(context);
        if (i(context, "com.google.android.gms")) {
            return ns5Var;
        }
        ms5Var.a();
        ns5Var.b();
        return null;
    }

    public final void s(Activity activity, Dialog dialog, String str, DialogInterface$OnCancelListener dialogInterface$OnCancelListener) {
        try {
            if (activity instanceof bt1) {
                sr4.a2(dialog, dialogInterface$OnCancelListener).Z1(((bt1) activity).c0(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        c91.a(dialog, dialogInterface$OnCancelListener).show(activity.getFragmentManager(), str);
    }

    public final void t(Context context, int i, String str, PendingIntent pendingIntent) {
        int i2;
        String str2;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i), null), new IllegalArgumentException());
        if (i == 18) {
            u(context);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strE = os5.e(context, i);
        String strD = os5.d(context, i);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) ew3.k(context.getSystemService(RemoteMessageConst.NOTIFICATION));
        h53$d h53_dP = new h53$d(context).k(true).e(true).i(strE).p(new h53$b().h(strD));
        if (w01.b(context)) {
            ew3.m(vt3.c());
            h53_dP.o(context.getApplicationInfo().icon).m(2);
            if (w01.c(context)) {
                h53_dP.a(w04.a, resources.getString(f24.o), pendingIntent);
            } else {
                h53_dP.g(pendingIntent);
            }
        } else {
            h53_dP.o(R$drawable.stat_sys_warning).q(resources.getString(f24.h)).r(System.currentTimeMillis()).g(pendingIntent).h(strD);
        }
        if (vt3.f()) {
            ew3.m(vt3.f());
            synchronized (e) {
                str2 = this.c;
            }
            if (str2 == null) {
                str2 = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String string = context.getResources().getString(f24.g);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
                } else if (!string.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(string);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            h53_dP.f(str2);
        }
        Notification notificationB = h53_dP.b();
        if (i == 1 || i == 2 || i == 3) {
            py1.b.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, notificationB);
    }

    public final void u(Context context) {
        new kt5(this, context).sendEmptyMessageDelayed(1, 120000L);
    }

    public final boolean v(Activity activity, qk2 qk2Var, int i, int i2, DialogInterface$OnCancelListener dialogInterface$OnCancelListener) {
        Dialog dialogP = p(activity, i, ut5.c(qk2Var, b(activity, i, "d"), 2), dialogInterface$OnCancelListener, null);
        if (dialogP == null) {
            return false;
        }
        s(activity, dialogP, "GooglePlayServicesErrorDialog", dialogInterface$OnCancelListener);
        return true;
    }

    public final boolean w(Context context, hi0 hi0Var, int i) {
        PendingIntent pendingIntentL;
        if (w92.a(context) || (pendingIntentL = l(context, hi0Var)) == null) {
            return false;
        }
        t(context, hi0Var.a(), null, PendingIntent.getActivity(context, 0, GoogleApiActivity.a(context, pendingIntentL, i, true), vu5.a | 134217728));
        return true;
    }
}
