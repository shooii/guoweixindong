package cn.jiguang.ad;

import android.content.Context;
import android.os.Message;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h$b extends cn.jiguang.ah.a implements Runnable {
    private Context a;
    private int d;
    private final Object e;
    private int f;

    public h$b(Context context, int i, Object obj) {
        this.a = context;
        this.d = i;
        this.e = obj;
    }

    @Override // cn.jiguang.ah.a
    public void a(Message message) {
        int i = message.what;
        if (i >= 60000) {
            if (this.e instanceof cn.jiguang.ab.g) {
                cn.jiguang.w.f.c("TcpReporter", "time to idle=" + this.e);
                h.a(h.a(), this.a, (cn.jiguang.ab.g) this.e, 0);
                return;
            }
            return;
        }
        if (i >= 50000) {
            Object obj = this.e;
            if (obj instanceof h$c) {
                h$c h_c = (h$c) obj;
                cn.jiguang.w.f.c("TcpReporter", "onTimeout=" + h_c);
                h.a(h.a(), h_c.f, h_c.e);
                h.a().a(this.a, h_c);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            int i = this.d;
            if (i == 1) {
                if (this.e instanceof cn.jiguang.ab.g) {
                    h.a(h.a(), this.a, (cn.jiguang.ab.g) this.e);
                    return;
                }
                return;
            }
            if (i == 2) {
                if (this.e instanceof cn.jiguang.ab.g) {
                    h.b(h.a(), this.a, (cn.jiguang.ab.g) this.e);
                }
            } else {
                if (i != 3) {
                    return;
                }
                Object obj = this.e;
                if (obj instanceof h$c) {
                    h$c h_c = (h$c) obj;
                    cn.jiguang.w.f.c("TcpReporter", "onResult, data=" + h_c + " code=" + this.f);
                    cn.jiguang.y.g.a(this.a, this.f, h_c.a, h_c.b, h_c.c, h_c.d, h_c.i, h_c.j);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public h$b(Context context, Object obj) {
        this.a = context;
        this.e = obj;
    }

    public static /* synthetic */ int a(h$b h_b, int i) {
        h_b.f = i;
        return i;
    }
}
