package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class bd {
    public static int a(Context context, int i, String str, String str2) {
        AppOpsManager appOpsManagerC = bd$b.c(context);
        int iA = bd$b.a(appOpsManagerC, str, Binder.getCallingUid(), str2);
        return iA != 0 ? iA : bd$b.a(appOpsManagerC, str, i, bd$b.b(context));
    }

    public static int b(Context context, String str, String str2) {
        return bd$a.c((AppOpsManager) bd$a.a(context, AppOpsManager.class), str, str2);
    }

    public static String c(String str) {
        return bd$a.d(str);
    }
}
