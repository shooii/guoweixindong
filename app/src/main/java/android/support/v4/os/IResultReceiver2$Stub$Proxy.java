package android.support.v4.os;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class IResultReceiver2$Stub$Proxy implements IResultReceiver2 {
    private IBinder mRemote;

    public IResultReceiver2$Stub$Proxy(IBinder iBinder) {
        this.mRemote = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.mRemote;
    }

    public String getInterfaceDescriptor() {
        return IResultReceiver2.DESCRIPTOR;
    }

    @Override // android.support.v4.os.IResultReceiver2
    public void send(int i, Bundle bundle) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IResultReceiver2.DESCRIPTOR);
            parcelObtain.writeInt(i);
            IResultReceiver2$_Parcel.access$100(parcelObtain, bundle, 0);
            this.mRemote.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
