package com.umeng.analytics.pro;

import android.text.TextUtils;
import android.util.Base64;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class cx {
    private int a;
    private String b;
    private String c;
    private int d;
    private cx$a e;

    public static cx a(JSONObject jSONObject) {
        cx cxVar = new cx();
        if (jSONObject != null) {
            try {
                cxVar.a(jSONObject.optInt(cl.g));
                cxVar.a(jSONObject.optString("msg"));
                cxVar.b(jSONObject.optString("version"));
                cxVar.b(jSONObject.optInt(cl.i));
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    cx$a cx_a = new cx$a();
                    cx_a.a(jSONObjectOptJSONObject.optString(cl.c));
                    cx_a.b(jSONObjectOptJSONObject.optString(cl.k));
                    cx_a.c(jSONObjectOptJSONObject.optString(cl.l));
                    cx_a.d(jSONObjectOptJSONObject.optString(cl.j));
                    if (jSONObjectOptJSONObject.has(cl.o)) {
                        String strOptString = jSONObjectOptJSONObject.optString(cl.o);
                        if (!TextUtils.isEmpty(strOptString)) {
                            try {
                                JSONArray jSONArray = new JSONArray(new String(ay.a(Base64.decode(strOptString, 0), UMUtils.genSin())));
                                ArrayList arrayList = new ArrayList();
                                for (int i = 0; i < jSONArray.length(); i++) {
                                    JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i);
                                    if (jSONObjectOptJSONObject2 != null) {
                                        cx$b cx_b = new cx$b();
                                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray(cl.d);
                                        if (jSONArrayOptJSONArray != null) {
                                            ArrayList arrayList2 = new ArrayList();
                                            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                                arrayList2.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i2)));
                                            }
                                            cx_b.a(arrayList2);
                                        }
                                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray(cl.e);
                                        if (jSONArrayOptJSONArray2 != null) {
                                            ArrayList arrayList3 = new ArrayList();
                                            for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                                                arrayList3.add(Integer.valueOf(jSONArrayOptJSONArray2.optInt(i3)));
                                            }
                                            cx_b.b(arrayList3);
                                        }
                                        cx_b.a(jSONObjectOptJSONObject2.optString(cl.p));
                                        cx_b.a(jSONObjectOptJSONObject2.optInt(cl.q));
                                        cx_b.b(jSONObjectOptJSONObject2.optString(cl.r));
                                        cx_b.c(jSONObjectOptJSONObject2.optString(cl.s));
                                        cx_b.d(jSONObjectOptJSONObject2.optString("interval"));
                                        cx_b.e(jSONObjectOptJSONObject2.optString(cl.t));
                                        arrayList.add(cx_b);
                                    }
                                }
                                cx_a.a(arrayList);
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                    }
                    cxVar.a(cx_a);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return cxVar;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public int d() {
        return this.d;
    }

    public cx$a e() {
        return this.e;
    }

    public void b(String str) {
        this.c = str;
    }

    public void b(int i) {
        this.d = i;
    }

    public void a(int i) {
        this.a = i;
    }

    public void a(String str) {
        this.b = str;
    }

    public void a(cx$a cx_a) {
        this.e = cx_a;
    }

    public int a() {
        return this.a;
    }
}
