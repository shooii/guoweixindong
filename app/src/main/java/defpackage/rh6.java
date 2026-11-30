package defpackage;

import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class rh6 extends mi6 {
    public rh6() {
        super(null);
    }

    @Override // defpackage.mi6
    public final void a() {
        if (!j()) {
            for (int i = 0; i < c(); i++) {
                ((pa6) ((uh6) g(i)).a()).r();
            }
            Iterator it = d().iterator();
            while (it.hasNext()) {
                ((pa6) ((Map$Entry) it.next()).getKey()).r();
            }
        }
        super.a();
    }
}
