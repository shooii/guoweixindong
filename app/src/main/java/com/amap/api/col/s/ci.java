package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.iflytek.sparkchain.utils.DataUtil;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ci {
    private static final String a = cd.c("SRFZHZUVZT3BOa0ZiemZRQQ");
    private static final String b = cd.c("FbGJzX3Nkaw");
    private static final String c = cd.c("SWjJuYVh2eEMwSzVmNklFSmh0UXpVb2xtOVM4eU9Ua3E");
    private static final String d = cd.c("FQU5EU0RLMTA");
    private static final String e = cd.c("FMTAw");
    private static boolean f = false;
    private String g = "";

    public static String c() {
        return cj.a();
    }

    private String d() {
        if (!TextUtils.isEmpty(this.g)) {
            return this.g;
        }
        String strA = bw.a("TUpJaVFGNk5LXHtSX1ZwQlRiV1VVZmtYWU1haV1hYWHCiXJtZcKLdmp8wpFewo1/wphwwoFzZmR8aWp6X2k6XsKDwoF+WGbChGdAScKLwoVXfmNxYEvCjcKLSG7CjGNvwoZtVFZ7WMKXYMKfwo5dZcKHfzZXUG85X0hNOVJrb2U8ZlJGW8KCe8KOV8KQWllrcGrCjcKIT25lUHPCicKGVsKKeG5fwp56XsKbc8KJbUVYR0pqU09gfE5/WT5YeHNAwoDCh1Z4V8KQT3JQYmxQbcKYwpFxdG/Ci3rCmMKQwop+YVbCmWFxwpxBdW07Zjp/ODlAbcKEY1pQwoJowohbV1VmV1laWmtcYGbClXfCk2NvesKdwohdWFnCol/CjWTCmMKicG1ENnAvPFtpcXtfclhfXsKAwolgRWNbS29OwpFafV3CkMKLTcKCwolrU3DCmGnCmX9wdsKPcXDCg3LCnFpGcDVTeTxNWW07bXJePVRfQn3ChGNraFhbwpNcwpXChMKNaFVjeVF8wojChm9YbmvChGDCmHvChGVQWjo0Z3o9djleOztWcVxSfWE9woLChkZdcGTCgVzCjMKUVE12wpV5bcKVwprCnntZworCgsKfwpHCksKnwpHClURURW9YaDtwXU1bck5YX3hSVFZUYlxKWFlua1xeYm9jU8KDa3ZrwpZ5am9Za3jCknR3fA");
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < strA.length(); i++) {
            stringBuffer.append((char) (strA.charAt(i) - (i % 48)));
        }
        String string = stringBuffer.toString();
        StringBuffer stringBuffer2 = new StringBuffer();
        for (int i2 = 0; i2 < string.length() / 2; i2++) {
            stringBuffer2.append((char) ((string.charAt(i2) + string.charAt((string.length() - 1) - i2)) / 2));
        }
        String string2 = stringBuffer2.toString();
        this.g = string2;
        return string2;
    }

    public final String a(String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(cd.c("LdGlk"), str);
            jSONObject.put(cd.c("FZGl1"), str2);
            jSONObject.put(cd.c("AZGl1Mg"), str3);
            jSONObject.put(cd.c("EZGl1Mw"), str4);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        String string = jSONObject.toString();
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        String strA = cl.a();
        if (!TextUtils.isEmpty(strA)) {
            String strA2 = cg.a(dc.a((string + "\u0000").getBytes(), strA.getBytes()));
            if (!TextUtils.isEmpty(strA2)) {
                try {
                    return cd.c("Fa2V5PQ") + URLEncoder.encode(cg.a(ck.a(strA.getBytes(DataUtil.UTF8), ck.a(d())))) + cd.c("SJmRhdGE9") + URLEncoder.encode(strA2);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
        return null;
    }

    public final synchronized Map<String, String> b() {
        if (f) {
            return null;
        }
        f = true;
        HashMap map = new HashMap();
        map.put(cd.c("FZW50"), cd.c("FMg"));
        StringBuilder sb = new StringBuilder();
        sb.append(cd.c("SY2hhbm5lbD0"));
        String str = b;
        sb.append(str);
        sb.append(cd.c("SJmRpdj0"));
        String str2 = d;
        sb.append(str2);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(str2);
        stringBuffer.append(cd.c("FQA"));
        stringBuffer.append(c);
        String strA = cl.a(stringBuffer.toString());
        sb.append(cd.c("FJnNpZ249"));
        sb.append(strA.toUpperCase(Locale.US));
        sb.append(cd.c("SJm91dHB1dD1qc29u") + "\u0000");
        map.put(cd.c("FaW4"), cg.a(dc.a(sb.toString().getBytes(), a.getBytes())));
        map.put(cd.c("Sa2V5dA"), e);
        return map;
    }

    public static String a(Context context, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt(cd.c("UY29kZQ")) == 1) {
                String strOptString = new JSONObject(jSONObject.optString(cd.c("FZGF0YQ"))).optString(cd.c("FYWRpdQ"));
                if (!TextUtils.isEmpty(strOptString)) {
                    cj.a(strOptString);
                    ce.a(context).a(strOptString);
                    return strOptString;
                }
                return "";
            }
            return "";
        } catch (JSONException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static bv$a a() {
        return new ci$1();
    }
}
