package defpackage;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import net.bitdynamic.bitdynamicapp.MyApplication;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class ej2 {
    public static JSONObject A() {
        String string = MyApplication.d.getString("cross_app_translate_language", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static void A0(String str) {
        MyApplication.d.edit().putString("offline_origin_language", str).apply();
    }

    public static JSONObject B() {
        String string = MyApplication.d.getString("interpretation_origin_language", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static void B0(String str) {
        MyApplication.d.edit().putString("offline_translate_language", str).apply();
    }

    public static JSONObject C() {
        String string = MyApplication.d.getString("interpretation_translate_language", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static void C0(String str) {
        MyApplication.d.edit().putString("origin_language", str).apply();
    }

    public static JSONObject D() {
        String string = MyApplication.d.getString("live_origin_language", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static void D0(String str) {
        MyApplication.d.edit().putString("photo_origin_language", str).apply();
    }

    public static JSONObject E() {
        String string = MyApplication.d.getString("live_translate_language", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static void E0(String str) {
        MyApplication.d.edit().putString("photo_translate_language", str).apply();
    }

    public static JSONObject F() {
        String string = MyApplication.d.getString("offline_origin_language", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static void F0(String str) {
        MyApplication.d.edit().putString("subtitle_origin_language", str).apply();
    }

    public static JSONObject G() {
        String string = MyApplication.d.getString("offline_translate_language", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static void G0(String str) {
        MyApplication.d.edit().putString("subtitle_translate_language", str).apply();
    }

    public static JSONObject H() {
        String string = MyApplication.d.getString("origin_language", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static void H0(String str) {
        MyApplication.d.edit().putString("text_trans_origin_language", str).apply();
    }

    public static JSONObject I() {
        String string = MyApplication.d.getString("photo_origin_language", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static void I0(String str) {
        MyApplication.d.edit().putString("text_trans_translate_language", str).apply();
    }

    public static JSONObject J() {
        String string = MyApplication.d.getString("photo_translate_language", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static void J0(String str) {
        MyApplication.d.edit().putString("translate_language", str).apply();
    }

    public static JSONObject K() {
        String string = MyApplication.d.getString("subtitle_origin_language", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static cj2 K0(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("name");
            String string2 = jSONObject.getString("enName");
            String string3 = jSONObject.getString("speechCode");
            String string4 = jSONObject.getString("translateCode");
            if (string == null || string2 == null || string3 == null || string4 == null) {
                return null;
            }
            return new cj2(string, string2, string3, string4);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static JSONObject L() {
        String string = MyApplication.d.getString("subtitle_translate_language", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static JSONObject M() {
        String string = MyApplication.d.getString("text_trans_origin_language", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static JSONObject N() {
        String string = MyApplication.d.getString("text_trans_translate_language", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static JSONObject O() {
        String string = MyApplication.d.getString("translate_language", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static cj2 P() {
        return m(K0(K()));
    }

    public static cj2 Q() {
        return n(K0(L()));
    }

    public static cj2 R() {
        return m(K0(M()));
    }

    public static cj2 S() {
        return n(K0(N()));
    }

    public static cj2 T() {
        return n(K0(O()));
    }

    public static void U(cj2 cj2Var) {
        p0(JSON.toJSONString(cj2Var));
    }

    public static void V(cj2 cj2Var) {
        q0(JSON.toJSONString(cj2Var));
    }

    public static void W(cj2 cj2Var) {
        r0(JSON.toJSONString(cj2Var));
    }

    public static void X(cj2 cj2Var) {
        s0(JSON.toJSONString(cj2Var));
    }

    public static void Y(cj2 cj2Var) {
        t0(JSON.toJSONString(cj2Var));
    }

    public static void Z(cj2 cj2Var) {
        u0(JSON.toJSONString(cj2Var));
    }

    public static /* synthetic */ boolean a(String str, cj2 cj2Var) {
        return cj2Var.getSpeechCode().equals(str);
    }

    public static void a0(cj2 cj2Var) {
        v0(JSON.toJSONString(cj2Var));
    }

    public static cj2 b() {
        return m(K0(u()));
    }

    public static void b0(cj2 cj2Var) {
        w0(JSON.toJSONString(cj2Var));
    }

    public static cj2 c() {
        return n(K0(v()));
    }

    public static void c0(cj2 cj2Var) {
        x0(JSON.toJSONString(cj2Var));
    }

    public static cj2 d() {
        return m(K0(w()));
    }

    public static void d0(cj2 cj2Var) {
        y0(JSON.toJSONString(cj2Var));
    }

    public static cj2 e() {
        return m(K0(x()));
    }

    public static void e0(cj2 cj2Var) {
        z0(JSON.toJSONString(cj2Var));
    }

    public static cj2 f() {
        return n(K0(y()));
    }

    public static void f0(cj2 cj2Var) {
        A0(JSON.toJSONString(cj2Var));
    }

    public static cj2 g() {
        return m(K0(z()));
    }

    public static void g0(cj2 cj2Var) {
        B0(JSON.toJSONString(cj2Var));
    }

    public static cj2 h() {
        return n(K0(A()));
    }

    public static void h0(cj2 cj2Var) {
        C0(JSON.toJSONString(cj2Var));
    }

    public static cj2 i() {
        return m(K0(B()));
    }

    public static void i0(cj2 cj2Var) {
        D0(JSON.toJSONString(cj2Var));
    }

    public static cj2 j() {
        return n(K0(C()));
    }

    public static void j0(cj2 cj2Var) {
        E0(JSON.toJSONString(cj2Var));
    }

    public static cj2 k() {
        cj2 cj2VarK0 = K0(D());
        if (cj2VarK0 == null) {
            cj2VarK0 = gj2.h;
        }
        return r(cj2VarK0.getTranslateCode());
    }

    public static void k0(cj2 cj2Var) {
        F0(JSON.toJSONString(cj2Var));
    }

    public static cj2 l() {
        cj2 cj2VarK0 = K0(E());
        if (cj2VarK0 == null) {
            cj2VarK0 = gj2.i;
        }
        return r(cj2VarK0.getTranslateCode());
    }

    public static void l0(cj2 cj2Var) {
        G0(JSON.toJSONString(cj2Var));
    }

    public static cj2 m(cj2 cj2Var) {
        if (cj2Var == null) {
            cj2Var = gj2.h;
        }
        return gj2.f(cj2Var);
    }

    public static void m0(cj2 cj2Var) {
        H0(JSON.toJSONString(cj2Var));
    }

    public static cj2 n(cj2 cj2Var) {
        if (cj2Var == null) {
            cj2Var = gj2.i;
        }
        return gj2.f(cj2Var);
    }

    public static void n0(cj2 cj2Var) {
        I0(JSON.toJSONString(cj2Var));
    }

    public static cj2 o() {
        cj2 cj2VarK0 = K0(F());
        if (cj2VarK0 == null) {
            cj2VarK0 = gj2.h;
        }
        return r(cj2VarK0.getTranslateCode());
    }

    public static void o0(cj2 cj2Var) {
        J0(JSON.toJSONString(cj2Var));
    }

    public static cj2 p() {
        cj2 cj2VarK0 = K0(G());
        if (cj2VarK0 == null) {
            cj2VarK0 = gj2.i;
        }
        return r(cj2VarK0.getTranslateCode());
    }

    public static void p0(String str) {
        MyApplication.d.edit().putString("ai_meeting_language", str).apply();
    }

    public static cj2 q() {
        return m(K0(H()));
    }

    public static void q0(String str) {
        MyApplication.d.edit().putString("call_left_language", str).apply();
    }

    public static cj2 r(String str) {
        if ("zh-Hans".equals(str)) {
            str = "zh-CHS";
        } else if ("zh-Hant".equals(str)) {
            str = "zh-CHT";
        }
        try {
            return (cj2) gj2.d.stream().filter(new dj2(str)).findFirst().get();
        } catch (Exception e) {
            e.printStackTrace();
            return gj2.m;
        }
    }

    public static void r0(String str) {
        MyApplication.d.edit().putString("call_origin_language", str).apply();
    }

    public static cj2 s() {
        cj2 cj2VarK0 = K0(I());
        return cj2VarK0 == null ? r("auto") : r(cj2VarK0.getTranslateCode());
    }

    public static void s0(String str) {
        MyApplication.d.edit().putString("call_right_language", str).apply();
    }

    public static cj2 t() {
        cj2 cj2VarK0 = K0(J());
        if (cj2VarK0 == null) {
            cj2VarK0 = gj2.h;
        }
        return r(cj2VarK0.getTranslateCode());
    }

    public static void t0(String str) {
        MyApplication.d.edit().putString("call_translate_language", str).apply();
    }

    public static JSONObject u() {
        String string = MyApplication.d.getString("ai_meeting_language", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static void u0(String str) {
        MyApplication.d.edit().putString("cross_app_origin_language", str).apply();
    }

    public static JSONObject v() {
        String string = MyApplication.d.getString("call_left_language", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static void v0(String str) {
        MyApplication.d.edit().putString("cross_app_translate_language", str).apply();
    }

    public static JSONObject w() {
        String string = MyApplication.d.getString("call_origin_language", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static void w0(String str) {
        MyApplication.d.edit().putString("interpretation_origin_language", str).apply();
    }

    public static JSONObject x() {
        String string = MyApplication.d.getString("call_right_language", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static void x0(String str) {
        MyApplication.d.edit().putString("interpretation_translate_language", str).apply();
    }

    public static JSONObject y() {
        String string = MyApplication.d.getString("call_translate_language", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static void y0(String str) {
        MyApplication.d.edit().putString("live_origin_language", str).apply();
    }

    public static JSONObject z() {
        String string = MyApplication.d.getString("cross_app_origin_language", null);
        return string == null ? new JSONObject() : JSON.parseObject(string);
    }

    public static void z0(String str) {
        MyApplication.d.edit().putString("live_translate_language", str).apply();
    }
}
