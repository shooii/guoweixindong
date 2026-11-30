package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class lg0 {
    public static void a(View view, Runnable runnable) {
        b(view, runnable);
    }

    public static void b(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }
}
