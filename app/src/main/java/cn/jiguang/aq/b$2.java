package cn.jiguang.aq;

import cn.jiguang.av.i;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$2 implements Runnable {
    final /* synthetic */ b a;

    public b$2(b bVar) {
        this.a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        try {
            JSONObject jSONObjectB = this.a.b();
            if (jSONObjectB == null) {
                str = "toJson() returned null, cannot save";
            } else if (i.a(this.a.a, jSONObjectB)) {
                cn.jiguang.w.f.c("TCPBaseMoniter", "Successfully saved monitor data to file: " + this.a.a);
                return;
            } else {
                str = "Failed to save monitor data to file: " + this.a.a;
            }
            cn.jiguang.w.f.i("TCPBaseMoniter", str);
        } catch (Throwable th) {
            cn.jiguang.w.f.b("TCPBaseMoniter", "Exception while saving monitor data: " + th.getMessage(), th);
        }
    }
}
