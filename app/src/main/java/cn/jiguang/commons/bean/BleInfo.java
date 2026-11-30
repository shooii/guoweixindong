package cn.jiguang.commons.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class BleInfo implements Parcelable {
    public static final Parcelable$Creator<BleInfo> CREATOR = new BleInfo$a();
    private String a;
    private String c;
    private int d;
    private int e;
    private List f;

    public BleInfo(Parcel parcel) {
        this.a = "";
        this.c = "";
        this.a = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.createTypedArrayList(Peripheral.CREATOR);
    }

    public JSONObject a() throws JSONException {
        JSONObject jSONObjectK;
        JSONObject jSONObject = new JSONObject();
        Object obj = this.a;
        if (obj == null) {
            obj = "";
        }
        jSONObject.put("name", obj);
        Object obj2 = this.c;
        jSONObject.put("address", obj2 != null ? obj2 : "");
        jSONObject.put("scan_m", this.d);
        jSONObject.put("state", this.e);
        JSONArray jSONArray = new JSONArray();
        List<Peripheral> list = this.f;
        if (list != null) {
            for (Peripheral peripheral : list) {
                if (peripheral != null && (jSONObjectK = peripheral.k()) != null && jSONObjectK.length() > 0) {
                    jSONArray.put(jSONObjectK);
                }
            }
        }
        jSONObject.put("pls", jSONArray);
        return jSONObject;
    }

    public void c(String str) {
        if (str == null) {
            str = "";
        }
        this.a = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeTypedList(this.f);
    }

    public void c(int i) {
        this.e = i;
    }

    public BleInfo() {
        this.a = "";
        this.c = "";
        this.f = new ArrayList();
    }

    public void a(int i) {
        this.d = i;
    }

    public void a(Peripheral peripheral) {
        if (peripheral != null) {
            this.f.add(peripheral);
        }
    }

    public void a(String str) {
        if (str == null) {
            str = "";
        }
        this.c = str;
    }
}
