package defpackage;

import android.content.res.Resources;
import android.content.res.Resources$Theme;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable$ConstantState;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ea$d extends Drawable$ConstantState {
    public final Drawable$ConstantState a;

    public ea$d(Drawable$ConstantState drawable$ConstantState) {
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
        ea eaVar = new ea();
        Drawable drawableNewDrawable = this.a.newDrawable();
        eaVar.a = drawableNewDrawable;
        drawableNewDrawable.setCallback(eaVar.h);
        return eaVar;
    }

    @Override // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable(Resources resources) {
        ea eaVar = new ea();
        Drawable drawableNewDrawable = this.a.newDrawable(resources);
        eaVar.a = drawableNewDrawable;
        drawableNewDrawable.setCallback(eaVar.h);
        return eaVar;
    }

    @Override // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable(Resources resources, Resources$Theme resources$Theme) {
        ea eaVar = new ea();
        Drawable drawableNewDrawable = this.a.newDrawable(resources, resources$Theme);
        eaVar.a = drawableNewDrawable;
        drawableNewDrawable.setCallback(eaVar.h);
        return eaVar;
    }
}
