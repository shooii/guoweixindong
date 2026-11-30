package cn.jiguang.ad;

import android.content.Context;
import cn.jiguang.av.n;
import java.util.HashMap;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i {
    private static long c = 1;
    private Map<Long, d> a;
    private cn.jiguang.ah.a b;

    private i() {
        this.b = new i$1(this);
        this.a = new HashMap();
    }

    public void a(Context context) {
        if (this.a.isEmpty()) {
            cn.jiguang.w.f.c("TcpRequestManager", "no cache request");
            return;
        }
        for (Map$Entry<Long, d> map$Entry : this.a.entrySet()) {
            if (map$Entry.getValue().j) {
                long jNanoTime = System.nanoTime() - map$Entry.getValue().h;
                if (map$Entry.getValue().i - jNanoTime >= 10000) {
                    map$Entry.getValue().a();
                    cn.jiguang.w.f.c("TcpRequestManager", "send again:" + map$Entry.getValue());
                    g.a().c().e().a(a(context, map$Entry.getValue()));
                } else {
                    cn.jiguang.w.f.c("TcpRequestManager", "shoud not send again by 10000ms,hasRequestTime:" + jNanoTime + ",timeout:" + map$Entry.getValue().i);
                }
            }
        }
    }

    public void b(Context context, long j) {
        d dVarRemove = this.a.remove(Long.valueOf(j));
        if (dVarRemove == null) {
            cn.jiguang.w.f.i("TcpRequestManager", "not found requst by rid:" + j);
        } else {
            cn.jiguang.w.f.c("TcpRequestManager", "request time out:" + dVarRemove);
            b.a().a(context, dVarRemove.c, dVarRemove.b, dVarRemove.d);
        }
    }

    public /* synthetic */ i(i$1 i_1) {
        this();
    }

    public static long b() {
        long j = c + 1;
        c = j;
        if (j < 2147483647L) {
            return j;
        }
        c = 1L;
        return 1L;
    }

    public static i a() {
        return i$a.a();
    }

    public d a(long j) {
        return this.a.get(Long.valueOf(j));
    }

    public void a(Context context, long j) {
        d dVarRemove = this.a.remove(Long.valueOf(j));
        if (dVarRemove != null) {
            if (dVarRemove.j) {
                cn.jiguang.ah.b.a().b((int) (j + 100000));
            }
            cn.jiguang.w.f.c("TcpRequestManager", "handle reponse :" + dVarRemove);
        }
    }

    public void a(Context context, long j, int i, int i2, byte[] bArr, String str) {
        long jC = cn.jiguang.ab.c.c(context);
        if (this.a.containsKey(Long.valueOf(jC))) {
            cn.jiguang.w.f.j("TcpRequestManager", "Generator same rid,not do this msg");
            return;
        }
        d dVar = new d(j, str, i, i2, jC, 0L, bArr);
        if (g.a().d()) {
            g.a().c().e().a(a(context, dVar));
        } else {
            cn.jiguang.w.f.k("TcpRequestManager", !n.a() ? "send error -tcp connect was invalid" : "current use not login success,wait a moment");
        }
        this.a.put(Long.valueOf(jC), dVar);
    }

    public void a(Context context, long j, int i, int i2, byte[] bArr, String str, long j2) {
        long j3;
        if (i == 10) {
            j3 = j;
        } else {
            long jC = cn.jiguang.ab.c.c(context);
            cn.jiguang.w.f.c("TcpRequestManager", "Generator new rid:" + jC);
            if (this.a.containsKey(Long.valueOf(jC))) {
                cn.jiguang.w.f.j("TcpRequestManager", "Generator same rid,not do this msg");
                return;
            }
            j3 = jC;
        }
        long j4 = j2 <= 0 ? 10000L : j2;
        d dVar = new d(j, str, i, i2, j3, j4, bArr);
        if (g.a().d()) {
            g.a().c().e().a(a(context, dVar));
        } else {
            cn.jiguang.w.f.k("TcpRequestManager", !n.a() ? "send error -tcp connect was invalid" : "current use not login success,wait a moment");
        }
        dVar.h = System.nanoTime();
        this.a.put(Long.valueOf(j3), dVar);
        cn.jiguang.ah.b.a().b((int) (j3 + 100000), j4, this.b);
    }

    private byte[] a(Context context, d dVar) {
        return cn.jiguang.af.b.a(context, dVar.d, dVar.e, dVar.f, dVar.g, 0L);
    }
}
