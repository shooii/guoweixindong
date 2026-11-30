package cn.jiguang.ab;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class p$a extends Handler {
    private final ExecutorService a;

    public p$a(ExecutorService executorService) {
        super(p.c());
        this.a = executorService;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            if (this.a.isShutdown()) {
                cn.jiguang.w.f.i("Step", "executor is shutdown");
            } else {
                this.a.submit((Callable) message.obj);
            }
        } catch (Throwable th) {
            cn.jiguang.w.f.l("Step", "handleMessage e:" + th);
        }
    }
}
