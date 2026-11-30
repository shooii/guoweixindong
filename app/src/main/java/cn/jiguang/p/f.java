package cn.jiguang.p;

import android.content.Context;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f {
    private cn.jiguang.n.a a;
    private cn.jiguang.o.a b;
    private cn.jiguang.o.b c;
    private long d;

    private f() {
        this.d = System.currentTimeMillis();
    }

    private synchronized cn.jiguang.o.a b(Context context) {
        cn.jiguang.o.a aVar;
        try {
            cn.jiguang.o.b bVar = this.c;
            if (bVar == null || bVar.getState() == Thread$State.TERMINATED) {
                this.c = new cn.jiguang.o.b("jg_wk_thread");
            }
            if (this.c.getState() == Thread$State.NEW) {
                this.c.start();
                this.b = null;
            }
            aVar = this.b;
            if (aVar == null) {
                aVar = new cn.jiguang.o.a(context, this.c.getLooper());
                this.b = aVar;
            }
        } catch (Throwable th) {
            throw th;
        }
        return aVar;
    }

    public void a(Context context, cn.jiguang.n.a aVar, List<cn.jiguang.n.c> list) {
        this.a = aVar;
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (cn.jiguang.n.c cVar : list) {
                if (a(cVar.k * 1000)) {
                    arrayList.add(cVar);
                    a(context, cVar);
                }
            }
            if (!arrayList.isEmpty()) {
                list.removeAll(arrayList);
            }
        }
        int size = list != null ? list.size() : 0;
        cn.jiguang.w.f.c("JWakeTaskHelper", "start w task, wakeTarget size: " + size + ", dWakeTarget size: " + arrayList.size());
        if (size > 0) {
            List<cn.jiguang.n.b> listA = cn.jiguang.m.a.a(context, list);
            c.a(context, this.a, listA);
            if (aVar.w || aVar.x) {
                if (listA == null || !listA.isEmpty()) {
                    a(context);
                }
            }
        }
    }

    public /* synthetic */ f(f$1 f_1) {
        this();
    }

    private void b(Context context, cn.jiguang.n.c cVar) {
        cn.jiguang.w.f.c("JWakeTaskHelper", "the delay w task time up, start to process it, tPkg: " + cVar.a);
        List<cn.jiguang.n.b> listA = cn.jiguang.m.a.a(context, (List<cn.jiguang.n.c>) new f$1(this, cVar));
        if (listA == null || listA.isEmpty()) {
            return;
        }
        c.a(context, this.a, listA);
        cn.jiguang.n.a aVar = this.a;
        if ((aVar.w || aVar.x) && !listA.isEmpty()) {
            a(context);
        }
    }

    public void a(Context context) {
        String str;
        try {
            if (cn.jiguang.d.a.f(context) <= 0) {
                str = "[First Wake] not registered yet, skip first wake report";
            } else {
                if (!cn.jiguang.h.b.f(context)) {
                    cn.jiguang.w.f.c("JWakeTaskHelper", "[First Wake] first wake detected, trigger immediate report");
                    cn.jiguang.m.d.d().a(context);
                    return;
                }
                str = "[First Wake] first wake already reported, skip";
            }
            cn.jiguang.w.f.c("JWakeTaskHelper", str);
        } catch (Throwable th) {
            cn.jiguang.w.f.i("JWakeTaskHelper", "[First Wake] checkAndTriggerFirstWakeReport error:" + th.getMessage());
        }
    }

    public void a(Context context, int i, Object obj) {
        if (i == 1000 && (obj instanceof cn.jiguang.n.c)) {
            b(context, (cn.jiguang.n.c) obj);
        }
    }

    public static f a() {
        return f$a.a();
    }

    private void a(Context context, cn.jiguang.n.c cVar) {
        long jMax = Math.max(0L, ((long) (cVar.k * 1000)) - Math.max(0L, System.currentTimeMillis() - this.d));
        Message messageObtain = Message.obtain();
        messageObtain.what = 1000;
        messageObtain.obj = cVar;
        b(context).sendMessageDelayed(messageObtain, jMax);
        cn.jiguang.w.f.c("JWakeTaskHelper", "add delay w task, delayTime: " + jMax + ", tPkg: " + cVar.a);
    }

    public void a(Context context, List<cn.jiguang.n.c> list) {
        cn.jiguang.n.a aVarB = b.b(context);
        a(context, aVarB, cn.jiguang.m.a.a(context, aVarB, list));
    }

    public void a(Context context, boolean z) {
        if (z) {
            this.d = System.currentTimeMillis();
        }
    }

    public boolean a(int i) {
        return cn.jiguang.z.b.b.get() && i > 0 && System.currentTimeMillis() - this.d < ((long) i);
    }
}
