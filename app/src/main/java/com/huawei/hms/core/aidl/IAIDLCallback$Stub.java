package com.huawei.hms.core.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class IAIDLCallback$Stub extends Binder implements IAIDLCallback {
    static final int TRANSACTION_call = 1;

    public IAIDLCallback$Stub() {
        attachInterface(this, IAIDLCallback.DESCRIPTOR);
    }

    public static IAIDLCallback asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IAIDLCallback.DESCRIPTOR);
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IAIDLCallback)) ? new IAIDLCallback$Stub$a(iBinder) : (IAIDLCallback) iInterfaceQueryLocalInterface;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(IAIDLCallback.DESCRIPTOR);
        }
        if (i == 1598968902) {
            parcel2.writeString(IAIDLCallback.DESCRIPTOR);
            return true;
        }
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        call((DataBuffer) IAIDLCallback$a.a(parcel, DataBuffer.CREATOR));
        return true;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }
}
