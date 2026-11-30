package defpackage;

import android.content.Context;
import android.view.ActionProvider;
import android.view.SubMenu;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yw2$a extends q2 {
    public final ActionProvider d;
    public final /* synthetic */ yw2 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yw2$a(yw2 yw2Var, Context context, ActionProvider actionProvider) {
        super(context);
        this.e = yw2Var;
        this.d = actionProvider;
    }

    @Override // defpackage.q2
    public boolean a() {
        return this.d.hasSubMenu();
    }

    @Override // defpackage.q2
    public boolean d() {
        return this.d.onPerformDefaultAction();
    }

    @Override // defpackage.q2
    public void e(SubMenu subMenu) {
        this.d.onPrepareSubMenu(this.e.d(subMenu));
    }
}
