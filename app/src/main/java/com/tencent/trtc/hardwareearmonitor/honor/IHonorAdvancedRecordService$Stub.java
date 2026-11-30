package com.tencent.trtc.hardwareearmonitor.honor;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.uk5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class IHonorAdvancedRecordService$Stub extends Binder implements IHonorAdvancedRecordService {
    private static final String DESCRIPTOR = "com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService";
    static final int TRANSACTION_destroy = 2;
    static final int TRANSACTION_disableAdvancedRecord = 4;
    static final int TRANSACTION_enableAdvancedRecord = 3;
    static final int TRANSACTION_enableRecordDenoise = 6;
    static final int TRANSACTION_init = 1;
    static final int TRANSACTION_isSupported = 5;
    static final int TRANSACTION_unbind = 7;

    public IHonorAdvancedRecordService$Stub() {
        attachInterface(this, DESCRIPTOR);
    }

    public static IHonorAdvancedRecordService asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IHonorAdvancedRecordService)) ? new IHonorAdvancedRecordService$Stub$Proxy(iBinder) : (IHonorAdvancedRecordService) iInterfaceQueryLocalInterface;
    }

    public static IHonorAdvancedRecordService getDefaultImpl() {
        return IHonorAdvancedRecordService$Stub$Proxy.sDefaultImpl;
    }

    public static boolean setDefaultImpl(IHonorAdvancedRecordService iHonorAdvancedRecordService) {
        if (IHonorAdvancedRecordService$Stub$Proxy.sDefaultImpl != null) {
            uk5.a("setDefaultImpl() called twice");
            return false;
        }
        if (iHonorAdvancedRecordService == null) {
            return false;
        }
        IHonorAdvancedRecordService$Stub$Proxy.sDefaultImpl = iHonorAdvancedRecordService;
        return true;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1598968902) {
            parcel2.writeString(DESCRIPTOR);
            return true;
        }
        switch (i) {
            case 1:
                parcel.enforceInterface(DESCRIPTOR);
                init(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 2:
                parcel.enforceInterface(DESCRIPTOR);
                destroy();
                parcel2.writeNoException();
                return true;
            case 3:
                parcel.enforceInterface(DESCRIPTOR);
                boolean zEnableAdvancedRecord = enableAdvancedRecord();
                parcel2.writeNoException();
                parcel2.writeInt(zEnableAdvancedRecord ? 1 : 0);
                return true;
            case 4:
                parcel.enforceInterface(DESCRIPTOR);
                boolean zDisableAdvancedRecord = disableAdvancedRecord();
                parcel2.writeNoException();
                parcel2.writeInt(zDisableAdvancedRecord ? 1 : 0);
                return true;
            case 5:
                parcel.enforceInterface(DESCRIPTOR);
                boolean zIsSupported = isSupported(parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(zIsSupported ? 1 : 0);
                return true;
            case 6:
                parcel.enforceInterface(DESCRIPTOR);
                int iEnableRecordDenoise = enableRecordDenoise(parcel.readInt() != 0, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                parcel2.writeNoException();
                parcel2.writeInt(iEnableRecordDenoise);
                return true;
            case 7:
                parcel.enforceInterface(DESCRIPTOR);
                unbind(parcel.readInt());
                parcel2.writeNoException();
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }
}
