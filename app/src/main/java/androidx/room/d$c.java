package androidx.room;

import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d$c implements Runnable {
    public final /* synthetic */ d a;

    public d$c(d dVar) {
        this.a = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            d dVar = this.a;
            b bVar = dVar.f;
            if (bVar != null) {
                dVar.c = bVar.k(dVar.h, dVar.b);
                d dVar2 = this.a;
                dVar2.d.a(dVar2.e);
            }
        } catch (RemoteException e) {
            Log.w("ROOM", "Cannot register multi-instance invalidation callback", e);
        }
    }
}
