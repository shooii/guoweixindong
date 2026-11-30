package defpackage;

import com.bluetrum.devicemanager.DeviceCommManager;
import com.bluetrum.devicemanager.cmd.Response;
import java.util.Map$Entry;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class cz0 implements Predicate {
    public final /* synthetic */ Response a;

    public /* synthetic */ cz0(Response response) {
        this.a = response;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return DeviceCommManager.a(this.a, (Map$Entry) obj);
    }
}
