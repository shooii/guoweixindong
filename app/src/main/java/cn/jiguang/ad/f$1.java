package cn.jiguang.ad;

import android.os.Message;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f$1 extends cn.jiguang.ah.a {
    final /* synthetic */ f a;

    public f$1(f fVar) {
        this.a = fVar;
    }

    @Override // cn.jiguang.ah.a
    public void a(Message message) {
        cn.jiguang.w.f.c("PeriodWorker", "time is up, next period=" + (g.a().g() * 1000));
        f fVar = this.a;
        f.a(fVar, f.a(fVar));
    }
}
