package cn.jiguang.commons.z;

import android.text.TextUtils;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d$a implements Runnable {
    final /* synthetic */ cn.jiguang.commons.A.a a;
    final /* synthetic */ boolean b;
    final /* synthetic */ String c;
    final /* synthetic */ String d;
    final /* synthetic */ d e;

    public d$a(d dVar, cn.jiguang.commons.A.a aVar, boolean z, String str, String str2) {
        this.e = dVar;
        this.a = aVar;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.l(3069);
        try {
            String strF = e.f();
            if (TextUtils.isEmpty(strF)) {
                this.a.l(3073);
                if (!this.b) {
                    return;
                }
            } else if (d.a(this.e).a(strF)) {
                d$c d_cA = d.a(this.e).a(strF, this.c);
                if (d_cA.a) {
                    this.a.l(3071);
                    e.j();
                    d.a(d_cA.c);
                    cn.jiguang.commons.w.a.a("JSM", "d ok, load=" + this.b);
                    if (this.b) {
                        f.c(this.d);
                        if (e.h()) {
                            d.c(this.e);
                            e.a();
                            return;
                        }
                        return;
                    }
                    return;
                }
                cn.jiguang.commons.w.a.c("JSM", "d f".concat(this.b ? ", no load" : ""));
                if (!this.b) {
                    return;
                }
            } else {
                cn.jiguang.commons.w.a.f("JSM", "no md5, skip d");
                this.a.l(3074);
                if (!this.b) {
                    return;
                }
            }
            f.h();
        } catch (Exception e) {
            this.a.l(3076);
            StringBuilder sb = new StringBuilder("err d");
            sb.append(this.b ? " load" : "");
            sb.append(": ");
            sb.append(e.getMessage());
            cn.jiguang.commons.w.a.c("JSM", sb.toString());
            if (this.b) {
                f.h();
            }
        }
    }
}
