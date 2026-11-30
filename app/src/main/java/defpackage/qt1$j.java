package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qt1$j extends x2 {
    @Override // defpackage.x2
    public /* bridge */ /* synthetic */ Intent a(Context context, Object obj) {
        return d(context, (fa2) obj);
    }

    @Override // defpackage.x2
    public /* bridge */ /* synthetic */ Object c(int i, Intent intent) {
        return e(i, intent);
    }

    public Intent d(Context context, fa2 fa2Var) {
        Bundle bundleExtra;
        Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
        Intent intentA = fa2Var.a();
        if (intentA != null && (bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
            intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            if (intentA.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                fa2Var = new fa2$a(fa2Var.d()).b(null).c(fa2Var.c(), fa2Var.b()).a();
            }
        }
        intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", fa2Var);
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
        }
        return intent;
    }

    public v2 e(int i, Intent intent) {
        return new v2(i, intent);
    }
}
