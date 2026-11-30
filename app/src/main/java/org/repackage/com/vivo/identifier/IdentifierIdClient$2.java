package org.repackage.com.vivo.identifier;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class IdentifierIdClient$2 extends Handler {
    public IdentifierIdClient$2(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) throws Throwable {
        if (message.what != 11) {
            Log.e("VMS_SDK_Client", "message type valid");
            return;
        }
        int i = message.getData().getInt("type");
        try {
            String strA = IdentifierIdClient.x().a(i, message.getData().getString("appid"));
            if (i == 0) {
                IdentifierIdClient.a(strA);
                IdentifierIdClient.b(8, IdentifierIdClient.y());
            } else if (i == 1) {
                if (strA != null) {
                    IdentifierIdClient.b(strA);
                } else {
                    Log.e("VMS_SDK_Client", "get vaid failed");
                }
                IdentifierIdClient.b(9, IdentifierIdClient.z());
            } else if (i == 2) {
                if (strA != null) {
                    IdentifierIdClient.c(strA);
                } else {
                    Log.e("VMS_SDK_Client", "get aaid failed");
                }
                IdentifierIdClient.b(10, IdentifierIdClient.A());
            } else if (i != 3) {
                if (i == 4) {
                    IdentifierIdClient.e(strA);
                } else if (i == 5) {
                    if (strA != null) {
                        IdentifierIdClient.f(strA);
                    } else {
                        Log.e("VMS_SDK_Client", "get guid failed");
                    }
                }
            } else if (strA != null) {
                IdentifierIdClient.d(strA);
            } else {
                Log.e("VMS_SDK_Client", "get udid failed");
            }
        } catch (Exception e) {
            Log.e("VMS_SDK_Client", "readException:" + e.toString());
        }
        synchronized (IdentifierIdClient.B()) {
            IdentifierIdClient.B().notify();
        }
    }
}
