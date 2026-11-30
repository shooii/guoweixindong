package net.bitdynamic.bitdynamicapp.opus;

import defpackage.*;
import android.telecom.Connection;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CallDetectionService$b extends Connection {
    public final String a;

    public CallDetectionService$b(String str) {
        this.a = str;
        setAudioModeIsVoip(false);
    }

    @Override // android.telecom.Connection
    public void onAbort() {
        CallDetectionService.a();
        destroy();
    }

    @Override // android.telecom.Connection
    public void onDisconnect() {
        destroy();
    }

    @Override // android.telecom.Connection
    public void onReject() {
        CallDetectionService.a();
        destroy();
    }

    @Override // android.telecom.Connection
    public void onStateChanged(int i) {
        CallDetectionService.a();
    }
}
