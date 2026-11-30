package cn.jiguang.aq;

import cn.jiguang.av.l;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$1 implements Runnable {
    final /* synthetic */ l a;

    public b$1(l lVar) {
        this.a = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.k();
        synchronized (b.l()) {
            try {
                if (b.l().isEmpty()) {
                    cn.jiguang.w.f.c("TCPBaseMoniter", "startTimeMap is empty, cleanup task will stop");
                } else {
                    this.a.a("tcp_start_time_map_cleanup", this, 300000L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
