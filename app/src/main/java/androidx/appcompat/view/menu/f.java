package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.content.DialogInterface$OnClickListener;
import android.content.DialogInterface$OnDismissListener;
import android.content.DialogInterface$OnKeyListener;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.KeyEvent$DispatcherState;
import android.view.View;
import android.view.Window;
import android.view.WindowManager$LayoutParams;
import androidx.appcompat.app.a$a;
import defpackage.y14;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f implements DialogInterface$OnKeyListener, DialogInterface$OnClickListener, DialogInterface$OnDismissListener, i$a {
    public e a;
    public androidx.appcompat.app.a b;
    public c c;
    public i$a d;

    public f(e eVar) {
        this.a = eVar;
    }

    public void a() {
        androidx.appcompat.app.a aVar = this.b;
        if (aVar != null) {
            aVar.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.i$a
    public void b(e eVar, boolean z) {
        if (z || eVar == this.a) {
            a();
        }
        i$a i_a = this.d;
        if (i_a != null) {
            i_a.b(eVar, z);
        }
    }

    @Override // androidx.appcompat.view.menu.i$a
    public boolean c(e eVar) {
        i$a i_a = this.d;
        if (i_a != null) {
            return i_a.c(eVar);
        }
        return false;
    }

    public void d(IBinder iBinder) {
        e eVar = this.a;
        a$a a_a = new a$a(eVar.u());
        c cVar = new c(a_a.getContext(), y14.j);
        this.c = cVar;
        cVar.d(this);
        this.a.b(this.c);
        a_a.a(this.c.a(), this);
        View viewY = eVar.y();
        if (viewY != null) {
            a_a.c(viewY);
        } else {
            a_a.d(eVar.w()).setTitle(eVar.x());
        }
        a_a.e(this);
        androidx.appcompat.app.a aVarCreate = a_a.create();
        this.b = aVarCreate;
        aVarCreate.setOnDismissListener(this);
        WindowManager$LayoutParams attributes = this.b.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.b.show();
    }

    @Override // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.a.L((g) this.c.a().getItem(i), 0);
    }

    @Override // android.content.DialogInterface$OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.c.b(this.a, true);
    }

    @Override // android.content.DialogInterface$OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent$DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent$DispatcherState keyDispatcherState2;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.a.e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.a.performShortcut(i, keyEvent, 0);
    }
}
