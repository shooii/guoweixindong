package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ms2$b extends e0 {
    public static final Parcelable$Creator<ms2$b> CREATOR = new ms2$b$a();
    public boolean c;

    public ms2$b(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            getClass().getClassLoader();
        }
        b(parcel);
    }

    public final void b(Parcel parcel) {
        this.c = parcel.readInt() == 1;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.c ? 1 : 0);
    }

    public ms2$b(Parcelable parcelable) {
        super(parcelable);
    }
}
