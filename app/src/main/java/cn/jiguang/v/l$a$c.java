package cn.jiguang.v;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l$a$c implements l$a$d {
    private l$a$c() {
    }

    @Override // cn.jiguang.v.l$a$d
    public void a(Context context, JSONObject jSONObject) {
        String str;
        if (context == null || jSONObject == null) {
            str = "updateImmediately failed: context or config is null";
        } else {
            try {
                if (jSONObject.has("dy_id")) {
                    int iOptInt = jSONObject.optInt("dy_id");
                    cn.jiguang.w.f.c("ConfigHandlerManager", "Processing dy config with dy_id: " + iOptInt);
                    if (cn.jiguang.a.a.b()) {
                        cn.jiguang.z.b.d(new l$a$c$1(this, context, iOptInt));
                        return;
                    }
                    str = "Skip dy config update: dynamic loading not supported";
                } else {
                    str = "updateImmediately failed: dy_id not found in config";
                }
            } catch (Throwable th) {
                cn.jiguang.w.f.l("ConfigHandlerManager", "updateImmediately failed: " + th.getMessage());
                return;
            }
        }
        cn.jiguang.w.f.i("ConfigHandlerManager", str);
    }

    public /* synthetic */ l$a$c(l$1 l_1) {
        this();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Integer] */
    @Override // cn.jiguang.v.l$a$d
    public Integer a() {
        String strB = "ConfigHandlerManager";
        try {
            if (cn.jiguang.a.a.b()) {
                try {
                    strB = cn.jiguang.dy.b.a().b();
                    return strB;
                } catch (Throwable th) {
                    cn.jiguang.w.f.l("ConfigHandlerManager", "getProtocolVersion failed - DY supported but error: " + th.getMessage());
                    return null;
                }
            }
            cn.jiguang.w.f.c("ConfigHandlerManager", "getProtocolVersion - DY not supported");
            return null;
        } catch (Throwable th2) {
            cn.jiguang.w.f.l(strB, "getProtocolVersion failed - check DY support error: " + th2.getMessage());
            return null;
        }
    }
}
