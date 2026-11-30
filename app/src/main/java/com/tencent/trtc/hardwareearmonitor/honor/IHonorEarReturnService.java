package com.tencent.trtc.hardwareearmonitor.honor;

import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface IHonorEarReturnService extends IInterface {
    void destroy() throws RemoteException;

    int enableEarReturn(boolean z) throws RemoteException;

    int getEarReturnLatency() throws RemoteException;

    void init(String str) throws RemoteException;

    boolean isSupported(int i) throws RemoteException;

    int setParameter(String str, int i) throws RemoteException;
}
