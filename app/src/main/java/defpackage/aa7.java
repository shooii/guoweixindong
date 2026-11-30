package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class aa7 extends k1 {
    public static final Parcelable$Creator<aa7> CREATOR = new ox5();
    public String a;
    public String b;
    public int c;

    public aa7(String str, String str2, int i) {
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.n(parcel, 2, this.a, false);
        gb4.n(parcel, 3, this.b, false);
        gb4.j(parcel, 4, this.c);
        gb4.b(parcel, iA);
    }
}
