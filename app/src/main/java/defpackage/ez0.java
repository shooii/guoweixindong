package defpackage;

import com.bluetrum.devicemanager.DeviceCommManager;
import com.bluetrum.devicemanager.DeviceCommManager$RequestCallback;
import com.bluetrum.devicemanager.cmd.Request;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ez0 implements Runnable {
    public final /* synthetic */ DeviceCommManager$RequestCallback a;
    public final /* synthetic */ Request b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ez0(DeviceCommManager$RequestCallback deviceCommManager$RequestCallback, Request request, Object obj) {
        this.a = deviceCommManager$RequestCallback;
        this.b = request;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DeviceCommManager.a(this.a, this.b, this.c);
    }
}
