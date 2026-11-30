package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.ServiceSettings;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class b<T, V> extends a<T, V> {
    public b(Context context, T t) {
        super(context, t);
    }

    public static String b(String str) {
        if (str == null) {
            return str;
        }
        try {
            return URLEncoder.encode(str, DataUtil.UTF8);
        } catch (UnsupportedEncodingException e) {
            j.a(e, "ProtocalHandler", "strEncoderUnsupportedEncodingException");
            return "";
        } catch (Exception e2) {
            j.a(e2, "ProtocalHandler", "strEncoderException");
            return "";
        }
    }

    private static String c(String str) {
        String[] strArrSplit = str.split("&");
        Arrays.sort(strArrSplit);
        StringBuffer stringBuffer = new StringBuffer();
        for (String str2 : strArrSplit) {
            stringBuffer.append(e(str2));
            stringBuffer.append("&");
        }
        String string = stringBuffer.toString();
        return string.length() > 1 ? (String) string.subSequence(0, string.length() - 1) : str;
    }

    private static String e(String str) {
        if (str == null) {
            return str;
        }
        try {
            return URLDecoder.decode(str, DataUtil.UTF8);
        } catch (UnsupportedEncodingException e) {
            j.a(e, "ProtocalHandler", "strReEncoder");
            return "";
        } catch (Exception e2) {
            j.a(e2, "ProtocalHandler", "strReEncoderException");
            return "";
        }
    }

    @Override // com.amap.api.col.s.a
    public abstract V a(String str) throws AMapException;

    @Override // com.amap.api.col.s.a
    public abstract String a_();

    @Override // com.amap.api.col.s.a, com.amap.api.col.s.dm
    public Map<String, String> f() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/x-www-form-urlencoded");
        map.put("Accept-Encoding", "gzip");
        map.put("User-Agent", "AMAP SDK Android Search 9.4.0");
        map.put("X-INFO", bu.a(((a) this).e));
        map.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "9.4.0", "sea"));
        map.put("logversion", "2.1");
        return map;
    }

    @Override // com.amap.api.col.s.dm
    public byte[] g() {
        try {
            String strA_ = a_();
            StringBuffer stringBuffer = new StringBuffer();
            if (strA_ != null) {
                stringBuffer.append(strA_);
                stringBuffer.append("&");
            }
            stringBuffer.append("language=");
            stringBuffer.append(ServiceSettings.getInstance().getLanguage());
            String string = stringBuffer.toString();
            String strC = c(string);
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(string);
            String strA = bu.a();
            stringBuffer2.append("&ts=".concat(String.valueOf(strA)));
            stringBuffer2.append("&scode=" + bu.a(((a) this).e, strA, strC));
            return stringBuffer2.toString().getBytes(DataUtil.UTF8);
        } catch (Throwable th) {
            j.a(th, "ProtocalHandler", "getEntity");
            return null;
        }
    }

    @Override // com.amap.api.col.s.a, com.amap.api.col.s.dm
    public Map<String, String> e() {
        return null;
    }
}
