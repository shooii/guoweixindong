package com.tencent.trtc.hardwareearmonitor.honor;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class IHonorAudioPlayService$Stub$Proxy implements IHonorAudioPlayService {
    public static IHonorAudioPlayService sDefaultImpl;
    private IBinder mRemote;

    public IHonorAudioPlayService$Stub$Proxy(IBinder iBinder) {
        this.mRemote = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.mRemote;
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAudioPlayService
    public void destroy() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnAudioPlayService");
            if (this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) || IHonorAudioPlayService$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IHonorAudioPlayService$Stub.getDefaultImpl().destroy();
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAudioPlayService
    public void enableHighSampleRatePlay(boolean z) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnAudioPlayService");
            parcelObtain.writeInt(z ? 1 : 0);
            if (this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) || IHonorAudioPlayService$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IHonorAudioPlayService$Stub.getDefaultImpl().enableHighSampleRatePlay(z);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public String getInterfaceDescriptor() {
        return "com.hihonor.android.magicx.media.audioengine.IHnAudioPlayService";
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAudioPlayService
    public void init(String str) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnAudioPlayService");
            parcelObtain.writeString(str);
            if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || IHonorAudioPlayService$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IHonorAudioPlayService$Stub.getDefaultImpl().init(str);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
