package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class bc {
    public static final String[] a = {"um_plus_game_level", "um_plus_game_pay", "um_plus_game_buy", "um_plus_game_use", "um_plus_game_bonus"};
    public static final String[] b = {"id", "ts", g.ac, "__ct__", "pn", "ds"};
    public static final String c = "^(?!\\d)[a-zA-Z0-9_\\-\\+\\.]{1,}$";
    public static final int d = 128;
    public static final int e = 256;
    public static final int f = 100;
    private bc$a h;
    private String i;
    private String j;
    private boolean k;
    private Map<String, String> l = null;
    private Map<String, Object> m = null;
    JSONObject g = null;

    private JSONObject a(String str, String str2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            if (str2 == null) {
                jSONArray.put(az.i);
                jSONObject.put(cl.g, jSONArray);
                jSONObject.put("pid", "");
                jSONObject.put("msg", str);
                return jSONObject;
            }
            if (str2.getBytes().length > 256) {
                if (z) {
                    jSONArray.put(az.m);
                } else {
                    jSONArray.put(az.j);
                }
                jSONObject.put(cl.g, jSONArray);
                if (str2.length() > 256) {
                    str2 = str2.substring(0, e);
                }
                jSONObject.put("pid", str2);
                jSONObject.put("msg", str);
            }
            return jSONObject;
        } catch (Throwable unused) {
        }
    }

    private JSONObject b(String str, Object obj) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            if (str == null) {
                jSONArray.put(az.o);
                jSONObject.put("pid", "");
            } else if (TextUtils.isEmpty(str.trim())) {
                jSONArray.put(az.l);
                jSONObject.put("pid", "");
            } else {
                boolean z = str.trim().getBytes().length > 128;
                if (Arrays.asList(b).contains(str)) {
                    jSONArray.put(az.g);
                    jSONObject.put("pid", str);
                }
                if (!Pattern.matches(c, str)) {
                    jSONArray.put(az.p);
                    jSONObject.put("pid", str);
                }
                if (z) {
                    jSONArray.put(az.h);
                    if (str.length() > 128) {
                        str = str.substring(0, d);
                    }
                    jSONObject.put("pid", str);
                }
            }
            if (jSONArray.length() > 0) {
                jSONObject.put(cl.g, jSONArray);
                jSONObject.put("msg", obj);
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    private JSONObject c(String str, Object obj) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (obj instanceof String) {
                return a(str, (String) obj, false);
            }
            if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof Float) || (obj instanceof Double)) {
                return jSONObject;
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(az.q);
            jSONObject.put(cl.g, jSONArray);
            jSONObject.put("pid", obj.getClass().getName());
            jSONObject.put("msg", str);
            return jSONObject;
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0072 A[PHI: r4
  0x0072: PHI (r4v6 java.lang.String) = (r4v5 java.lang.String), (r4v7 java.lang.String) binds: [B:20:0x005c, B:23:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    private void h() {
        String str;
        try {
            JSONArray jSONArray = new JSONArray();
            String str2 = this.i;
            String strSubstring = "";
            if (str2 == null) {
                jSONArray.put(az.a);
            } else if (TextUtils.isEmpty(str2.trim())) {
                jSONArray.put(az.b);
            } else {
                boolean z = this.i.trim().getBytes().length > 128;
                if (Arrays.asList(a).contains(this.i)) {
                    jSONArray.put(az.c);
                    str = this.i;
                } else {
                    str = null;
                }
                if (!Pattern.matches(c, this.i)) {
                    jSONArray.put(az.e);
                    str = this.i;
                }
                if (z) {
                    jSONArray.put(az.d);
                    int length = this.i.length();
                    str = this.i;
                    if (length > 128) {
                        strSubstring = str.substring(0, d);
                    } else {
                        strSubstring = str;
                    }
                } else {
                    strSubstring = str;
                }
            }
            if (strSubstring != null) {
                this.g.put("eID", strSubstring);
                if (jSONArray.length() > 0) {
                    this.g.put(cl.g, jSONArray);
                }
            }
        } catch (Throwable unused) {
        }
    }

    private void i() {
        try {
            h();
            JSONObject jSONObjectA = a(this.i, this.j, true);
            if (jSONObjectA.length() > 0) {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObjectA);
                JSONObject jSONObject = this.g;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                    this.g = jSONObject;
                }
                if (!jSONObject.has("eID")) {
                    this.g.put("eID", this.i);
                }
                this.g.put("epps", jSONArray);
            }
        } catch (Throwable unused) {
        }
    }

    private void j() {
        HashMap map;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            h();
            if (this.l == null) {
                map = null;
                this.m = null;
            } else {
                map = new HashMap(this.l);
                this.m = map;
            }
            a(map, jSONObject, jSONArray);
            a(jSONObject, jSONArray);
        } catch (Throwable unused) {
        }
    }

    private void k() {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            h();
            a(this.m, jSONObject, jSONArray);
            a(jSONObject, jSONArray);
        } catch (Throwable unused) {
        }
    }

    public boolean d() {
        return this.k;
    }

    public Map<String, String> e() {
        return this.l;
    }

    public Map<String, Object> f() {
        return this.m;
    }

    public JSONObject g() {
        this.g = new JSONObject();
        int i = bc$1.a[this.h.ordinal()];
        if (i == 1) {
            h();
            JSONObject jSONObject = this.g;
            if (jSONObject == null || jSONObject.length() <= 0) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "未检查到错误。 ");
            } else {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "result: " + this.g);
            }
        } else if (i == 2) {
            i();
            JSONObject jSONObject2 = this.g;
            if (jSONObject2 == null || jSONObject2.length() <= 0) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "未检查到错误。 ");
            } else {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "result: " + this.g);
            }
        } else if (i == 3) {
            j();
            JSONObject jSONObject3 = this.g;
            if (jSONObject3 == null || jSONObject3.length() <= 0) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "未检查到错误。 ");
            } else {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "result: " + this.g);
            }
        } else if (i != 4) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "unknown CkItem type!");
        } else {
            k();
            JSONObject jSONObject4 = this.g;
            if (jSONObject4 == null || jSONObject4.length() <= 0) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "未检查到错误。 ");
            } else {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "result: " + this.g);
            }
        }
        return this.g;
    }

    public String c() {
        return this.j;
    }

    public bc a(bc$a bc_a) {
        this.h = bc_a;
        return this;
    }

    public bc a(String str) {
        this.i = str;
        return this;
    }

    public bc a(boolean z) {
        this.k = z;
        return this;
    }

    public bc a(Map<String, String> map) {
        this.l = map;
        return this;
    }

    private void a(JSONObject jSONObject, JSONArray jSONArray) throws JSONException {
        if (this.g == null) {
            this.g = new JSONObject();
        }
        if (jSONArray.length() > 0) {
            this.g.put("epps", jSONArray);
            if (jSONObject.length() > 0) {
                this.g.put("pps", jSONObject);
            }
        }
        if (!this.g.has("epps") || this.g.has(cl.g)) {
            return;
        }
        this.g.put("eID", this.i);
    }

    private void a(Map<String, Object> map, JSONObject jSONObject, JSONArray jSONArray) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray2 = new JSONArray();
            if (map == null) {
                jSONArray2.put(az.n);
            } else if (map.isEmpty()) {
                jSONArray2.put(az.k);
            } else if (map.size() > 100) {
                jSONArray2.put(az.f);
            }
            if (jSONArray2.length() > 0) {
                jSONObject2.put(cl.g, jSONArray2);
                jSONArray.put(jSONObject2);
            } else {
                b(map, jSONObject, jSONArray);
            }
        } catch (Throwable unused) {
        }
    }

    private JSONArray a(String str, Object obj) {
        JSONArray jSONArray = null;
        try {
            JSONObject jSONObjectB = b(str, obj);
            if (jSONObjectB.length() > 0) {
                JSONArray jSONArray2 = new JSONArray();
                try {
                    jSONArray2.put(jSONObjectB);
                    jSONArray = jSONArray2;
                } catch (Throwable unused) {
                    return jSONArray2;
                }
            }
            JSONObject jSONObjectC = c(str, obj);
            if (jSONObjectC.length() <= 0) {
                return jSONArray;
            }
            if (jSONArray == null) {
                jSONArray = new JSONArray();
            }
            jSONArray.put(jSONObjectC);
            return jSONArray;
        } catch (Throwable unused2) {
            return jSONArray;
        }
    }

    public bc$a a() {
        return this.h;
    }

    public bc b(String str) {
        this.j = str;
        return this;
    }

    public bc b(Map<String, Object> map) {
        this.m = map;
        return this;
    }

    private void b(Map<String, Object> map, JSONObject jSONObject, JSONArray jSONArray) {
        try {
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                JSONArray jSONArrayA = a(str, obj);
                if (jSONArrayA != null && jSONArrayA.length() > 0) {
                    for (int i = 0; i < jSONArrayA.length(); i++) {
                        jSONArray.put(jSONArrayA.get(i));
                    }
                } else {
                    jSONObject.put(str, obj);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public String b() {
        return this.i;
    }
}
