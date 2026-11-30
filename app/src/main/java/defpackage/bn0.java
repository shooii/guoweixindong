package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bn0 implements Parcelable {
    public static final Parcelable$Creator<bn0> CREATOR = new fj5();
    public String a;
    public Bundle b;

    public bn0(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readBundle();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeBundle(this.b);
    }

    public bn0(String str, Bundle bundle) {
        this.a = str;
        this.b = bundle;
    }
}
