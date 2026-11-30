package cn.jiguang.commons.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import java.util.Locale;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ControlGroup implements Parcelable {
    public static final Parcelable$Creator<ControlGroup> CREATOR = new ControlGroup$a();
    public final int a;
    public final String c;
    public final String d;

    public ControlGroup(String str) {
        String[] strArrSplit = str.split(":");
        this.a = Integer.parseInt(strArrSplit[0]);
        this.c = strArrSplit[1];
        this.d = strArrSplit[2];
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "%d:%s:%s", Integer.valueOf(this.a), this.c, this.d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
    }

    public ControlGroup(Parcel parcel) {
        this.a = parcel.readInt();
        this.c = parcel.readString();
        this.d = parcel.readString();
    }
}
