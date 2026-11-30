package cn.jiguang.au;

import cn.jiguang.aj.h;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$2 implements Thread$UncaughtExceptionHandler {
    final /* synthetic */ b a;

    public b$2(b bVar) {
        this.a = bVar;
    }

    @Override // java.lang.Thread$UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        h.a().a(thread, th);
        StringBuilder sb = new StringBuilder("name: ");
        sb.append(this.a.h);
        sb.append(", thread id: ");
        sb.append(thread != null ? thread.getName() : "");
        sb.append("-");
        sb.append(thread != null ? Long.valueOf(thread.getId()) : "");
        sb.append("\n e:");
        sb.append(th);
        f.l("JCoreRunnable", sb.toString());
    }
}
