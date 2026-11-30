package com.tencent.trtc.hardwareearmonitor.oplus;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.uk5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class OplusKaraokeServiceAidlInterface$Stub extends Binder implements OplusKaraokeServiceAidlInterface {
    private static String DESCRIPTOR = "OplusKaraokeServiceAidlInterface";
    static final int TRANSACTION_setActiveClient = 2;
    static final int TRANSACTION_setHeadsetState = 1;
    static final int TRANSACTION_setPermitBits = 3;

    public OplusKaraokeServiceAidlInterface$Stub() {
        attachInterface(this, DESCRIPTOR);
    }

    public static /* synthetic */ String access$000() {
        return DESCRIPTOR;
    }

    public static OplusKaraokeServiceAidlInterface asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof OplusKaraokeServiceAidlInterface)) ? new OplusKaraokeServiceAidlInterface$Stub$a(iBinder) : (OplusKaraokeServiceAidlInterface) iInterfaceQueryLocalInterface;
    }

    public static OplusKaraokeServiceAidlInterface getDefaultImpl() {
        return OplusKaraokeServiceAidlInterface$Stub$a.a;
    }

    public static void setDESCRIPTOR(String str) {
        DESCRIPTOR = str;
    }

    public static boolean setDefaultImpl(OplusKaraokeServiceAidlInterface oplusKaraokeServiceAidlInterface) {
        if (OplusKaraokeServiceAidlInterface$Stub$a.a != null) {
            uk5.a("setDefaultImpl() called twice");
            return false;
        }
        if (oplusKaraokeServiceAidlInterface == null) {
            return false;
        }
        OplusKaraokeServiceAidlInterface$Stub$a.a = oplusKaraokeServiceAidlInterface;
        return true;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        String str = DESCRIPTOR;
        if (i == 1) {
            parcel.enforceInterface(str);
            setHeadsetState(parcel.readInt() != 0);
            parcel2.writeNoException();
            return true;
        }
        if (i == 2) {
            parcel.enforceInterface(str);
            setActiveClient(parcel.readString());
            parcel2.writeNoException();
            return true;
        }
        if (i != 3) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString(str);
            return true;
        }
        parcel.enforceInterface(str);
        setPermitBits(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString());
        parcel2.writeNoException();
        return true;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }
}
