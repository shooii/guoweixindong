package cn.jiguang.m;

import android.content.Context;
import cn.jiguang.p.g;
import cn.jiguang.w.f;
import org.json.JSONArray;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d extends cn.jiguang.h.a {
    private Context a;
    private cn.jiguang.n.a b;

    private d() {
    }

    @Override // cn.jiguang.h.a
    public String b(Context context) {
        this.a = context;
        g.a = true;
        return "JWakeReport";
    }

    @Override // cn.jiguang.h.a
    public boolean c(Context context, String str) {
        return cn.jiguang.h.b.a(context, str);
    }

    @Override // cn.jiguang.h.a
    public void d(Context context, String str) {
        this.b = cn.jiguang.p.b.b(context);
        super.d(context, str);
    }

    @Override // cn.jiguang.h.a
    public void e(Context context, String str) {
        if (this.b.w) {
            JSONArray jSONArrayB = cn.jiguang.p.c.b(context);
            if (jSONArrayB == null || jSONArrayB.length() == 0) {
                f.c("JWakeReport", "no report wakeData");
            } else {
                f.c("JWakeReport", "report wakeData:" + jSONArrayB);
                cn.jiguang.y.g.a(context, jSONArrayB);
                cn.jiguang.p.c.c(context);
                cn.jiguang.h.b.b(context, true);
                super.e(context, str);
            }
        } else {
            f.i("JWakeReport", "server set do not report wake data.");
        }
        if (!this.b.x) {
            f.i("JWakeReport", "server set do not report waked data.");
            return;
        }
        JSONArray jSONArrayA = g.a(context);
        if (jSONArrayA == null || jSONArrayA.length() == 0) {
            f.c("JWakeReport", "no report wakedData");
            return;
        }
        f.c("JWakeReport", "report wakedData:" + jSONArrayA);
        cn.jiguang.y.g.a(context, jSONArrayA);
        g.b(context);
        cn.jiguang.h.b.b(context, true);
        super.e(context, str);
    }

    public /* synthetic */ d(d$1 d_1) {
        this();
    }

    @Override // cn.jiguang.h.a
    public boolean b(Context context, String str) {
        return true;
    }

    public static d d() {
        return d$a.a();
    }
}
