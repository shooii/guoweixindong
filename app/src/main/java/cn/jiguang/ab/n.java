package cn.jiguang.ab;

import cn.jpush.android.api.JThirdPlatFormInterface;
import com.umeng.commonsdk.deeplink.DeepLinkPresetEvent;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class n {
    public int a;
    public String b;
    public String c;
    public long d;
    public String e;
    public double f;
    public double g;
    public long h;
    private int i = 0;
    private int j = 0;
    private int k = 0;

    public n(int i, String str, String str2, long j, String str3, double d, double d2, long j2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = j;
        this.e = str3;
        this.f = d;
        this.g = d2;
        this.h = j2;
    }

    public JSONObject a(Set<String> set) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", this.a);
            jSONObject.put("appkey", this.b);
            jSONObject.put("sdkver", this.c);
            jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, 0);
            long j = this.d;
            if (j != 0) {
                jSONObject.put("uid", j);
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("opera", str);
            }
            if (a(this.f, this.g)) {
                jSONObject.put("lat", this.f);
                jSONObject.put("lng", this.g);
                jSONObject.put(DeepLinkPresetEvent.UMEventParamTime, this.h);
            }
            if (set != null && !set.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put("fail_ips", jSONArray);
            }
            int i = this.i;
            if (i != 0) {
                jSONObject.put("ips_flag", i);
            }
            int i2 = this.j;
            if (i2 != 0) {
                jSONObject.put("report_flag", i2);
            }
            int i3 = this.k;
            if (i3 >= 0) {
                if (i3 == 0) {
                    i3 = 1;
                }
                jSONObject.put("cert_ver", i3);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public n a(int i) {
        this.k = i;
        return this;
    }

    private static boolean a(double d, double d2) {
        return d > -90.0d && d < 90.0d && d2 > -180.0d && d2 < 180.0d;
    }
}
