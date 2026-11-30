package defpackage;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable$ConstantState;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class o84$b extends Drawable$ConstantState {
    public ts2 a;
    public boolean b;

    public o84$b(o84$b o84_b) {
        this.a = (ts2) o84_b.a.getConstantState().newDrawable();
        this.b = o84_b.b;
    }

    public o84 a() {
        return new o84(new o84$b(this), null);
    }

    @Override // android.graphics.drawable.Drawable$ConstantState
    public int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable$ConstantState
    public /* bridge */ /* synthetic */ Drawable newDrawable() {
        return a();
    }

    public o84$b(ts2 ts2Var) {
        this.a = ts2Var;
        this.b = false;
    }
}
