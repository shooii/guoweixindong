package defpackage;

import android.os.Build$VERSION;
import android.view.View;
import android.view.View$OnApplyWindowInsetsListener;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class va5$h$a implements View$OnApplyWindowInsetsListener {
    public gh5 a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ dl3 c;

    public va5$h$a(View view, dl3 dl3Var) {
        this.b = view;
        this.c = dl3Var;
    }

    @Override // android.view.View$OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        gh5 gh5VarU = gh5.u(windowInsets, view);
        int i = Build$VERSION.SDK_INT;
        if (i < 30) {
            va5$h.a(windowInsets, this.b);
            if (gh5VarU.equals(this.a)) {
                return this.c.a(view, gh5VarU).s();
            }
        }
        this.a = gh5VarU;
        gh5 gh5VarA = this.c.a(view, gh5VarU);
        if (i >= 30) {
            return gh5VarA.s();
        }
        va5.a0(view);
        return gh5VarA.s();
    }
}
