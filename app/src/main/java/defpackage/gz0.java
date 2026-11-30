package defpackage;

import com.bluetrum.devicemanager.DeviceCommManager;
import com.bluetrum.devicemanager.DeviceCommManager$NotificationCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class gz0 implements Runnable {
    public final /* synthetic */ DeviceCommManager$NotificationCallback a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gz0(DeviceCommManager$NotificationCallback deviceCommManager$NotificationCallback, Object obj) {
        this.a = deviceCommManager$NotificationCallback;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DeviceCommManager.a(this.a, this.b);
    }
}
