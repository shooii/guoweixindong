package defpackage;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qt1$c implements bx2 {
    public final /* synthetic */ qt1 a;

    public qt1$c(qt1 qt1Var) {
        this.a = qt1Var;
    }

    @Override // defpackage.bx2
    public void a(Menu menu) {
        this.a.I(menu);
    }

    @Override // defpackage.bx2
    public void b(Menu menu) {
        this.a.M(menu);
    }

    @Override // defpackage.bx2
    public boolean c(MenuItem menuItem) {
        return this.a.H(menuItem);
    }

    @Override // defpackage.bx2
    public void d(Menu menu, MenuInflater menuInflater) {
        this.a.A(menu, menuInflater);
    }
}
