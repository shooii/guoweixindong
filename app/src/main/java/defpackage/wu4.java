package defpackage;

import android.view.Surface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class wu4 extends lu4$c {
    public final List a;

    public wu4(List list) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.addAll(list);
    }

    public static lu4$c y(lu4$c... lu4_cArr) {
        return new wu4(Arrays.asList(lu4_cArr));
    }

    @Override // defpackage.lu4$c
    public void q(lu4 lu4Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((lu4$c) it.next()).q(lu4Var);
        }
    }

    @Override // defpackage.lu4$c
    public void r(lu4 lu4Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((lu4$c) it.next()).r(lu4Var);
        }
    }

    @Override // defpackage.lu4$c
    public void s(lu4 lu4Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((lu4$c) it.next()).s(lu4Var);
        }
    }

    @Override // defpackage.lu4$c
    public void t(lu4 lu4Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((lu4$c) it.next()).t(lu4Var);
        }
    }

    @Override // defpackage.lu4$c
    public void u(lu4 lu4Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((lu4$c) it.next()).u(lu4Var);
        }
    }

    @Override // defpackage.lu4$c
    public void v(lu4 lu4Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((lu4$c) it.next()).v(lu4Var);
        }
    }

    @Override // defpackage.lu4$c
    public void w(lu4 lu4Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((lu4$c) it.next()).w(lu4Var);
        }
    }

    @Override // defpackage.lu4$c
    public void x(lu4 lu4Var, Surface surface) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((lu4$c) it.next()).x(lu4Var, surface);
        }
    }
}
