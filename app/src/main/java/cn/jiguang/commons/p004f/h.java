package cn.jiguang.commons.p004f;

import android.text.TextUtils;
import cn.jiguang.commons.J.e;
import cn.jiguang.commons.p005g.p;
import cn.jiguang.commons.w.a;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class h {
    private static final Pattern a = Pattern.compile("^\\s*\\[\\s*(\\d*)\\s*,\\s*(\\d*)\\s*\\]\\s*$");

    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    private static boolean a(JSONObject jSONObject) {
        byte b;
        String strOptString = jSONObject.optString("type");
        if (TextUtils.isEmpty(strOptString)) {
            return false;
        }
        if (!a(jSONObject.optString("sdk_range"))) {
            a.a("ResetConfigurationHelper", "skip config " + strOptString + " due to sdk version");
            return false;
        }
        try {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != -363875687) {
                if (iHashCode != 3327218) {
                    if (iHashCode == 3582119 && strOptString.equals("uaid")) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                } else if (strOptString.equals("loc2")) {
                    b = 0;
                } else {
                    b = -1;
                }
            } else if (strOptString.equals("data_conf")) {
                b = 1;
            } else {
                b = -1;
            }
            if (b == 0) {
                e.i().a((f) new h$a());
                a.a("ResetConfigurationHelper", "location config updated");
                return true;
            }
            if (b == 1) {
                j.j().a((f) new h$b());
                a.a("ResetConfigurationHelper", "data config updated");
                return true;
            }
            if (b != 2) {
                a.f("ResetConfigurationHelper", "unknown config type: ".concat(strOptString));
                return false;
            }
            cn.jiguang.commons.K.a.e().c(cn.jiguang.commons.L.h.a());
            a.a("ResetConfigurationHelper", "uaid config updated");
            return true;
        } catch (Exception e) {
            a.a("ResetConfigurationHelper", strOptString + " config update failed", e);
            return false;
        }
    }

    public static void c(JSONObject jSONObject) {
        if (jSONObject == null) {
            a.f("ResetConfigurationHelper", "jsonContent is null");
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("configs");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            a.f("ResetConfigurationHelper", "configs is empty");
            return;
        }
        a.a("ResetConfigurationHelper", "reset config start, count=" + jSONArrayOptJSONArray.length());
        int i = 0;
        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
            try {
                if (a(jSONArrayOptJSONArray.getJSONObject(i2))) {
                    i++;
                }
            } catch (Exception e) {
                a.a("ResetConfigurationHelper", "process config[" + i2 + "] failed", e);
            }
        }
        a.a("ResetConfigurationHelper", "reset config done, success=" + i + "/" + jSONArrayOptJSONArray.length());
    }

    private static boolean a(String str) {
        int i;
        int i2;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            Matcher matcher = a.matcher(str.trim());
            if (!matcher.matches()) {
                a.f("ResetConfigurationHelper", "invalid sdk range format: ".concat(str));
                return true;
            }
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            int iF = p.e().f();
            if (!TextUtils.isEmpty(strGroup) && iF < (i2 = Integer.parseInt(strGroup))) {
                a.a("ResetConfigurationHelper", "sdk version " + iF + " < min " + i2);
                return false;
            }
            if (TextUtils.isEmpty(strGroup2) || iF <= (i = Integer.parseInt(strGroup2))) {
                return true;
            }
            a.a("ResetConfigurationHelper", "sdk version " + iF + " > max " + i);
            return false;
        } catch (NumberFormatException unused) {
            a.f("ResetConfigurationHelper", "parse sdk range failed: " + str);
            return true;
        }
    }
}
