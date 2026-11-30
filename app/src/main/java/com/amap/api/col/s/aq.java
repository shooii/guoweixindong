package com.amap.api.col.s;

import android.content.Context;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.service.WakedResultReceiver;
import com.amap.api.services.core.AMapException;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class aq extends a<String, String> {
    private String k;

    public aq(Context context, String str) {
        super(context, str);
        this.k = str;
    }

    private static String b(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strA = r.a(jSONObject, JThirdPlatFormInterface.KEY_CODE);
            String strA2 = r.a(jSONObject, "message");
            if (WakedResultReceiver.CONTEXT_KEY.equals(strA)) {
                return r.a(jSONObject, "transfer_url");
            }
            if ("0".equals(strA)) {
                throw new AMapException(AMapException.AMAP_SERVICE_UNKNOWN_ERROR, 0, strA2);
            }
            if (WakedResultReceiver.WAKE_TYPE_KEY.equals(strA)) {
                throw new AMapException(AMapException.AMAP_SHARE_FAILURE, 0, strA2);
            }
            if ("3".equals(strA)) {
                throw new AMapException(AMapException.AMAP_SERVICE_INVALID_PARAMS, 0, strA2);
            }
            if ("4".equals(strA)) {
                throw new AMapException("用户签名未通过", 0, strA2);
            }
            if ("5".equals(strA)) {
                throw new AMapException(AMapException.AMAP_SHARE_LICENSE_IS_EXPIRED, 0, strA2);
            }
            return null;
        } catch (JSONException e) {
            j.a(e, "ShareUrlSearchHandler", "paseJSON");
            return null;
        }
    }

    @Override // com.amap.api.col.s.a
    public final /* synthetic */ String a(String str) throws AMapException {
        return b(str);
    }

    @Override // com.amap.api.col.s.a
    public final String a_() {
        return null;
    }

    @Override // com.amap.api.col.s.a, com.amap.api.col.s.dm
    public final Map<String, String> e() {
        byte[] bArrA;
        StringBuilder sb = new StringBuilder("channel=open_api&flag=1");
        sb.append("&address=" + URLEncoder.encode(this.k));
        StringBuffer stringBuffer = new StringBuffer("open_api1");
        stringBuffer.append(this.k);
        stringBuffer.append("@8UbJH6N2szojnTHONAWzB6K7N1kaj7Y0iUMarxac");
        String strA = bz.a(stringBuffer.toString());
        sb.append("&sign=");
        sb.append(strA.toUpperCase(Locale.US));
        sb.append("&output=json");
        try {
            bArrA = ba.a(sb.toString().getBytes(DataUtil.UTF8), "Yaynpa84IKOfasFx".getBytes(DataUtil.UTF8));
        } catch (UnsupportedEncodingException e) {
            j.a(e, "ShareUrlSearchHandler", "getParams");
            bArrA = null;
        }
        HashMap map = new HashMap();
        map.put("ent", WakedResultReceiver.WAKE_TYPE_KEY);
        map.put("in", bw.b(bArrA));
        map.put("keyt", "openapi");
        return map;
    }

    @Override // com.amap.api.col.s.dm
    public final String h() {
        return i.f();
    }
}
