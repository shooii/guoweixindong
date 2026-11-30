package defpackage;

import android.view.ActionMode;
import android.view.ActionMode$Callback;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.Window$Callback;
import androidx.appcompat.view.menu.e;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ob$m extends ah5 {
    public boolean b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ ob e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob$m(ob obVar, Window$Callback window$Callback) {
        super(window$Callback);
        this.e = obVar;
    }

    public boolean b(Window$Callback window$Callback, KeyEvent keyEvent) {
        try {
            this.c = true;
            return window$Callback.dispatchKeyEvent(keyEvent);
        } finally {
            this.c = false;
        }
    }

    public void c(Window$Callback window$Callback) {
        try {
            this.b = true;
            window$Callback.onContentChanged();
        } finally {
            this.b = false;
        }
    }

    public void d(Window$Callback window$Callback, int i, Menu menu) {
        try {
            this.d = true;
            window$Callback.onPanelClosed(i, menu);
        } finally {
            this.d = false;
        }
    }

    @Override // defpackage.ah5, android.view.Window$Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (this.c) {
            return a().dispatchKeyEvent(keyEvent);
        }
        return this.e.f0(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // defpackage.ah5, android.view.Window$Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return super.dispatchKeyShortcutEvent(keyEvent) || this.e.E0(keyEvent.getKeyCode(), keyEvent);
    }

    public final ActionMode e(ActionMode$Callback actionMode$Callback) {
        rr4$a rr4_a = new rr4$a(this.e.k, actionMode$Callback);
        p2 p2VarV0 = this.e.V0(rr4_a);
        if (p2VarV0 != null) {
            return rr4_a.e(p2VarV0);
        }
        return null;
    }

    @Override // android.view.Window$Callback
    public void onContentChanged() {
        if (this.b) {
            a().onContentChanged();
        }
    }

    @Override // defpackage.ah5, android.view.Window$Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof e)) {
            return super.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // defpackage.ah5, android.view.Window$Callback
    public View onCreatePanelView(int i) {
        return super.onCreatePanelView(i);
    }

    @Override // defpackage.ah5, android.view.Window$Callback
    public boolean onMenuOpened(int i, Menu menu) {
        super.onMenuOpened(i, menu);
        this.e.H0(i);
        return true;
    }

    @Override // defpackage.ah5, android.view.Window$Callback
    public void onPanelClosed(int i, Menu menu) {
        if (this.d) {
            a().onPanelClosed(i, menu);
        } else {
            super.onPanelClosed(i, menu);
            this.e.I0(i);
        }
    }

    @Override // defpackage.ah5, android.view.Window$Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        e eVar = menu instanceof e ? (e) menu : null;
        if (i == 0 && eVar == null) {
            return false;
        }
        if (eVar != null) {
            eVar.a0(true);
        }
        boolean zOnPreparePanel = super.onPreparePanel(i, view, menu);
        if (eVar != null) {
            eVar.a0(false);
        }
        return zOnPreparePanel;
    }

    @Override // defpackage.ah5, android.view.Window$Callback
    public void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        e eVar;
        ob$s ob_sR0 = this.e.r0(0, true);
        if (ob_sR0 == null || (eVar = ob_sR0.j) == null) {
            super.onProvideKeyboardShortcuts(list, menu, i);
        } else {
            super.onProvideKeyboardShortcuts(list, eVar, i);
        }
    }

    @Override // defpackage.ah5, android.view.Window$Callback
    public ActionMode onWindowStartingActionMode(ActionMode$Callback actionMode$Callback, int i) {
        return (this.e.z0() && i == 0) ? e(actionMode$Callback) : super.onWindowStartingActionMode(actionMode$Callback, i);
    }

    @Override // android.view.Window$Callback
    public ActionMode onWindowStartingActionMode(ActionMode$Callback actionMode$Callback) {
        return null;
    }
}
