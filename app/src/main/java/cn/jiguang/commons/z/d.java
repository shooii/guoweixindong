package cn.jiguang.commons.z;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.commons.C.a$g;
import cn.jiguang.commons.L.h;
import cn.jiguang.commons.L.m;
import cn.jiguang.commons.p005g.p;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d {
    private final Context a;
    private final c c;

    private d() {
        Context contextA = h.a();
        this.a = contextA;
        this.c = new c(contextA);
    }

    public static void a() {
        cn.jiguang.commons.w.a.a("JSM", "force d...");
        d dVarC = c();
        Context contextA = h.a();
        String str = a.h;
        dVarC.a(str, a.a(contextA, str), false);
    }

    private static void d(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("report_type", 1);
            jSONObject.put("local_v", f.d());
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("download_v", new JSONObject(str).optString("v"));
            }
            p.e().a(jSONObject, "xstats");
        } catch (Exception unused) {
        }
    }

    private boolean e(String str) {
        cn.jiguang.commons.A.a aVarF = cn.jiguang.commons.A.a.f();
        String strD = e.d();
        cn.jiguang.commons.w.a.a("JSM", "c m: ".concat(strD != null ? strD : "null"));
        if (TextUtils.isEmpty(strD)) {
            aVarF.l(3068);
            cn.jiguang.commons.w.a.a("JSM", "no c m, no verify");
            return false;
        }
        String strA = m.a(str);
        cn.jiguang.commons.w.a.a("JSM", "a m: ".concat(strA != null ? strA : "null"));
        return TextUtils.equals(strD, strA);
    }

    public void c(String str) {
        cn.jiguang.commons.A.a aVarF = cn.jiguang.commons.A.a.f();
        String strA = a.a(this.a, str);
        if (!m.g(strA)) {
            aVarF.l(3064);
            a(str, strA, true);
            return;
        }
        aVarF.l(3065);
        if (!e(strA)) {
            aVarF.l(3066);
            a(str, strA, true);
            return;
        }
        aVarF.l(3067);
        cn.jiguang.commons.w.a.a("JSM", "local ok, load");
        f.c(strA);
        if (e.h()) {
            d();
            e.a();
        }
    }

    public /* synthetic */ d(d$a d_a) {
        this();
    }

    public static /* synthetic */ c a(d dVar) {
        return dVar.c;
    }

    public static /* synthetic */ void a(String str) {
        d(str);
    }

    private void a(String str, String str2, boolean z) {
        cn.jiguang.commons.C.a.c().a(new d$a(this, cn.jiguang.commons.A.a.f(), z, str, str2), a$g.NETWORK);
    }

    private void d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("report_type", 2);
            jSONObject.put("local_v", f.d());
            p.e().a(jSONObject, "xstats");
        } catch (Exception unused) {
        }
    }

    public static /* synthetic */ void c(d dVar) {
        dVar.d();
    }

    public static d c() {
        return d$b.a();
    }
}
