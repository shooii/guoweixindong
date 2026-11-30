package cn.jiguang.v;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.av.t;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class j$1 extends cn.jiguang.au.b {
    final /* synthetic */ Context a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j$1(String str, Context context) {
        super(str);
        this.a = context;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        try {
            String strA = j.a(this.a);
            if (TextUtils.isEmpty(strA)) {
                cn.jiguang.as.a.a().a(15);
                return;
            }
            synchronized (j.class) {
                try {
                    JSONObject jSONObject = new JSONObject(strA);
                    int iOptInt = jSONObject.optInt("ver", 0);
                    String strOptString = jSONObject.optString("cert", "");
                    if (TextUtils.isEmpty(strOptString)) {
                        cn.jiguang.as.a.a().a(19);
                    } else {
                        String strB = t.b(strOptString, cn.jiguang.a.a.j);
                        if (TextUtils.isEmpty(strB) || iOptInt <= 0) {
                            cn.jiguang.as.a.a().a(17);
                        } else {
                            j.a(strB);
                            j.a(Integer.valueOf(iOptInt));
                            boolean zA = cn.jiguang.av.i.a("ccp.catch.", jSONObject);
                            cn.jiguang.as.a.a().a(zA ? 18 : 17);
                            cn.jiguang.w.f.c("JSslCertUpdateManager", "update cert status: ".concat(zA ? "succeed" : "failed"));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            cn.jiguang.as.a.a().a(16);
            cn.jiguang.w.f.i("JSslCertUpdateManager", "checkCrtUpdate failed, " + th2.getMessage());
        }
    }
}
