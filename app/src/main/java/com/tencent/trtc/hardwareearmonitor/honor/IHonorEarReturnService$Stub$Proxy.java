package com.tencent.trtc.hardwareearmonitor.honor;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class IHonorEarReturnService$Stub$Proxy implements IHonorEarReturnService {
    public static IHonorEarReturnService sDefaultImpl;
    private IBinder mRemote;

    public IHonorEarReturnService$Stub$Proxy(IBinder iBinder) {
        this.mRemote = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.mRemote;
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorEarReturnService
    public void destroy() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnEarReturnService");
            if (this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) || IHonorEarReturnService$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IHonorEarReturnService$Stub.getDefaultImpl().destroy();
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorEarReturnService
    public int enableEarReturn(boolean z) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnEarReturnService");
            parcelObtain.writeInt(z ? 1 : 0);
            if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && IHonorEarReturnService$Stub.getDefaultImpl() != null) {
                return IHonorEarReturnService$Stub.getDefaultImpl().enableEarReturn(z);
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorEarReturnService
    public int getEarReturnLatency() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnEarReturnService");
            if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && IHonorEarReturnService$Stub.getDefaultImpl() != null) {
                return IHonorEarReturnService$Stub.getDefaultImpl().getEarReturnLatency();
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public String getInterfaceDescriptor() {
        return "com.hihonor.android.magicx.media.audioengine.IHnEarReturnService";
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorEarReturnService
    public void init(String str) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnEarReturnService");
            parcelObtain.writeString(str);
            if (this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) || IHonorEarReturnService$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IHonorEarReturnService$Stub.getDefaultImpl().init(str);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorEarReturnService
    public boolean isSupported(int i) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnEarReturnService");
            parcelObtain.writeInt(i);
            if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || IHonorEarReturnService$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            }
            boolean zIsSupported = IHonorEarReturnService$Stub.getDefaultImpl().isSupported(i);
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return zIsSupported;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorEarReturnService
    public int setParameter(String str, int i) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnEarReturnService");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i);
            if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && IHonorEarReturnService$Stub.getDefaultImpl() != null) {
                return IHonorEarReturnService$Stub.getDefaultImpl().setParameter(str, i);
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
