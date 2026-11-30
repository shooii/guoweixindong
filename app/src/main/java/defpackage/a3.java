package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a3 extends x2 {
    public static final a3$a a = new a3$a(null);

    @Override // defpackage.x2
    public /* bridge */ /* synthetic */ Intent a(Context context, Object obj) {
        return d(context, (ht3) obj);
    }

    @Override // defpackage.x2
    public /* bridge */ /* synthetic */ x2$a b(Context context, Object obj) {
        return e(context, (ht3) obj);
    }

    @Override // defpackage.x2
    public /* bridge */ /* synthetic */ Object c(int i, Intent intent) {
        return f(i, intent);
    }

    public Intent d(Context context, ht3 ht3Var) {
        context.getClass();
        ht3Var.getClass();
        a3$a a3_a = a;
        if (a3_a.d()) {
            Intent intent = new Intent("android.provider.action.PICK_IMAGES");
            intent.setType(a3_a.b(ht3Var.c()));
            intent.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", ht3Var.b().a());
            if (ht3Var.d()) {
                intent.putExtra("android.provider.extra.PICK_IMAGES_ACCENT_COLOR", ht3Var.a());
            }
            return intent;
        }
        if (!a3_a.c(context)) {
            Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent2.setType(a3_a.b(ht3Var.c()));
            if (intent2.getType() == null) {
                intent2.setType("*/*");
                intent2.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
            }
            return intent2;
        }
        ResolveInfo resolveInfoA = a3_a.a(context);
        if (resolveInfoA == null) {
            uk5.a("Required value was null.");
            return null;
        }
        ActivityInfo activityInfo = resolveInfoA.activityInfo;
        Intent intent3 = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
        intent3.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
        intent3.setType(a3_a.b(ht3Var.c()));
        intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", ht3Var.b().a());
        if (ht3Var.d()) {
            intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_ACCENT_COLOR", ht3Var.a());
        }
        return intent3;
    }

    public final x2$a e(Context context, ht3 ht3Var) {
        context.getClass();
        ht3Var.getClass();
        return null;
    }

    public final Uri f(int i, Intent intent) {
        if (i != -1) {
            intent = null;
        }
        if (intent == null) {
            return null;
        }
        Uri data = intent.getData();
        return data == null ? (Uri) pf0.V(y2.a.a(intent)) : data;
    }
}
