package cn.jiguang.al;

import cn.jiguang.w.f;
import cn.jpush.android.api.JThirdPlatFormInterface;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$1 extends cn.jiguang.au.b {
    final /* synthetic */ c a;

    public c$1(c cVar) {
        this.a = cVar;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        try {
            synchronized (c.class) {
                try {
                    f.c("NetDataMonitorManager", "real start ");
                    JSONObject jSONObjectA = c.a(this.a);
                    f.c("NetDataMonitorManager", "start report lastJson: " + jSONObjectA);
                    if (jSONObjectA != null && jSONObjectA.has(JThirdPlatFormInterface.KEY_DATA)) {
                        f.c("NetDataMonitorManager", "start report net data monitor");
                        cn.jiguang.z.b.a(c.b(this.a), jSONObjectA, "sdk_moniter");
                        cn.jiguang.e.b.a(c.b(this.a), (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.e().a(Long.valueOf(System.currentTimeMillis()))});
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            f.i("NetDataMonitorManager", "save data error:" + th2.getMessage());
        }
    }
}
