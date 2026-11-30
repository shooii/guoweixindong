package defpackage;

import android.content.Context;
import android.view.ActionProvider;
import android.view.ActionProvider$VisibilityListener;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yw2$b extends yw2$a implements ActionProvider$VisibilityListener {
    public q2$b f;
    public final /* synthetic */ yw2 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yw2$b(yw2 yw2Var, Context context, ActionProvider actionProvider) {
        super(yw2Var, context, actionProvider);
        this.g = yw2Var;
    }

    @Override // defpackage.q2
    public boolean b() {
        return this.d.isVisible();
    }

    @Override // defpackage.q2
    public View c(MenuItem menuItem) {
        return this.d.onCreateActionView(menuItem);
    }

    @Override // defpackage.q2
    public boolean f() {
        return this.d.overridesItemVisibility();
    }

    @Override // defpackage.q2
    public void i(q2$b q2_b) {
        this.f = q2_b;
        ActionProvider actionProvider = this.d;
        if (q2_b == null) {
            this = null;
        }
        actionProvider.setVisibilityListener(this);
    }

    @Override // android.view.ActionProvider$VisibilityListener
    public void onActionProviderVisibilityChanged(boolean z) {
        q2$b q2_b = this.f;
        if (q2_b != null) {
            q2_b.onActionProviderVisibilityChanged(z);
        }
    }
}
