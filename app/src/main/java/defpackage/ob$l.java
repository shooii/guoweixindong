package defpackage;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ob$l {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, ob obVar) {
        Objects.requireNonNull(obVar);
        rb rbVar = new rb(obVar);
        qb.a(obj).registerOnBackInvokedCallback(wt3.CUSTOM_ERROR_CODE_BASE, rbVar);
        return rbVar;
    }

    public static void c(Object obj, Object obj2) {
        qb.a(obj).unregisterOnBackInvokedCallback(pb.a(obj2));
    }
}
