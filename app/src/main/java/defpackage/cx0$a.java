package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cx0$a implements kw1 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ iy$a b;

    public cx0$a(boolean z, iy$a iy_a) {
        this.a = z;
        this.b = iy_a;
    }

    @Override // defpackage.kw1
    public void a(Throwable th) {
        boolean z = th instanceof TimeoutException;
        iy$a iy_a = this.b;
        if (z) {
            iy_a.f(th);
        } else {
            iy_a.c(Collections.EMPTY_LIST);
        }
    }

    public void b(List list) {
        hw3.g(list);
        ArrayList arrayList = new ArrayList(list);
        if (this.a) {
            arrayList.removeAll(Collections.singleton(null));
        }
        this.b.c(arrayList);
    }

    @Override // defpackage.kw1
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        b((List) obj);
    }
}
