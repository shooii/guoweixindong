package cn.jiguang.commons.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class Peripheral implements Parcelable {
    public static final Parcelable$Creator<Peripheral> CREATOR = new Peripheral$a();
    private int a;
    private int c;
    private String d;
    private String e;
    private int f;
    private int g;
    private List h;
    private EddystoneData i;
    private IBeaconData j;

    public Peripheral(Parcel parcel) {
        this.d = "";
        this.e = "";
        this.a = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readInt();
        this.g = parcel.readInt();
        this.h = parcel.createStringArrayList();
        this.i = (EddystoneData) parcel.readParcelable(EddystoneData.class.getClassLoader());
        this.j = (IBeaconData) parcel.readParcelable(IBeaconData.class.getClassLoader());
    }

    public void a(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        this.h.add(str);
    }

    public void c(String str) {
        if (str == null) {
            str = "";
        }
        this.d = str;
    }

    public void d(String str) {
        if (str == null) {
            str = "";
        }
        this.e = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public EddystoneData e() {
        return this.i;
    }

    public IBeaconData f() {
        return this.j;
    }

    public String g() {
        return this.e;
    }

    public int h() {
        return this.g;
    }

    public int i() {
        return this.a;
    }

    public List j() {
        return this.h;
    }

    public JSONObject k() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", this.a);
        jSONObject.put("class", this.c);
        Object obj = this.d;
        if (obj == null) {
            obj = "";
        }
        jSONObject.put("address", obj);
        Object obj2 = this.e;
        jSONObject.put("name", obj2 != null ? obj2 : "");
        jSONObject.put("b_state", this.f);
        jSONObject.put("rssi", this.g);
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.h;
        if (list != null) {
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    jSONArray.put(str);
                }
            }
        }
        jSONObject.put("uuids", jSONArray);
        EddystoneData eddystoneData = this.i;
        if (eddystoneData == null) {
            eddystoneData = new EddystoneData();
        }
        jSONObject.put("edd", eddystoneData.m());
        IBeaconData iBeaconData = this.j;
        if (iBeaconData == null) {
            iBeaconData = new IBeaconData();
        }
        jSONObject.put("iBe", iBeaconData.f());
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeStringList(this.h);
        parcel.writeParcelable(this.i, i);
        parcel.writeParcelable(this.j, i);
    }

    public void e(int i) {
        this.a = i;
    }

    public void c(int i) {
        this.c = i;
    }

    public void d(int i) {
        this.g = i;
    }

    public int c() {
        return this.f;
    }

    public int d() {
        return this.c;
    }

    public void a(int i) {
        this.f = i;
    }

    public void a(EddystoneData eddystoneData) {
        this.i = eddystoneData;
    }

    public void a(IBeaconData iBeaconData) {
        this.j = iBeaconData;
    }

    public String a() {
        return this.d;
    }

    public Peripheral() {
        this.d = "";
        this.e = "";
        this.h = new ArrayList();
    }
}
