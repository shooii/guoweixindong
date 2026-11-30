package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class StaggeredGridLayoutManager$d$a$a implements Parcelable$Creator {
    public StaggeredGridLayoutManager$d$a a(Parcel parcel) {
        return new StaggeredGridLayoutManager$d$a(parcel);
    }

    public StaggeredGridLayoutManager$d$a[] b(int i) {
        return new StaggeredGridLayoutManager$d$a[i];
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        return b(i);
    }
}
