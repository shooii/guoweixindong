package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import android.view.View$BaseSavedState;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class os2$b extends View$BaseSavedState {
    public static final Parcelable$Creator<os2$b> CREATOR = new os2$b$a();
    public int a;

    public os2$b(Parcel parcel) {
        super(parcel);
        this.a = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
    }

    public final String a() {
        int i = this.a;
        if (i != 1) {
            return i != 2 ? "unchecked" : "indeterminate";
        }
        return "checked";
    }

    public String toString() {
        return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + a() + "}";
    }

    @Override // android.view.View$BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeValue(Integer.valueOf(this.a));
    }

    public os2$b(Parcelable parcelable) {
        super(parcelable);
    }

    public /* synthetic */ os2$b(Parcel parcel, os2$a os2_a) {
        this(parcel);
    }
}
