package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Build$VERSION;
import android.os.ext.SdkExtensions;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class a3$a {
    public /* synthetic */ a3$a(ts0 ts0Var) {
        this();
    }

    public final ResolveInfo a(Context context) {
        context.getClass();
        return context.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
    }

    public final String b(a3$e a3_e) {
        a3_e.getClass();
        if (a3_e instanceof a3$d) {
            return "image/*";
        }
        if (a3_e instanceof a3$c) {
            return null;
        }
        throw new a53();
    }

    public final boolean c(Context context) {
        context.getClass();
        return a(context) != null;
    }

    public final boolean d() {
        int i = Build$VERSION.SDK_INT;
        if (i >= 33) {
            return true;
        }
        return i >= 30 && SdkExtensions.getExtensionVersion(30) >= 2;
    }

    public a3$a() {
    }
}
