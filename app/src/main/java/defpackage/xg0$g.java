package defpackage;

import android.content.Intent;
import android.content.IntentSender$SendIntentException;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xg0$g extends f3 {
    public final /* synthetic */ xg0 i;

    public xg0$g(xg0 xg0Var) {
        this.i = xg0Var;
    }

    public static void p(xg0$g xg0_g, int i, IntentSender$SendIntentException intentSender$SendIntentException) {
        xg0_g.e(i, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", intentSender$SendIntentException));
    }

    public static void q(xg0$g xg0_g, int i, x2$a x2_a) {
        xg0_g.f(i, x2_a.a());
    }

    @Override // defpackage.f3
    public void i(int i, x2 x2Var, Object obj, u2 u2Var) {
        Bundle bundleExtra;
        int i2;
        x2Var.getClass();
        xg0 xg0Var = this.i;
        x2$a x2_aB = x2Var.b(xg0Var, obj);
        if (x2_aB != null) {
            new Handler(Looper.getMainLooper()).post(new zg0(this, i, x2_aB));
            return;
        }
        Intent intentA = x2Var.a(xg0Var, obj);
        if (intentA.getExtras() != null) {
            Bundle extras = intentA.getExtras();
            extras.getClass();
            if (extras.getClassLoader() == null) {
                intentA.setExtrasClassLoader(xg0Var.getClassLoader());
            }
        }
        if (intentA.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleExtra = null;
        }
        Bundle bundle = bundleExtra;
        if (nc2.a("androidx.activity.result.contract.action.REQUEST_PERMISSIONS", intentA.getAction())) {
            String[] stringArrayExtra = intentA.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            s2.l(xg0Var, stringArrayExtra, i);
            return;
        }
        if (!nc2.a("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST", intentA.getAction())) {
            s2.m(xg0Var, intentA, i, bundle);
            return;
        }
        fa2 fa2Var = (fa2) intentA.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            fa2Var.getClass();
            i2 = i;
            try {
                s2.n(xg0Var, fa2Var.d(), i2, fa2Var.a(), fa2Var.b(), fa2Var.c(), 0, bundle);
            } catch (IntentSender$SendIntentException e) {
                e = e;
                new Handler(Looper.getMainLooper()).post(new ah0(this, i2, e));
            }
        } catch (IntentSender$SendIntentException e2) {
            e = e2;
            i2 = i;
        }
    }
}
