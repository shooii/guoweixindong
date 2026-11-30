package cn.jiguang.android;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class IDataShare$Stub extends Binder implements IDataShare {
    static final int TRANSACTION_bind = 4;
    static final int TRANSACTION_execute = 3;
    static final int TRANSACTION_getBinderByType = 1;
    static final int TRANSACTION_onAction = 2;

    public IDataShare$Stub() {
        attachInterface(this, IDataShare.DESCRIPTOR);
    }

    public static IDataShare asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IDataShare.DESCRIPTOR);
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDataShare)) ? new IDataShare$Stub$a(iBinder) : (IDataShare) iInterfaceQueryLocalInterface;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(IDataShare.DESCRIPTOR);
        }
        if (i == 1598968902) {
            parcel2.writeString(IDataShare.DESCRIPTOR);
            return true;
        }
        if (i == 1) {
            IBinder binderByType = getBinderByType(parcel.readString(), parcel.readString());
            parcel2.writeNoException();
            parcel2.writeStrongBinder(binderByType);
        } else if (i == 2) {
            onAction(parcel.readString(), parcel.readString(), (Bundle) IDataShare$_Parcel.access$000(parcel, Bundle.CREATOR));
        } else if (i == 3) {
            Bundle bundleExecute = execute(parcel.readString(), parcel.readString(), (Bundle) IDataShare$_Parcel.access$000(parcel, Bundle.CREATOR));
            parcel2.writeNoException();
            IDataShare$_Parcel.access$100(parcel2, bundleExecute, 1);
        } else {
            if (i != 4) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            String strBind = bind(asInterface(parcel.readStrongBinder()), parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(strBind);
        }
        return true;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }
}
