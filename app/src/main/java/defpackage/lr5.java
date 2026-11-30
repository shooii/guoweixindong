package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class lr5 extends k1 {
    public static final Parcelable$Creator<lr5> CREATOR = new yr5();
    public final int a;
    public int b;
    public Intent c;

    public lr5(int i, int i2, Intent intent) {
        this.a = i;
        this.b = i2;
        this.c = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.a;
        int iA = gb4.a(parcel);
        gb4.j(parcel, 1, i2);
        gb4.j(parcel, 2, this.b);
        gb4.m(parcel, 3, this.c, i, false);
        gb4.b(parcel, iA);
    }
}
