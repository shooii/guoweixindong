package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import defpackage.d95;
import defpackage.e95;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable$Creator<ParcelImpl> CREATOR = new ParcelImpl$a();
    public final e95 a;

    public ParcelImpl(Parcel parcel) {
        this.a = new d95(parcel).u();
    }

    public e95 a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        new d95(parcel).L(this.a);
    }

    public ParcelImpl(e95 e95Var) {
        this.a = e95Var;
    }
}
