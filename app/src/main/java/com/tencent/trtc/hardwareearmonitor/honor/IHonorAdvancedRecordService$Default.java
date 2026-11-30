package com.tencent.trtc.hardwareearmonitor.honor;

import android.os.IBinder;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class IHonorAdvancedRecordService$Default implements IHonorAdvancedRecordService {
    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAdvancedRecordService
    public boolean disableAdvancedRecord() throws RemoteException {
        return false;
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAdvancedRecordService
    public boolean enableAdvancedRecord() throws RemoteException {
        return false;
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAdvancedRecordService
    public int enableRecordDenoise(boolean z, int i, int i2, int i3, IBinder iBinder) throws RemoteException {
        return 0;
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAdvancedRecordService
    public boolean isSupported(int i) throws RemoteException {
        return false;
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAdvancedRecordService
    public void destroy() throws RemoteException {
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAdvancedRecordService
    public void init(String str) throws RemoteException {
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAdvancedRecordService
    public void unbind(int i) throws RemoteException {
    }
}
