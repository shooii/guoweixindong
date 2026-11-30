package androidx.appcompat.view.menu;

import defpackage.jh4;
import defpackage.js1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ActionMenuItemView$a extends js1 {
    public final /* synthetic */ ActionMenuItemView j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionMenuItemView$a(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.j = actionMenuItemView;
    }

    @Override // defpackage.js1
    public jh4 b() {
        ActionMenuItemView$b actionMenuItemView$b = this.j.m;
        if (actionMenuItemView$b != null) {
            return actionMenuItemView$b.a();
        }
        return null;
    }

    @Override // defpackage.js1
    public boolean c() {
        jh4 jh4VarB;
        ActionMenuItemView actionMenuItemView = this.j;
        e$b e_b = actionMenuItemView.k;
        return e_b != null && e_b.b(actionMenuItemView.h) && (jh4VarB = b()) != null && jh4VarB.a();
    }
}
