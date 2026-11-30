package net.bitdynamic.bitdynamicapp.opus;

import defpackage.*;
import android.net.Uri;
import android.telecom.Connection;
import android.telecom.ConnectionRequest;
import android.telecom.ConnectionService;
import android.telecom.PhoneAccountHandle;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CallDetectionService extends ConnectionService {
    public static CallDetectionService a;

    public static /* bridge */ /* synthetic */ CallDetectionService$a a() {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        a = this;
    }

    @Override // android.telecom.ConnectionService
    public Connection onCreateOutgoingConnection(PhoneAccountHandle phoneAccountHandle, ConnectionRequest connectionRequest) {
        Uri address = connectionRequest.getAddress();
        if (address == null) {
            Log.e("AABB", "地址为空");
            return null;
        }
        CallDetectionService$b callDetectionService.b = new CallDetectionService$b(address.getSchemeSpecificPart());
        callDetectionService.b.setAddress(address, 1);
        callDetectionService.b.setConnectionCapabilities(3);
        callDetectionService.b.setDialing();
        return callDetectionService.b;
    }
}
