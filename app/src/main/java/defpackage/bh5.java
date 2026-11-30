package defpackage;

import android.os.Build$VERSION;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class bh5 {
    public static ih5 a(Window window, View view) {
        return new ih5(window, view);
    }

    public static void b(Window window, boolean z) {
        if (Build$VERSION.SDK_INT >= 30) {
            bh5$b.a(window, z);
        } else {
            bh5$a.a(window, z);
        }
    }
}
