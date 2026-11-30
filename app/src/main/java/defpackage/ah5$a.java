package defpackage;

import android.view.ActionMode;
import android.view.ActionMode$Callback;
import android.view.SearchEvent;
import android.view.Window$Callback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ah5$a {
    public static boolean a(Window$Callback window$Callback, SearchEvent searchEvent) {
        return window$Callback.onSearchRequested(searchEvent);
    }

    public static ActionMode b(Window$Callback window$Callback, ActionMode$Callback actionMode$Callback, int i) {
        return window$Callback.onWindowStartingActionMode(actionMode$Callback, i);
    }
}
