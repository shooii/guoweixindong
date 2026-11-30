package com.tencent.trtc.hardwareearmonitor.honor;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.uk5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class IHonorAudioPlayService$Stub extends Binder implements IHonorAudioPlayService {
    private static final String DESCRIPTOR = "com.hihonor.android.magicx.media.audioengine.IHnAudioPlayService";
    static final int TRANSACTION_destroy = 3;
    static final int TRANSACTION_enableHighSampleRatePlay = 2;
    static final int TRANSACTION_init = 1;

    public IHonorAudioPlayService$Stub() {
        attachInterface(this, DESCRIPTOR);
    }

    public static IHonorAudioPlayService asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IHonorAudioPlayService)) ? new IHonorAudioPlayService$Stub$Proxy(iBinder) : (IHonorAudioPlayService) iInterfaceQueryLocalInterface;
    }

    public static IHonorAudioPlayService getDefaultImpl() {
        return IHonorAudioPlayService$Stub$Proxy.sDefaultImpl;
    }

    public static boolean setDefaultImpl(IHonorAudioPlayService iHonorAudioPlayService) {
        if (IHonorAudioPlayService$Stub$Proxy.sDefaultImpl != null) {
            uk5.a("setDefaultImpl() called twice");
            return false;
        }
        if (iHonorAudioPlayService == null) {
            return false;
        }
        IHonorAudioPlayService$Stub$Proxy.sDefaultImpl = iHonorAudioPlayService;
        return true;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            parcel.enforceInterface(DESCRIPTOR);
            init(parcel.readString());
            parcel2.writeNoException();
            return true;
        }
        if (i == 2) {
            parcel.enforceInterface(DESCRIPTOR);
            enableHighSampleRatePlay(parcel.readInt() != 0);
            parcel2.writeNoException();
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
        destroy();
        parcel2.writeNoException();
        return true;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }
}
