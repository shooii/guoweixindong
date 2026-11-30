package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class ht5 extends wr5 implements lt5 {
    public ht5() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks");
    }

    @Override // defpackage.wr5
    public final boolean y(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            Status status = (Status) rs5.a(parcel, Status.CREATOR);
            m03 m03Var = (m03) rs5.a(parcel, m03.CREATOR);
            rs5.b(parcel);
            l(status, m03Var);
        } else if (i == 2) {
            Status status2 = (Status) rs5.a(parcel, Status.CREATOR);
            r03 r03Var = (r03) rs5.a(parcel, r03.CREATOR);
            rs5.b(parcel);
            f(status2, r03Var);
        } else if (i == 3) {
            Status status3 = (Status) rs5.a(parcel, Status.CREATOR);
            p03 p03Var = (p03) rs5.a(parcel, p03.CREATOR);
            rs5.b(parcel);
            u(status3, p03Var);
        } else {
            if (i != 4) {
                return false;
            }
            Status status4 = (Status) rs5.a(parcel, Status.CREATOR);
            rs5.b(parcel);
            v(status4);
        }
        return true;
    }
}
