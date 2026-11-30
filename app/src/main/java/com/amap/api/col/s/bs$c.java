package com.amap.api.col.s;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Build$VERSION;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bs$c extends dh {
    private String d;
    private Map<String, String> e;
    private String f;
    private String k;
    private String l;

    public bs$c(Context context, cc ccVar, String str, String str2, String str3, String str4) {
        super(context, ccVar);
        this.d = str;
        this.e = null;
        this.f = str2;
        this.k = str3;
        this.l = str4;
        a(dm$c.HTTPS);
        a(dm$a.FIX);
    }

    private static String a(String str, String str2) {
        try {
            return !TextUtils.isEmpty(str2) ? Uri.parse(str).buildUpon().encodedAuthority(str2).build().toString() : str;
        } catch (Throwable unused) {
            return str;
        }
    }

    @Override // com.amap.api.col.s.dh
    public final byte[] b() {
        String strQ = bv.q(((dh) this).a);
        if (!TextUtils.isEmpty(strQ)) {
            strQ = bz.a(new StringBuilder(strQ).reverse().toString());
        }
        HashMap map = new HashMap();
        map.put("authkey", TextUtils.isEmpty(this.d) ? "" : this.d);
        map.put("plattype", "android");
        map.put("product", ((dh) this).b.b());
        map.put("version", ((dh) this).b.c());
        map.put("output", "json");
        StringBuilder sb = new StringBuilder();
        sb.append(Build$VERSION.SDK_INT);
        map.put("androidversion", sb.toString());
        map.put("deviceId", strQ);
        map.put("manufacture", Build.MANUFACTURER);
        Map<String, String> map2 = this.e;
        if (map2 != null && !map2.isEmpty()) {
            map.putAll(this.e);
        }
        map.put("abitype", cd.a(((dh) this).a));
        map.put("ext", ((dh) this).b.e());
        return cd.a(cd.a(map));
    }

    @Override // com.amap.api.col.s.dh
    public final String d() {
        return "3.0";
    }

    @Override // com.amap.api.col.s.dm
    public final Map<String, String> f() {
        if (TextUtils.isEmpty(this.l)) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("host", this.l);
        return map;
    }

    @Override // com.amap.api.col.s.dm
    public final String h() {
        return a("https://restsdk.amap.com/v3/iasdkauth", this.f);
    }

    @Override // com.amap.api.col.s.dm
    public final String i() {
        return !TextUtils.isEmpty(this.l) ? this.l : super.i();
    }

    @Override // com.amap.api.col.s.by, com.amap.api.col.s.dm
    public final String a() {
        return a("https://dualstack-arestapi.amap.com/v3/iasdkauth", this.k);
    }
}
