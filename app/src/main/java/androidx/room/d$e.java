package androidx.room;

import android.os.RemoteException;
import android.util.Log;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d$e extends c$c {
    public final /* synthetic */ d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d$e(d dVar, String[] strArr) {
        super(strArr);
        this.b = dVar;
    }

    @Override // androidx.room.c$c
    public boolean a() {
        return true;
    }

    @Override // androidx.room.c$c
    public void b(Set set) {
        if (this.b.i.get()) {
            return;
        }
        try {
            d dVar = this.b;
            b bVar = dVar.f;
            if (bVar != null) {
                bVar.i(dVar.c, (String[]) set.toArray(new String[0]));
            }
        } catch (RemoteException e) {
            Log.w("ROOM", "Cannot broadcast invalidation", e);
        }
    }
}
