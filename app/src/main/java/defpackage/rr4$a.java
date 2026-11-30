package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.ActionMode$Callback;
import android.view.Menu;
import android.view.MenuItem;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class rr4$a implements p2$a {
    public final ActionMode$Callback a;
    public final Context b;
    public final ArrayList c = new ArrayList();
    public final sh4 d = new sh4();

    public rr4$a(Context context, ActionMode$Callback actionMode$Callback) {
        this.b = context;
        this.a = actionMode$Callback;
    }

    @Override // defpackage.p2$a
    public boolean a(p2 p2Var, MenuItem menuItem) {
        return this.a.onActionItemClicked(e(p2Var), new yw2(this.b, (vr4) menuItem));
    }

    @Override // defpackage.p2$a
    public void b(p2 p2Var) {
        this.a.onDestroyActionMode(e(p2Var));
    }

    @Override // defpackage.p2$a
    public boolean c(p2 p2Var, Menu menu) {
        return this.a.onCreateActionMode(e(p2Var), f(menu));
    }

    @Override // defpackage.p2$a
    public boolean d(p2 p2Var, Menu menu) {
        return this.a.onPrepareActionMode(e(p2Var), f(menu));
    }

    public ActionMode e(p2 p2Var) {
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            rr4 rr4Var = (rr4) this.c.get(i);
            if (rr4Var != null && rr4Var.b == p2Var) {
                return rr4Var;
            }
        }
        rr4 rr4Var2 = new rr4(this.b, p2Var);
        this.c.add(rr4Var2);
        return rr4Var2;
    }

    public final Menu f(Menu menu) {
        Menu menu2 = (Menu) this.d.get(menu);
        if (menu2 != null) {
            return menu2;
        }
        cx2 cx2Var = new cx2(this.b, (tr4) menu);
        this.d.put(menu, cx2Var);
        return cx2Var;
    }
}
