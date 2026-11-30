package cn.jiguang.al;

import cn.jiguang.av.i;
import cn.jiguang.internal.JConstants;
import cn.jiguang.w.f;
import cn.jpush.android.api.JThirdPlatFormInterface;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$1 extends cn.jiguang.au.b {
    final /* synthetic */ long a;
    final /* synthetic */ b b;

    public b$1(b bVar, long j) {
        this.b = bVar;
        this.a = j;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        try {
            synchronized (b.class) {
                a.a(b.a(this.b), this.a, JConstants.DAY);
                a(b.c());
                a(b.d());
                cn.jiguang.e.b.a(b.a(this.b), (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.d().a(Long.valueOf(System.currentTimeMillis()))});
            }
        } catch (Throwable th) {
            f.i("ExceptMonitorManager", "save data error:" + th.getMessage());
        }
    }

    private void a(String str) {
        JSONObject jSONObjectA = i.a(str);
        if (jSONObjectA == null || !jSONObjectA.has(JThirdPlatFormInterface.KEY_DATA)) {
            f.c("ExceptMonitorManager", "exception not has data:" + str);
        } else {
            f.c("ExceptMonitorManager", "start report exception monitor data:" + str);
            cn.jiguang.z.b.a(b.a(this.b), jSONObjectA, "sdk_moniter");
            i.d(str);
        }
    }
}
