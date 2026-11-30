package com.tencent.trtc.hardwareearmonitor.honor;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.uk5;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class IHonorAudioService$Stub extends Binder implements IHonorAudioService {
    private static final String DESCRIPTOR = "com.hihonor.android.magicx.media.audioengine.IHnAudioService";
    static final int TRANSACTION_getSupportedServices = 1;
    static final int TRANSACTION_init = 3;
    static final int TRANSACTION_isServiceSupported = 2;

    public IHonorAudioService$Stub() {
        attachInterface(this, DESCRIPTOR);
    }

    public static IHonorAudioService asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IHonorAudioService)) ? new IHonorAudioService$Stub$Proxy(iBinder) : (IHonorAudioService) iInterfaceQueryLocalInterface;
    }

    public static IHonorAudioService getDefaultImpl() {
        return IHonorAudioService$Stub$Proxy.sDefaultImpl;
    }

    public static boolean setDefaultImpl(IHonorAudioService iHonorAudioService) {
        if (IHonorAudioService$Stub$Proxy.sDefaultImpl != null) {
            uk5.a("setDefaultImpl() called twice");
            return false;
        }
        if (iHonorAudioService == null) {
            return false;
        }
        IHonorAudioService$Stub$Proxy.sDefaultImpl = iHonorAudioService;
        return true;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            parcel.enforceInterface(DESCRIPTOR);
            List supportedServices = getSupportedServices();
            parcel2.writeNoException();
            parcel2.writeList(supportedServices);
            return true;
        }
        if (i == 2) {
            parcel.enforceInterface(DESCRIPTOR);
            boolean zIsServiceSupported = isServiceSupported(parcel.readInt());
            parcel2.writeNoException();
            parcel2.writeInt(zIsServiceSupported ? 1 : 0);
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
