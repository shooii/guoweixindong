package com.huawei.hms.core.aidl;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DataBuffer implements Parcelable {
    public static final Parcelable$Creator<DataBuffer> CREATOR = new DataBuffer$a();
    public String URI;
    private int a;
    private Bundle b;
    public Bundle header;

    private DataBuffer(Parcel parcel) {
        this.header = null;
        this.a = 1;
        this.b = null;
        a(parcel);
    }

    private void a(Parcel parcel) {
        this.a = parcel.readInt();
        this.URI = parcel.readString();
        this.header = parcel.readBundle(a(Bundle.class));
        this.b = parcel.readBundle(a(Bundle.class));
    }

    public DataBuffer addBody(Bundle bundle) {
        this.b = bundle;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Bundle getBody() {
        return this.b;
    }

    public int getBodySize() {
        return this.b == null ? 0 : 1;
    }

    public int getProtocol() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (parcel == null) {
            return;
        }
        parcel.writeInt(this.a);
        parcel.writeString(this.URI);
        parcel.writeBundle(this.header);
        parcel.writeBundle(this.b);
    }

    public /* synthetic */ DataBuffer(Parcel parcel, DataBuffer$a dataBuffer$a) {
        this(parcel);
    }

    public DataBuffer() {
        this.header = null;
        this.a = 1;
        this.b = null;
    }

    public DataBuffer(String str) {
        this.header = null;
        this.a = 1;
        this.b = null;
        this.URI = str;
    }

    public DataBuffer(String str, int i) {
        this.header = null;
        this.b = null;
        this.URI = str;
        this.a = i;
    }

    private static ClassLoader a(Class cls) {
        return cls.getClassLoader();
    }
}
