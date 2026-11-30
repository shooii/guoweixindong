package cn.jiguang.commons.A;

import java.util.ArrayList;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$a implements Runnable {
    final /* synthetic */ a a;

    public a$a(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        a.a(this.a).compareAndSet(false, true);
        try {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            do {
                a$e a_e = (a$e) a.c(this.a).poll();
                if (a_e == null) {
                    break;
                }
                arrayList.add(a_e);
                a.f(this.a).decrementAndGet();
                i++;
            } while (i < 5000);
            if (!arrayList.isEmpty()) {
                cn.jiguang.commons.w.a.a("JEXS", "queue poll count:" + arrayList.size());
                a.a(this.a, arrayList);
            }
            boolean zIsEmpty = a.c(this.a).isEmpty();
            a aVar = this.a;
            if (zIsEmpty) {
                a.h(aVar).set(0);
            } else {
                a.a(aVar).set(false);
                int i2 = a.f(this.a).get();
                if (i2 < 0) {
                    a.f(this.a).set(0);
                    i2 = 0;
                }
                a aVar2 = this.a;
                if (i2 >= 500) {
                    a.a(aVar2, i2, 0, 0L);
                } else {
                    a.g(aVar2);
                }
            }
        } catch (Throwable th) {
            try {
                cn.jiguang.commons.w.a.f("JEXS", "process bundles err: " + th.getMessage());
            } finally {
                a.a(this.a).set(false);
            }
        }
    }
}
