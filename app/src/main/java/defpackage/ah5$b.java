package defpackage;

import android.view.KeyboardShortcutGroup;
import android.view.Menu;
import android.view.Window$Callback;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ah5$b {
    public static void a(Window$Callback window$Callback, List<KeyboardShortcutGroup> list, Menu menu, int i) {
        window$Callback.onProvideKeyboardShortcuts(list, menu, i);
    }
}
