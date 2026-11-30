package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class m03 extends k1 {
    public static final Parcelable$Creator<m03> CREATOR = new hr5();
    public final boolean a;
    public final int b;

    public m03(boolean z, int i) {
        this.a = z;
        this.b = i;
    }

    public boolean a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.c(parcel, 1, a());
        gb4.j(parcel, 2, b());
        gb4.b(parcel, iA);
    }
}
