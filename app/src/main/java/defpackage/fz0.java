package defpackage;

import android.os.Handler$Callback;
import android.os.Message;
import com.bluetrum.devicemanager.DeviceCommManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class fz0 implements Handler$Callback {
    public final /* synthetic */ DeviceCommManager a;

    public /* synthetic */ fz0(DeviceCommManager deviceCommManager) {
        this.a = deviceCommManager;
    }

    @Override // android.os.Handler$Callback
    public final boolean handleMessage(Message message) {
        return this.a.a(message);
    }
}
