package cn.jiguang.commons.bean;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class AndroidProcess$a implements Parcelable$Creator {
    public AndroidProcess a(Parcel parcel) {
        return new AndroidProcess(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public /* synthetic */ Object createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable$Creator
    public /* synthetic */ Object[] newArray(int i) {
        return a(i);
    }

    public AndroidProcess[] a(int i) {
        return new AndroidProcess[i];
    }
}
