package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import defpackage.e0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RecyclerView$z extends e0 {
    public static final Parcelable$Creator<RecyclerView$z> CREATOR = new RecyclerView$z$a();
    public Parcelable c;

    public RecyclerView$z(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.c = parcel.readParcelable(classLoader == null ? RecyclerView$p.class.getClassLoader() : classLoader);
    }

    public void b(RecyclerView$z recyclerView$z) {
        this.c = recyclerView$z.c;
    }

    @Override // defpackage.e0, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.c, 0);
    }

    public RecyclerView$z(Parcelable parcelable) {
        super(parcelable);
    }
}
