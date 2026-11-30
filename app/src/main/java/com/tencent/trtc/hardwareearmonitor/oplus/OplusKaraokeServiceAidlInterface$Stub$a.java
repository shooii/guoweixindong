package com.tencent.trtc.hardwareearmonitor.oplus;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.tencent.liteav.base.util.LiteavLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class OplusKaraokeServiceAidlInterface$Stub$a implements OplusKaraokeServiceAidlInterface {
    public static OplusKaraokeServiceAidlInterface a;
    private IBinder b;

    public OplusKaraokeServiceAidlInterface$Stub$a(IBinder iBinder) {
        this.b = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.b;
    }

    @Override // com.tencent.trtc.hardwareearmonitor.oplus.OplusKaraokeServiceAidlInterface
    public final void setActiveClient(String str) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(OplusKaraokeServiceAidlInterface$Stub.access$000());
            parcelObtain.writeString(str);
            boolean zTransact = this.b.transact(2, parcelObtain, parcelObtain2, 0);
            if (!zTransact) {
                LiteavLog.e("setActiveClient", "setActiveClient error");
            }
            if (zTransact || OplusKaraokeServiceAidlInterface$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                OplusKaraokeServiceAidlInterface$Stub.getDefaultImpl().setActiveClient(str);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.trtc.hardwareearmonitor.oplus.OplusKaraokeServiceAidlInterface
    public final void setHeadsetState(boolean z) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(OplusKaraokeServiceAidlInterface$Stub.access$000());
            parcelObtain.writeInt(z ? 1 : 0);
            boolean zTransact = this.b.transact(1, parcelObtain, parcelObtain2, 0);
            if (!zTransact) {
                LiteavLog.e("setHeadsetState", "setHeadsetState error");
            }
            if (zTransact || OplusKaraokeServiceAidlInterface$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                OplusKaraokeServiceAidlInterface$Stub.getDefaultImpl().setHeadsetState(z);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.trtc.hardwareearmonitor.oplus.OplusKaraokeServiceAidlInterface
    public final void setPermitBits(int i, int i2, int i3, String str) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(OplusKaraokeServiceAidlInterface$Stub.access$000());
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            parcelObtain.writeInt(i3);
            parcelObtain.writeString(str);
            if (this.b.transact(3, parcelObtain, parcelObtain2, 0) || OplusKaraokeServiceAidlInterface$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                OplusKaraokeServiceAidlInterface$Stub.getDefaultImpl().setPermitBits(i, i2, i3, str);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
