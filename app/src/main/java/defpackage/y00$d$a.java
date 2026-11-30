package defpackage;

import android.hardware.camera2.TotalCaptureResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class y00$d$a implements y00$e {
    public final /* synthetic */ y00$d a;

    public y00$d$a(y00$d y00_d) {
        this.a = y00_d;
    }

    public static /* synthetic */ Boolean d(List list) {
        return Boolean.valueOf(list.contains(Boolean.TRUE));
    }

    @Override // defpackage.y00$e
    public yl2 a(TotalCaptureResult totalCaptureResult) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.a.h.iterator();
        while (it.hasNext()) {
            arrayList.add(((y00$e) it.next()).a(totalCaptureResult));
        }
        return vw1.x(vw1.k(arrayList), new h10(), b70.a());
    }

    @Override // defpackage.y00$e
    public boolean b() {
        Iterator it = this.a.h.iterator();
        while (it.hasNext()) {
            if (((y00$e) it.next()).b()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.y00$e
    public void c() {
        Iterator it = this.a.h.iterator();
        while (it.hasNext()) {
            ((y00$e) it.next()).c();
        }
    }
}
