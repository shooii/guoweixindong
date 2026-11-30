package defpackage;

import android.view.Menu;
import android.view.MenuItem;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ob$g implements p2$a {
    public p2$a a;
    public final /* synthetic */ ob b;

    public ob$g(ob obVar, p2$a p2_a) {
        this.b = obVar;
        this.a = p2_a;
    }

    @Override // defpackage.p2$a
    public boolean a(p2 p2Var, MenuItem menuItem) {
        return this.a.a(p2Var, menuItem);
    }

    @Override // defpackage.p2$a
    public void b(p2 p2Var) {
        this.a.b(p2Var);
        ob obVar = this.b;
        if (obVar.w != null) {
            obVar.l.getDecorView().removeCallbacks(this.b.x);
        }
        ob obVar2 = this.b;
        if (obVar2.v != null) {
            obVar2.h0();
            ob obVar3 = this.b;
            obVar3.y = va5.e(obVar3.v).b(BitmapDescriptorFactory.HUE_RED);
            this.b.y.g(new ob$g$a(this));
        }
        ob obVar4 = this.b;
        hb hbVar = obVar4.n;
        if (hbVar != null) {
            hbVar.d(obVar4.u);
        }
        ob obVar5 = this.b;
        obVar5.u = null;
        va5.a0(obVar5.B);
        this.b.b1();
    }

    @Override // defpackage.p2$a
    public boolean c(p2 p2Var, Menu menu) {
        return this.a.c(p2Var, menu);
    }

    @Override // defpackage.p2$a
    public boolean d(p2 p2Var, Menu menu) {
        va5.a0(this.b.B);
        return this.a.d(p2Var, menu);
    }
}
