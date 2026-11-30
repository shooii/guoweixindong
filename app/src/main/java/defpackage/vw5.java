package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class vw5 extends e16 implements e52 {
    public vw5() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // defpackage.e16
    public final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            int i3 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) k46.a(parcel, Bundle.CREATOR);
            k46.b(parcel);
            g(i3, strongBinder, bundle);
        } else if (i == 2) {
            int i4 = parcel.readInt();
            Bundle bundle2 = (Bundle) k46.a(parcel, Bundle.CREATOR);
            k46.b(parcel);
            m(i4, bundle2);
        } else {
            if (i != 3) {
                return false;
            }
            int i5 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            ut6 ut6Var = (ut6) k46.a(parcel, ut6.CREATOR);
            k46.b(parcel);
            n(i5, strongBinder2, ut6Var);
        }
        parcel2.writeNoException();
        return true;
    }
}
