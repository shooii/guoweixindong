package cn.jiguang.y;

import android.content.Context;
import android.os.SystemClock;
import cn.jiguang.av.i;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g$b extends cn.jiguang.au.b {
    public Context a;
    public String b;
    public String c;
    public JSONObject d;
    public File e;
    public boolean g = false;
    public long f = SystemClock.elapsedRealtime();

    public g$b(Context context, String str, String str2, JSONObject jSONObject) {
        this.a = context;
        this.b = str;
        this.c = str2;
        this.d = jSONObject;
    }

    private void d() {
        File file = this.e;
        if (file != null) {
            e.a(file);
        }
    }

    @Override // cn.jiguang.au.b
    public synchronized void a() {
        g$b g_b;
        if (this.g) {
            cn.jiguang.w.f.c("ReportUtils", "task id is : " + this.b + " running save file is End");
            return;
        }
        this.g = true;
        File fileA = e.a(this.a, this.c, this.d, true);
        this.e = fileA;
        if (fileA != null && (g_b = (g$b) g.b().get(this.b)) != null) {
            g_b.e = this.e;
            g.b().replace(this.b, g_b);
        }
    }

    public synchronized void b() {
        try {
            cn.jiguang.w.f.c("ReportUtils", "onTaskSuccess task id is : " + this.b);
            this.g = true;
            File file = this.e;
            if (file != null) {
                i.b(file);
            }
            d();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void c() {
        cn.jiguang.w.f.c("ReportUtils", "onTaskFailed task id is : " + this.b);
        a();
        d();
    }
}
