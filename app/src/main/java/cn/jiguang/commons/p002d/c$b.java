package cn.jiguang.commons.p002d;

import cn.jiguang.commons.L.ac;
import cn.jiguang.commons.p001c.c;
import cn.jiguang.commons.w.a;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$b implements Runnable {
    private int a;
    private Object b;
    private long c;
    private long d;

    private c$b() {
    }

    public synchronized void a(int i, Object obj, long j, long j2) {
        this.a = i;
        this.b = obj;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVarA = c.a();
        try {
            try {
                c cVar = (c) c.a(cVarA).get(Integer.valueOf(this.a));
                if (cVar != null) {
                    cVar.a(null, this.c, this.d);
                } else {
                    c cVar2 = new c(null, this.c, this.d);
                    c.a(cVarA).put(Integer.valueOf(this.a), cVar2);
                    cVar = cVar2;
                }
                int i = this.a;
                if (i != 1100 && i != 1110) {
                    cVarA.a(i, String.valueOf(this.b), cVar);
                }
                ac.a().c(String.valueOf(this.a), cVar.d());
            } catch (Exception unused) {
                c cVar3 = (c) c.a(cVarA).get(Integer.valueOf(this.a));
                if (cVar3 != null) {
                    cVar3.a(null, this.c, this.d);
                } else {
                    c.a(cVarA).put(Integer.valueOf(this.a), new c(null, this.c, this.d));
                }
            }
        } catch (Throwable th) {
            a.f("CacheManager", "fallback mem update err:" + this.a + ":" + th.getMessage());
        }
    }

    public /* synthetic */ c$b(c$a c_a) {
        this();
    }
}
