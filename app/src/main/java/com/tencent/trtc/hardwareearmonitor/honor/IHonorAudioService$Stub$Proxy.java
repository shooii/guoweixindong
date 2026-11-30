package com.tencent.trtc.hardwareearmonitor.honor;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class IHonorAudioService$Stub$Proxy implements IHonorAudioService {
    public static IHonorAudioService sDefaultImpl;
    private IBinder mRemote;

    public IHonorAudioService$Stub$Proxy(IBinder iBinder) {
        this.mRemote = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.mRemote;
    }

    public String getInterfaceDescriptor() {
        return "com.hihonor.android.magicx.media.audioengine.IHnAudioService";
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAudioService
    public List getSupportedServices() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnAudioService");
            if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && IHonorAudioService$Stub.getDefaultImpl() != null) {
                return IHonorAudioService$Stub.getDefaultImpl().getSupportedServices();
            }
            parcelObtain2.readException();
            return parcelObtain2.readArrayList(getClass().getClassLoader());
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAudioService
    public void init(String str, String str2) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnAudioService");
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            if (this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) || IHonorAudioService$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IHonorAudioService$Stub.getDefaultImpl().init(str, str2);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAudioService
    public boolean isServiceSupported(int i) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnAudioService");
            parcelObtain.writeInt(i);
            if (this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) || IHonorAudioService$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            }
            boolean zIsServiceSupported = IHonorAudioService$Stub.getDefaultImpl().isServiceSupported(i);
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return zIsServiceSupported;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
