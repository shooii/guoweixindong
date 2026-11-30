package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Build;
import android.os.Build$VERSION;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cr$b extends es {
    private String f;
    private Map<String, String> g;
    private boolean h;

    public cr$b(Context context, da daVar, String str, Map<String, String> map) {
        super(context, daVar);
        this.f = str;
        this.g = map;
        this.h = true;
    }

    private Map<String, String> q() {
        String strV = cu.v(this.a);
        if (TextUtils.isEmpty(strV)) {
            strV = cu.i(this.a);
        }
        if (!TextUtils.isEmpty(strV)) {
            strV = cx.b(new StringBuilder(strV).reverse().toString());
        }
        HashMap map = new HashMap();
        map.put("authkey", this.f);
        map.put("plattype", "android");
        map.put("product", this.b.a());
        map.put("version", this.b.b());
        map.put("output", "json");
        map.put("androidversion", Build$VERSION.SDK_INT + "");
        map.put("deviceId", strV);
        map.put("manufacture", Build.MANUFACTURER);
        Map<String, String> map2 = this.g;
        if (map2 != null && !map2.isEmpty()) {
            map.putAll(this.g);
        }
        map.put("abitype", db.a(this.a));
        map.put("ext", this.b.e());
        return map;
    }

    public boolean a() {
        return this.h;
    }

    @Override // com.amap.api.mapcore2d.es
    public byte[] b() {
        return null;
    }

    @Override // com.amap.api.mapcore2d.es
    public byte[] c() {
        return db.a(db.a(q()));
    }

    @Override // com.amap.api.mapcore2d.es
    public String d() {
        return "3.0";
    }

    @Override // com.amap.api.mapcore2d.ew
    public Map<String, String> f() {
        return null;
    }

    @Override // com.amap.api.mapcore2d.ew
    public String h() {
        return this.h ? "https://restapi.amap.com/v3/iasdkauth" : "http://restapi.amap.com/v3/iasdkauth";
    }
}
