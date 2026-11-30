package defpackage;

import android.content.res.Resources;
import android.content.res.Resources$Theme;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable$ConstantState;
import android.graphics.drawable.VectorDrawable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class q85$i extends Drawable$ConstantState {
    public final Drawable$ConstantState a;

    public q85$i(Drawable$ConstantState drawable$ConstantState) {
        this.a = drawable$ConstantState;
    }

    @Override // android.graphics.drawable.Drawable$ConstantState
    public boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable$ConstantState
    public int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable() {
        q85 q85Var = new q85();
        q85Var.a = (VectorDrawable) this.a.newDrawable();
        return q85Var;
    }

    @Override // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable(Resources resources) {
        q85 q85Var = new q85();
        q85Var.a = (VectorDrawable) this.a.newDrawable(resources);
        return q85Var;
    }

    @Override // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable(Resources resources, Resources$Theme resources$Theme) {
        q85 q85Var = new q85();
        q85Var.a = (VectorDrawable) this.a.newDrawable(resources, resources$Theme);
        return q85Var;
    }
}
