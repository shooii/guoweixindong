package cn.jiguang.commons.p001c;

import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e {
    public String a;
    public String c;
    public String d;
    public int e;
    public int f;
    public int g;
    public String h;
    public String i;
    public String j;
    public long k;
    public long l;
    public String[] m;
    public String[] n;

    public JSONObject a(int i) {
        try {
            return new JSONObject().put("pkg", a(this.c, i)).put("install_time", this.k).put("update_time", this.l).put("sign_md5", this.h).put("sign_sha1", this.i).put("sign_sha256", this.j);
        } catch (JSONException unused) {
            return null;
        }
    }

    public JSONObject c(int i) {
        try {
            return new JSONObject().put("name", this.a).put("pkg", a(this.c, i)).put("ver_name", this.d).put("ver_code", this.e).put("pers", Arrays.toString(this.m));
        } catch (JSONException unused) {
            return null;
        }
    }

    public JSONObject d(int i) {
        try {
            return new JSONObject().put("n", this.a).put("p", a(this.c, i)).put("vn", this.d).put("c", this.e).put("t", this.f).put("it", this.k).put("ut", this.l).put("sm", this.h).put("ss", this.i).put("sa", this.j);
        } catch (JSONException unused) {
            return null;
        }
    }

    public JSONObject e(int i) {
        try {
            return new JSONObject().put("name", this.a).put("pkg", a(this.c, i)).put("ver_name", this.d).put("ver_code", this.e).put("install_type", this.f).put("install_time", this.k).put("update_time", this.l);
        } catch (JSONException unused) {
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            e eVar = (e) obj;
            if (this.e != eVar.e) {
                return false;
            }
            String str = this.c;
            String str2 = eVar.c;
            if (str != null) {
                return str.equals(str2);
            }
            if (str2 == null) {
                return true;
            }
        }
        return false;
    }

    public JSONObject f(int i) {
        try {
            return new JSONObject().put("pkg", a(this.c, i)).put("ver_name", this.d).put("third_sdk", this.g);
        } catch (JSONException unused) {
            return null;
        }
    }

    public String toString() {
        return "JAppInfo{appName='" + this.a + "', packageName='" + this.c + "', versionName='" + this.d + "', versionCode=" + this.e + ", installType=" + this.f + ", thirdSdkType=" + this.g + ", signMd5='" + this.h + "', signSha1='" + this.i + "', signSha256='" + this.j + "', firstInstallTime=" + this.k + ", lastUpdateTime=" + this.l + ", requestedPermissions=" + Arrays.toString(this.m) + '}';
    }

    private static CharSequence a(CharSequence charSequence, int i) {
        return (i < 0 || i >= charSequence.length()) ? charSequence : charSequence.subSequence(0, i);
    }
}
