package defpackage;

import android.content.Context;
import com.huawei.hms.framework.common.ContainerUtils;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ck5 extends zq5 {
    public JSONObject l = null;
    public Context m = null;

    @Override // defpackage.fl5
    public final Map b() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/x-www-form-urlencoded");
        map.put("Accept-Encoding", "gzip");
        map.put("User-Agent", "AMAP SDK Android core 4.3.15");
        map.put("X-INFO", vq5.b(this.m));
        map.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "4.3.15", "core"));
        map.put("logversion", "2.1");
        return map;
    }

    @Override // defpackage.fl5
    public final String j() {
        return yq5.b().h() ? "https://restsdk.amap.com/sdk/compliance/params" : "http://restsdk.amap.com/sdk/compliance/params";
    }

    @Override // defpackage.fl5
    public final Map q() {
        return null;
    }

    @Override // defpackage.fl5
    public final byte[] r() {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            JSONObject jSONObject = this.l;
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    stringBuffer.append(next + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.l.get(next).toString(), "utf-8") + ContainerUtils.FIELD_DELIMITER);
                }
            }
            stringBuffer.append("output=json");
            String strJ = tq5.j(this.m);
            stringBuffer.append("&key=".concat(String.valueOf(strJ)));
            String strA = vq5.a();
            stringBuffer.append("&ts=".concat(String.valueOf(strA)));
            stringBuffer.append("&scode=" + vq5.c(this.m, strA, "key=".concat(String.valueOf(strJ))));
            return stringBuffer.toString().getBytes("utf-8");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // defpackage.fl5
    public final String t() {
        return "core";
    }
}
