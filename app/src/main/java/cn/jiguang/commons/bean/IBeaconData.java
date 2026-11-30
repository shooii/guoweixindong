package cn.jiguang.commons.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class IBeaconData implements Parcelable {
    public static final Parcelable$Creator<IBeaconData> CREATOR = new IBeaconData$a();
    private String a;
    private int c;
    private int d;
    private int e;

    public IBeaconData(Parcel parcel) {
        this.a = "";
        this.a = parcel.readString();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
    }

    public void a(String str) {
        if (str == null) {
            str = "";
        }
        this.a = str;
    }

    public int c() {
        return this.e;
    }

    public int d() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.a;
    }

    public JSONObject f() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.a;
        if (str == null) {
            str = "";
        }
        jSONObject.put("pUuid", str);
        jSONObject.put("major", this.c);
        jSONObject.put("minor", this.d);
        jSONObject.put("mPo", this.e);
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
    }

    public void c(int i) {
        this.e = i;
    }

    public void d(int i) {
        this.d = i;
    }

    public void a(int i) {
        this.c = i;
    }

    public int a() {
        return this.c;
    }

    public IBeaconData() {
        this.a = "";
    }
}
