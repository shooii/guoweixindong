package defpackage;

import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption$GeoLanguage;
import com.umeng.analytics.pro.g;
import com.umeng.commonsdk.statistics.SdkVersion;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class yo5 extends AMapLocation {
    public String J;
    public String K;
    public String L;
    public int M;
    public String N;
    public int O;
    public String P;
    public JSONObject Q;
    public String R;
    public boolean S;
    public String T;
    public String U;
    public String V;

    public yo5(String str) {
        super(str);
        this.J = "";
        this.K = null;
        this.L = "";
        this.N = "";
        this.O = 0;
        this.P = "new";
        this.Q = null;
        this.R = "";
        this.S = true;
        this.T = String.valueOf(AMapLocationClientOption$GeoLanguage.DEFAULT);
        this.U = "";
        this.V = null;
    }

    public final String A() {
        return this.N;
    }

    public final void B(String str) {
        this.N = str;
    }

    public final String C() {
        return this.P;
    }

    public final void D(String str) {
        this.P = str;
    }

    public final JSONObject E() {
        return this.Q;
    }

    public final void F(String str) {
        this.T = str;
    }

    public final String G() {
        return this.R;
    }

    public final void H(String str) {
        this.J = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.location.Location, com.amap.api.location.AMapLocation, yo5] */
    public final yo5 I() {
        String strG = G();
        if (TextUtils.isEmpty(strG)) {
            return null;
        }
        String[] strArrSplit = strG.split(",");
        if (strArrSplit.length != 3) {
            return null;
        }
        ?? yo5Var = new yo5("");
        yo5Var.setProvider(getProvider());
        yo5Var.setLongitude(gq5.J(strArrSplit[0]));
        yo5Var.setLatitude(gq5.J(strArrSplit[1]));
        yo5Var.setAccuracy(gq5.O(strArrSplit[2]));
        yo5Var.setCityCode(getCityCode());
        yo5Var.setAdCode(getAdCode());
        yo5Var.setCountry(getCountry());
        yo5Var.setProvince(getProvince());
        yo5Var.setCity(getCity());
        yo5Var.setTime(getTime());
        yo5Var.D(C());
        yo5Var.z(String.valueOf(y()));
        if (gq5.r(yo5Var)) {
            return yo5Var;
        }
        return null;
    }

    public final void J(String str) {
        this.V = str;
    }

    public final void K(String str) {
        this.R = str;
    }

    public final boolean L() {
        return this.S;
    }

    public final String M() {
        return this.T;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (String str2 : str.split("\\*")) {
            if (!TextUtils.isEmpty(str2)) {
                String[] strArrSplit = str2.split(",");
                setLongitude(gq5.J(strArrSplit[0]));
                setLatitude(gq5.J(strArrSplit[1]));
                setAccuracy(gq5.S(strArrSplit[2]));
                break;
            }
        }
        this.U = str;
    }

    public final String O() {
        return this.V;
    }

    public final int P() {
        return this.O;
    }

    public final String q() {
        return this.K;
    }

    public final void r(int i) {
        this.O = i;
    }

    public final void s(String str) {
        this.K = str;
    }

    public final void setLocationType(int i) {
        if (i == 2 || i == 4 || i == 9) {
            vp5.a(this);
        }
        super.setLocationType(i);
    }

    public final void t(JSONObject jSONObject) {
        this.Q = jSONObject;
    }

    public final JSONObject toJson(int i) {
        try {
            JSONObject json = super.toJson(i);
            if (i == 1) {
                json.put("retype", this.N);
                json.put("cens", this.U);
                json.put("coord", this.M);
                json.put("mcell", this.R);
                json.put("desc", this.J);
                json.put("address", getAddress());
                if (this.Q != null && gq5.u(json, "offpct")) {
                    json.put("offpct", this.Q.getString("offpct"));
                }
            } else if (i != 2 && i != 3) {
                return json;
            }
            json.put(g.y, this.P);
            json.put("isReversegeo", this.S);
            json.put("geoLanguage", this.T);
            return json;
        } catch (Throwable th) {
            xp5.h(th, "AmapLoc", "toStr");
            return null;
        }
    }

    public final String toStr(int i) {
        JSONObject json;
        try {
            json = toJson(i);
            json.put("nb", this.V);
        } catch (Throwable th) {
            xp5.h(th, "AMapLocation", "toStr part2");
            json = null;
        }
        if (json == null) {
            return null;
        }
        return json.toString();
    }

    public final void u(boolean z) {
        this.S = z;
    }

    public final String v() {
        return this.L;
    }

    public final void w(String str) {
        this.L = str;
    }

    public final void x(JSONObject jSONObject) {
        try {
            xp5.f(this, jSONObject);
            D(jSONObject.optString(g.y, this.P));
            B(jSONObject.optString("retype", this.N));
            N(jSONObject.optString("cens", this.U));
            H(jSONObject.optString("desc", this.J));
            z(jSONObject.optString("coord", String.valueOf(this.M)));
            K(jSONObject.optString("mcell", this.R));
            u(jSONObject.optBoolean("isReversegeo", this.S));
            F(jSONObject.optString("geoLanguage", this.T));
            if (gq5.u(jSONObject, "poiid")) {
                setBuildingId(jSONObject.optString("poiid"));
            }
            if (gq5.u(jSONObject, "pid")) {
                setBuildingId(jSONObject.optString("pid"));
            }
            if (gq5.u(jSONObject, "floor")) {
                setFloor(jSONObject.optString("floor"));
            }
            if (gq5.u(jSONObject, "flr")) {
                setFloor(jSONObject.optString("flr"));
            }
        } catch (Throwable th) {
            xp5.h(th, "AmapLoc", "AmapLoc");
        }
    }

    public final int y() {
        return this.M;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    public final void z(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            i = -1;
        } else if (str.equals("0")) {
            i = 0;
        } else if (str.equals(SdkVersion.MINI_VERSION)) {
            i = 1;
        } else {
            i = -1;
        }
        this.M = i;
        super.setCoordType(i == 0 ? "WGS84" : "GCJ02");
    }

    public final String toStr() {
        return toStr(1);
    }
}
