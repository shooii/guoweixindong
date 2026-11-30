package com.tencent.trtc.hardwareearmonitor.daisy;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class IDaisyAudioKaraokeFeature$Stub extends Binder implements IDaisyAudioKaraokeFeature {
    private static final String DESCRIPTOR = "com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature";
    static final int TRANSACTION_enableKaraokeFeature = 2;
    static final int TRANSACTION_getKaraokeLatency = 3;
    static final int TRANSACTION_init = 5;
    static final int TRANSACTION_isKaraokeFeatureSupport = 1;
    static final int TRANSACTION_setParameter = 4;

    public IDaisyAudioKaraokeFeature$Stub() {
        attachInterface(this, DESCRIPTOR);
    }

    public static IDaisyAudioKaraokeFeature asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDaisyAudioKaraokeFeature)) ? new IDaisyAudioKaraokeFeature$Stub$a(iBinder) : (IDaisyAudioKaraokeFeature) iInterfaceQueryLocalInterface;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            parcel.enforceInterface(DESCRIPTOR);
            boolean zIsKaraokeFeatureSupport = isKaraokeFeatureSupport();
            parcel2.writeNoException();
            parcel2.writeInt(zIsKaraokeFeatureSupport ? 1 : 0);
            return true;
        }
        if (i == 2) {
            parcel.enforceInterface(DESCRIPTOR);
            int iEnableKaraokeFeature = enableKaraokeFeature(parcel.readInt() != 0);
            parcel2.writeNoException();
            parcel2.writeInt(iEnableKaraokeFeature);
            return true;
        }
        if (i == 3) {
            parcel.enforceInterface(DESCRIPTOR);
            int karaokeLatency = getKaraokeLatency();
            parcel2.writeNoException();
            parcel2.writeInt(karaokeLatency);
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface(DESCRIPTOR);
            int parameter = setParameter(parcel.readString(), parcel.readInt());
            parcel2.writeNoException();
            parcel2.writeInt(parameter);
            return true;
        }
        if (i != 5) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString(DESCRIPTOR);
            return true;
        }
        parcel.enforceInterface(DESCRIPTOR);
        init(parcel.readString());
        parcel2.writeNoException();
        return true;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }
}
