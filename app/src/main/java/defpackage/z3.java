package defpackage;

import android.hardware.camera2.params.SessionConfiguration;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class z3 implements i40 {
    public final List a;

    public z3(List list) {
        this.a = list;
    }

    @Override // defpackage.i40
    public i40$a a(SessionConfiguration sessionConfiguration) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            i40$a i40_aA = ((i40) it.next()).a(sessionConfiguration);
            if (i40_aA.a() != 0) {
                return i40_aA;
            }
        }
        return new i40$a(0, 0, 0L);
    }
}
