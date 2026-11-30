package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ux5 extends k1 {
    public static final Parcelable$Creator<ux5> CREATOR = new ay5();
    public int a;
    public boolean b;

    public ux5(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ux5)) {
            return false;
        }
        ux5 ux5Var = (ux5) obj;
        return this.a == ux5Var.a && bi3.a(Boolean.valueOf(this.b), Boolean.valueOf(ux5Var.b));
    }

    public final int hashCode() {
        return bi3.b(Integer.valueOf(this.a), Boolean.valueOf(this.b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.j(parcel, 2, this.a);
        gb4.c(parcel, 3, this.b);
        gb4.b(parcel, iA);
    }

    public ux5() {
    }
}
