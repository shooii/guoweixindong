package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class qz5 extends k1 {
    public static final Parcelable$Creator<qz5> CREATOR = new k26();
    public final int a;
    public final String b;
    public final String c;
    public final String d;

    public qz5(int i, String str, String str2, String str3) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.a;
        int iA = gb4.a(parcel);
        gb4.j(parcel, 1, i2);
        gb4.n(parcel, 2, this.b, false);
        gb4.n(parcel, 3, this.c, false);
        gb4.n(parcel, 4, this.d, false);
        gb4.b(parcel, iA);
    }
}
