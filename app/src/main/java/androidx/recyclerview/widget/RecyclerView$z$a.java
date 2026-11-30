package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable$ClassLoaderCreator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RecyclerView$z$a implements Parcelable$ClassLoaderCreator {
    public RecyclerView$z a(Parcel parcel) {
        return new RecyclerView$z(parcel, null);
    }

    public RecyclerView$z b(Parcel parcel, ClassLoader classLoader) {
        return new RecyclerView$z(parcel, classLoader);
    }

    public RecyclerView$z[] c(int i) {
        return new RecyclerView$z[i];
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        return c(i);
    }

    @Override // android.os.Parcelable$ClassLoaderCreator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return b(parcel, classLoader);
    }
}
