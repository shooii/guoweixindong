package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.Window$Callback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class hi2 {
    public static boolean a(View view, KeyEvent keyEvent) {
        return va5.h(view, keyEvent);
    }

    public static boolean b(hi2$a hi2_a, View view, Window$Callback window$Callback, KeyEvent keyEvent) {
        if (hi2_a == null) {
            return false;
        }
        return hi2_a.l(keyEvent);
    }
}
