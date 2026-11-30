package androidx.room;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MultiInstanceInvalidationService$a extends RemoteCallbackList {
    public final /* synthetic */ MultiInstanceInvalidationService a;

    public MultiInstanceInvalidationService$a(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.a = multiInstanceInvalidationService;
    }

    public void a(a aVar, Object obj) {
        HashMap map = this.a.b;
        Integer num = (Integer) obj;
        num.intValue();
        map.remove(num);
    }

    @Override // android.os.RemoteCallbackList
    public /* bridge */ /* synthetic */ void onCallbackDied(IInterface iInterface, Object obj) {
        a((a) iInterface, obj);
    }
}
