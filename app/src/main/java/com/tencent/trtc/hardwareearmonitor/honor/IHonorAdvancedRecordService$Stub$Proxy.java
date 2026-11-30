package com.tencent.trtc.hardwareearmonitor.honor;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class IHonorAdvancedRecordService$Stub$Proxy implements IHonorAdvancedRecordService {
    public static IHonorAdvancedRecordService sDefaultImpl;
    private IBinder mRemote;

    public IHonorAdvancedRecordService$Stub$Proxy(IBinder iBinder) {
        this.mRemote = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.mRemote;
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAdvancedRecordService
    public void destroy() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService");
            if (this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) || IHonorAdvancedRecordService$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IHonorAdvancedRecordService$Stub.getDefaultImpl().destroy();
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAdvancedRecordService
    public boolean disableAdvancedRecord() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService");
            if (this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) || IHonorAdvancedRecordService$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            }
            boolean zDisableAdvancedRecord = IHonorAdvancedRecordService$Stub.getDefaultImpl().disableAdvancedRecord();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return zDisableAdvancedRecord;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAdvancedRecordService
    public boolean enableAdvancedRecord() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService");
            if (this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) || IHonorAdvancedRecordService$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            }
            boolean zEnableAdvancedRecord = IHonorAdvancedRecordService$Stub.getDefaultImpl().enableAdvancedRecord();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return zEnableAdvancedRecord;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAdvancedRecordService
    public int enableRecordDenoise(boolean z, int i, int i2, int i3, IBinder iBinder) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService");
            parcelObtain.writeInt(z ? 1 : 0);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            parcelObtain.writeInt(i3);
            parcelObtain.writeStrongBinder(iBinder);
            if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && IHonorAdvancedRecordService$Stub.getDefaultImpl() != null) {
                return IHonorAdvancedRecordService$Stub.getDefaultImpl().enableRecordDenoise(z, i, i2, i3, iBinder);
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public String getInterfaceDescriptor() {
        return "com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService";
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAdvancedRecordService
    public void init(String str) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService");
            parcelObtain.writeString(str);
            if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || IHonorAdvancedRecordService$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IHonorAdvancedRecordService$Stub.getDefaultImpl().init(str);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAdvancedRecordService
    public boolean isSupported(int i) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService");
            parcelObtain.writeInt(i);
            if (this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) || IHonorAdvancedRecordService$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            }
            boolean zIsSupported = IHonorAdvancedRecordService$Stub.getDefaultImpl().isSupported(i);
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return zIsSupported;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.trtc.hardwareearmonitor.honor.IHonorAdvancedRecordService
    public void unbind(int i) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService");
            parcelObtain.writeInt(i);
            if (this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) || IHonorAdvancedRecordService$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IHonorAdvancedRecordService$Stub.getDefaultImpl().unbind(i);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
