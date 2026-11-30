package com.tencent.trtc.hardwareearmonitor.honor;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class IHonorAudioService$Default implements IHonorAudioService {
    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAudioService
    public List getSupportedServices() throws RemoteException {
        return null;
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAudioService
    public boolean isServiceSupported(int i) throws RemoteException {
        return false;
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAudioService
    public void init(String str, String str2) throws RemoteException {
    }
}
