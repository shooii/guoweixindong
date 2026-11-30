package cn.jiguang.commons.p000a;

import cn.jiguang.commons.p005g.l;
import cn.jiguang.commons.w.a;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$a implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ JSONObject b;
    final /* synthetic */ boolean c;
    final /* synthetic */ c d;

    public c$a(c cVar, String str, JSONObject jSONObject, boolean z) {
        this.d = cVar;
        this.a = str;
        this.b = jSONObject;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            a.a("TopicManager", this.a + " real c, scd:" + l.a().a(this.a));
            JSONObject jSONObject = this.b;
            c cVar = this.d;
            if (jSONObject == null) {
                cVar.a(this.c);
            } else {
                cVar.a(this.c, jSONObject);
            }
        } catch (Exception e) {
            a.c("JCommon", "collect task failed, tag:" + this.a + ", err:" + e.getMessage());
        }
    }
}
