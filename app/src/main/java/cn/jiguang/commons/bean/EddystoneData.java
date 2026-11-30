package cn.jiguang.commons.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class EddystoneData implements Parcelable {
    public static final Parcelable$Creator<EddystoneData> CREATOR = new EddystoneData$a();
    private String a;
    private int c;
    private String d;
    private List e;
    private String f;
    private List g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private List m;
    private List n;

    public EddystoneData(Parcel parcel) {
        this.a = "";
        this.c = -1;
        this.d = "";
        this.f = "";
        this.a = parcel.readString();
        this.c = parcel.readInt();
        this.d = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        parcel.readList(arrayList, Integer.class.getClassLoader());
        this.f = parcel.readString();
        this.g = parcel.createStringArrayList();
        this.h = parcel.readInt();
        this.i = parcel.readInt();
        this.j = parcel.readInt();
        this.k = parcel.readInt();
        this.l = parcel.readInt();
        this.m = parcel.createStringArrayList();
        this.n = parcel.createStringArrayList();
    }

    public void a(List list) {
        if (list == null) {
            list = new ArrayList();
        }
        this.e = list;
    }

    public void c(List list) {
        if (list == null) {
            list = new ArrayList();
        }
        this.m = list;
    }

    public void d(List list) {
        if (list == null) {
            list = new ArrayList();
        }
        this.g = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List e() {
        return this.e;
    }

    public List f() {
        return this.m;
    }

    public int g() {
        return this.j;
    }

    public int h() {
        return this.k;
    }

    public String i() {
        return this.f;
    }

    public List j() {
        return this.g;
    }

    public int k() {
        return this.i;
    }

    public int l() {
        return this.h;
    }

    public JSONObject m() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("adv_sid", this.a);
        jSONObject.put("adv_f", this.c);
        jSONObject.put("name", this.d);
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            jSONArray.put((Integer) it.next());
        }
        jSONObject.put("man_id", jSONArray);
        jSONObject.put("s_data", this.f);
        JSONArray jSONArray2 = new JSONArray();
        Iterator it2 = this.g.iterator();
        while (it2.hasNext()) {
            jSONArray2.put((String) it2.next());
        }
        jSONObject.put("s_uuids", jSONArray2);
        jSONObject.put("tpl", this.h);
        jSONObject.put("tp", this.i);
        jSONObject.put("pphy", this.j);
        jSONObject.put("sphy", this.k);
        jSONObject.put("isC", this.l);
        JSONArray jSONArray3 = new JSONArray();
        Iterator it3 = this.m.iterator();
        while (it3.hasNext()) {
            jSONArray3.put((String) it3.next());
        }
        jSONObject.put("o_uuids_k", jSONArray3);
        JSONArray jSONArray4 = new JSONArray();
        Iterator it4 = this.n.iterator();
        while (it4.hasNext()) {
            jSONArray4.put((String) it4.next());
        }
        jSONObject.put("s_uuids_k", jSONArray4);
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeInt(this.c);
        parcel.writeString(this.d);
        parcel.writeList(this.e);
        parcel.writeString(this.f);
        parcel.writeStringList(this.g);
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.l);
        parcel.writeStringList(this.m);
        parcel.writeStringList(this.n);
    }

    public void e(int i) {
        this.k = i;
    }

    public void f(int i) {
        this.i = i;
    }

    public void g(int i) {
        this.h = i;
    }

    public void a(int i) {
        this.c = i;
    }

    public void c(int i) {
        this.l = i;
    }

    public void d(int i) {
        this.j = i;
    }

    public void a(String str) {
        if (str == null) {
            str = "";
        }
        this.d = str;
    }

    public void c(String str) {
        if (str == null) {
            str = "";
        }
        this.f = str;
    }

    public int d() {
        return this.l;
    }

    public int a() {
        return this.c;
    }

    public String c() {
        return this.d;
    }

    public EddystoneData() {
        this.a = "";
        this.c = -1;
        this.d = "";
        this.f = "";
        this.e = new ArrayList();
        this.g = new ArrayList();
        this.m = new ArrayList();
        this.n = new ArrayList();
    }
}
