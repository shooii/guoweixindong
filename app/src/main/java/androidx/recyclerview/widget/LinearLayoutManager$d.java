package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class LinearLayoutManager$d implements Parcelable {
    public static final Parcelable$Creator<LinearLayoutManager$d> CREATOR = new LinearLayoutManager$d$a();
    public int a;
    public int b;
    public boolean c;

    public LinearLayoutManager$d(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt() == 1;
    }

    public boolean a() {
        return this.a >= 0;
    }

    public void b() {
        this.a = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c ? 1 : 0);
    }

    public LinearLayoutManager$d() {
    }

    public LinearLayoutManager$d(LinearLayoutManager$d linearLayoutManager$d) {
        this.a = linearLayoutManager$d.a;
        this.b = linearLayoutManager$d.b;
        this.c = linearLayoutManager$d.c;
    }
}
