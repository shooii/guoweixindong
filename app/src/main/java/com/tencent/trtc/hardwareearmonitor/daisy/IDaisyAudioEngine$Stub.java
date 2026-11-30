package com.tencent.trtc.hardwareearmonitor.daisy;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class IDaisyAudioEngine$Stub extends Binder implements IDaisyAudioEngine {
    private static final String DESCRIPTOR = "com.huawei.multimedia.audioengine.IHwAudioEngine";
    static final int TRANSACTION_getSupportedFeatures = 1;
    static final int TRANSACTION_init = 3;
    static final int TRANSACTION_isFeatureSupported = 2;

    public IDaisyAudioEngine$Stub() {
        attachInterface(this, DESCRIPTOR);
    }

    public static IDaisyAudioEngine asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDaisyAudioEngine)) ? new IDaisyAudioEngine$Stub$a(iBinder) : (IDaisyAudioEngine) iInterfaceQueryLocalInterface;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            parcel.enforceInterface(DESCRIPTOR);
            List supportedFeatures = getSupportedFeatures();
            parcel2.writeNoException();
            parcel2.writeList(supportedFeatures);
            return true;
        }
        if (i == 2) {
            parcel.enforceInterface(DESCRIPTOR);
            boolean zIsFeatureSupported = isFeatureSupported(parcel.readInt());
            parcel2.writeNoException();
            parcel2.writeInt(zIsFeatureSupported ? 1 : 0);
            return true;
        }
        if (i != 3) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString(DESCRIPTOR);
            return true;
        }
        parcel.enforceInterface(DESCRIPTOR);
        init(parcel.readString(), parcel.readString());
        parcel2.writeNoException();
        return true;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }
}
