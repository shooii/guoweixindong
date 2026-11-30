package com.amap.api.col.s;

import android.content.Context;
import com.iflytek.sparkchain.utils.DataUtil;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cu extends by {
    public JSONObject a = null;
    public Context b = null;

    @Override // com.amap.api.col.s.dm
    public final String c() {
        return "core";
    }

    @Override // com.amap.api.col.s.dm
    public final Map<String, String> e() {
        return null;
    }

    @Override // com.amap.api.col.s.dm
    public final Map<String, String> f() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/x-www-form-urlencoded");
        map.put("Accept-Encoding", "gzip");
        map.put("User-Agent", "AMAP SDK Android core 4.2.9");
        map.put("X-INFO", bu.a(this.b));
        map.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "4.2.9", "core"));
        map.put("logversion", "2.1");
        return map;
    }

    @Override // com.amap.api.col.s.dm
    public final byte[] g() {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            JSONObject jSONObject = this.a;
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    stringBuffer.append(next + "=" + URLEncoder.encode(this.a.get(next).toString(), DataUtil.UTF8) + "&");
                }
            }
            stringBuffer.append("output=json");
            String strF = br.f(this.b);
            stringBuffer.append("&key=".concat(String.valueOf(strF)));
            String strA = bu.a();
            stringBuffer.append("&ts=".concat(String.valueOf(strA)));
            stringBuffer.append("&scode=" + bu.a(this.b, strA, "key=".concat(String.valueOf(strF))));
            return stringBuffer.toString().getBytes(DataUtil.UTF8);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.amap.api.col.s.dm
    public final String h() {
        return bx.a().b() ? "https://restsdk.amap.com/sdk/compliance/params" : "http://restsdk.amap.com/sdk/compliance/params";
    }
}
