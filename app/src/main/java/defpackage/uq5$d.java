package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Build$VERSION;
import android.text.TextUtils;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class uq5$d extends bl5 {
    public String o;
    public Map p;
    public String q;
    public String r;
    public String s;

    public uq5$d(Context context, er5 er5Var, String str, String str2, String str3, String str4) {
        super(context, er5Var);
        this.o = str;
        this.p = null;
        this.q = str2;
        this.r = str3;
        this.s = str4;
        f(fl5$c.HTTPS);
        d(fl5$a.FIX);
    }

    public static String U(String str, String str2) {
        try {
            return !TextUtils.isEmpty(str2) ? Uri.parse(str).buildUpon().encodedAuthority(str2).build().toString() : str;
        } catch (Throwable unused) {
            return str;
        }
    }

    @Override // defpackage.bl5
    public final byte[] O() {
        return null;
    }

    @Override // defpackage.bl5
    public final byte[] P() {
        String strW = wq5.W(this.l);
        if (!TextUtils.isEmpty(strW)) {
            strW = ar5.a(new StringBuilder(strW).reverse().toString());
        }
        HashMap map = new HashMap();
        map.put("authkey", TextUtils.isEmpty(this.o) ? "" : this.o);
        map.put("plattype", "android");
        map.put("ccver", SdkVersion.MINI_VERSION);
        map.put("product", this.m.a());
        map.put("version", this.m.e());
        map.put("output", "json");
        StringBuilder sb = new StringBuilder();
        sb.append(Build$VERSION.SDK_INT);
        map.put("androidversion", sb.toString());
        map.put("deviceId", strW);
        map.put("manufacture", Build.MANUFACTURER);
        Map map2 = this.p;
        if (map2 != null && !map2.isEmpty()) {
            map.putAll(this.p);
        }
        map.put("abitype", fr5.c(this.l));
        map.put("ext", this.m.g());
        return fr5.n(fr5.e(map));
    }

    @Override // defpackage.bl5
    public final String Q() {
        return "3.0";
    }

    @Override // defpackage.fl5
    public final Map b() {
        if (TextUtils.isEmpty(this.s)) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("host", this.s);
        return map;
    }

    @Override // defpackage.fl5
    public final String j() {
        return U("https://restsdk.amap.com/v3/iasdkauth", this.q);
    }

    @Override // defpackage.zq5, defpackage.fl5
    public final String m() {
        return U("https://dualstack-arestapi.amap.com/v3/iasdkauth", this.r);
    }

    @Override // defpackage.fl5
    public final String s() {
        return !TextUtils.isEmpty(this.s) ? this.s : super.s();
    }
}
