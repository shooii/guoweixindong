package androidx.appcompat.widget;

import android.os.Parcel;
import android.os.Parcelable$ClassLoaderCreator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class SearchView$o$a implements Parcelable$ClassLoaderCreator {
    public SearchView$o a(Parcel parcel) {
        return new SearchView$o(parcel, null);
    }

    public SearchView$o b(Parcel parcel, ClassLoader classLoader) {
        return new SearchView$o(parcel, classLoader);
    }

    public SearchView$o[] c(int i) {
        return new SearchView$o[i];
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
