package com.tencent.trtc.hardwareearmonitor.oplus;

import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface OplusKaraokeServiceAidlInterface extends IInterface {
    void setActiveClient(String str) throws RemoteException;

    void setHeadsetState(boolean z) throws RemoteException;

    void setPermitBits(int i, int i2, int i3, String str) throws RemoteException;
}
