package cn.jiguang.al;

import cn.jiguang.av.i;
import cn.jiguang.w.f;
import cn.jpush.android.api.JThirdPlatFormInterface;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d$2 extends cn.jiguang.au.b {
    final /* synthetic */ d a;

    public d$2(d dVar) {
        this.a = dVar;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        try {
            synchronized (d.class) {
                try {
                    JSONObject jSONObjectA = i.a(d.a(this.a));
                    if (jSONObjectA != null && jSONObjectA.has(JThirdPlatFormInterface.KEY_DATA)) {
                        f.c("NetMoniterManager", "start report moniter data");
                        cn.jiguang.z.b.a(d.b(this.a), jSONObjectA, "sdk_moniter");
                        i.d(d.a(this.a));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            f.i("NetMoniterManager", "save data error:" + th2.getMessage());
        }
    }
}
