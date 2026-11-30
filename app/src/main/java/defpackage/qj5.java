package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class qj5 {
    public static final String b = fr5.t("SRFZHZUVZT3BOa0ZiemZRQQ");
    public static final String c = fr5.t("FbGJzX3Nkaw");
    public static final String d = fr5.t("SWjJuYVh2eEMwSzVmNklFSmh0UXpVb2xtOVM4eU9Ua3E");
    public static final String e = fr5.t("FQU5EU0RLMTA");
    public static final String f = fr5.t("FMTAw");
    public static boolean g = false;
    public String a = "";

    public static String a(Context context, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt(fr5.t("UY29kZQ")) != 1) {
                return "";
            }
            String strOptString = new JSONObject(jSONObject.optString(fr5.t("FZGF0YQ"))).optString(fr5.t("FYWRpdQ"));
            if (TextUtils.isEmpty(strOptString)) {
                return "";
            }
            rj5.b(strOptString);
            ij5.a(context).c(strOptString);
            return strOptString;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static wq5$c c() {
        return new qj5$a();
    }

    public static String e() {
        return rj5.a();
    }

    public final String b(String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(fr5.t("LdGlk"), str);
            jSONObject.put(fr5.t("FZGl1"), str2);
            jSONObject.put(fr5.t("AZGl1Mg"), str3);
            jSONObject.put(fr5.t("EZGl1Mw"), str4);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        String string = jSONObject.toString();
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        String strB = tj5.b();
        if (!TextUtils.isEmpty(strB)) {
            String strA = oj5.a(rk5.a((string + "\u0000").getBytes(), strB.getBytes()));
            if (!TextUtils.isEmpty(strA)) {
                try {
                    return fr5.t("Fa2V5PQ") + URLEncoder.encode(oj5.a(sj5.b(strB.getBytes("utf-8"), sj5.a(f())))) + fr5.t("SJmRhdGE9") + URLEncoder.encode(strA);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
        return null;
    }

    public final synchronized Map d() {
        if (g) {
            return null;
        }
        g = true;
        HashMap map = new HashMap();
        map.put(fr5.t("FZW50"), fr5.t("FMg"));
        StringBuilder sb = new StringBuilder();
        sb.append(fr5.t("SY2hhbm5lbD0"));
        String str = c;
        sb.append(str);
        sb.append(fr5.t("SJmRpdj0"));
        String str2 = e;
        sb.append(str2);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(str2);
        stringBuffer.append(fr5.t("FQA"));
        stringBuffer.append(d);
        String strD = tj5.d(stringBuffer.toString());
        sb.append(fr5.t("FJnNpZ249"));
        sb.append(strD.toUpperCase(Locale.US));
        sb.append(fr5.t("SJm91dHB1dD1qc29u") + "\u0000");
        map.put(fr5.t("FaW4"), oj5.a(rk5.a(sb.toString().getBytes(), b.getBytes())));
        map.put(fr5.t("Sa2V5dA"), f);
        return map;
    }

    public final String f() {
        if (!TextUtils.isEmpty(this.a)) {
            return this.a;
        }
        String strA = xq5.a("TUpJaVFGNk5LXHtSX1ZwQlRiV1VVZmtYWU1haV1hYWHCiXJtZcKLdmp8wpFewo1/wphwwoFzZmR8aWp6X2k6XsKDwoF+WGbChGdAScKLwoVXfmNxYEvCjcKLSG7CjGNvwoZtVFZ7WMKXYMKfwo5dZcKHfzZXUG85X0hNOVJrb2U8ZlJGW8KCe8KOV8KQWllrcGrCjcKIT25lUHPCicKGVsKKeG5fwp56XsKbc8KJbUVYR0pqU09gfE5/WT5YeHNAwoDCh1Z4V8KQT3JQYmxQbcKYwpFxdG/Ci3rCmMKQwop+YVbCmWFxwpxBdW07Zjp/ODlAbcKEY1pQwoJowohbV1VmV1laWmtcYGbClXfCk2NvesKdwohdWFnCol/CjWTCmMKicG1ENnAvPFtpcXtfclhfXsKAwolgRWNbS29OwpFafV3CkMKLTcKCwolrU3DCmGnCmX9wdsKPcXDCg3LCnFpGcDVTeTxNWW07bXJePVRfQn3ChGNraFhbwpNcwpXChMKNaFVjeVF8wojChm9YbmvChGDCmHvChGVQWjo0Z3o9djleOztWcVxSfWE9woLChkZdcGTCgVzCjMKUVE12wpV5bcKVwprCnntZworCgsKfwpHCksKnwpHClURURW9YaDtwXU1bck5YX3hSVFZUYlxKWFlua1xeYm9jU8KDa3ZrwpZ5am9Za3jCknR3fA");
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
        this.a = string2;
        return string2;
    }
}
