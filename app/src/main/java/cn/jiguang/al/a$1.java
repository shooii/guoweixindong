package cn.jiguang.al;

import android.content.Context;
import cn.jiguang.w.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$1 implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ long b;
    final /* synthetic */ long c;

    public a$1(Context context, long j, long j2) {
        this.a = context;
        this.b = j;
        this.c = j2;
    }

    private int a() {
        int i;
        int iB = a$a.b(this.a);
        int iB2 = a$b.b(this.a);
        int iC = a$b.c(this.a);
        int i2 = (iB + iB2) - iC;
        f.c("ColdStartMonitorManager", "coldStartMainCount: " + iB + ", subProcessColdStartCount: " + iB2 + ", subProcessColdStartTotalDecrementCount: " + iC + ", finalCount: " + i2);
        if (a$b.a() - this.b >= this.c) {
            i2--;
            f.c("ColdStartMonitorManager", "setCount: 1, count: " + i2);
            i = 1;
        } else {
            i = 0;
        }
        a$a.a(this.a, i);
        a$b.a(this.a, i);
        a$b.b(this.a, i);
        return i2;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iA = a();
        cn.jiguang.an.a aVar = new cn.jiguang.an.a(this.a);
        aVar.a(iA);
        JSONObject jSONObjectB = aVar.b();
        f.c("ColdStartMonitorManager", "Reporting cold boot app monitor: " + jSONObjectB.toString());
        cn.jiguang.z.b.a(this.a, jSONObjectB, "sdk_moniter");
    }
}
