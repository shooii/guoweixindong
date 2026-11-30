package defpackage;

import android.view.ContentInfo;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class va5$o {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static fk0 b(View view, fk0 fk0Var) {
        ContentInfo contentInfoF = fk0Var.f();
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoF);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent == contentInfoF ? fk0Var : fk0.g(contentInfoPerformReceiveContent);
    }

    public static void c(View view, String[] strArr, fm3 fm3Var) {
        if (fm3Var == null) {
            view.setOnReceiveContentListener(strArr, null);
        } else {
            view.setOnReceiveContentListener(strArr, new va5$p(fm3Var));
        }
    }
}
