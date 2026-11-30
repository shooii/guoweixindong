package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class co {
    public final Context a;
    public sh4 b;
    public sh4 c;

    public co(Context context) {
        this.a = context;
    }

    public final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof vr4)) {
            return menuItem;
        }
        vr4 vr4Var = (vr4) menuItem;
        sh4 sh4Var = this.b;
        if (sh4Var == null) {
            sh4Var = new sh4();
            this.b = sh4Var;
        }
        MenuItem menuItem2 = (MenuItem) sh4Var.get(vr4Var);
        if (menuItem2 != null) {
            return menuItem2;
        }
        yw2 yw2Var = new yw2(this.a, vr4Var);
        this.b.put(vr4Var, yw2Var);
        return yw2Var;
    }

    public final void e() {
        sh4 sh4Var = this.b;
        if (sh4Var != null) {
            sh4Var.clear();
        }
        sh4 sh4Var2 = this.c;
        if (sh4Var2 != null) {
            sh4Var2.clear();
        }
    }

    public final void f(int i) {
        if (this.b == null) {
            return;
        }
        int i2 = 0;
        while (i2 < this.b.size()) {
            if (((vr4) this.b.f(i2)).getGroupId() == i) {
                this.b.h(i2);
                i2--;
            }
            i2++;
        }
    }

    public final void g(int i) {
        if (this.b == null) {
            return;
        }
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            if (((vr4) this.b.f(i2)).getItemId() == i) {
                this.b.h(i2);
                return;
            }
        }
    }

    public final SubMenu d(SubMenu subMenu) {
        return subMenu;
    }
}
