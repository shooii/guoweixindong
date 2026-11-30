package cn.jiguang.commons.C;

import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$c implements RejectedExecutionHandler {
    private a$c() {
    }

    @Override // java.util.concurrent.RejectedExecutionHandler
    public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        String str;
        if (threadPoolExecutor.isShutdown()) {
            cn.jiguang.commons.w.a.f("SdkThreadPoolManager", "thread pool shutdown, executing in emergency thread");
            try {
                Thread thread = new Thread(runnable, "jg_c_emt");
                thread.setDaemon(true);
                thread.start();
                return;
            } catch (Exception e) {
                e = e;
                str = "failed to execute task in emergency thread";
            }
        } else {
            cn.jiguang.commons.w.a.f("SdkThreadPoolManager", "task rejected: " + runnable.getClass().getSimpleName() + ", active threads:" + threadPoolExecutor.getActiveCount() + ", pool size:" + threadPoolExecutor.getPoolSize() + ", queue size:" + threadPoolExecutor.getQueue().size() + ", max pool size:" + threadPoolExecutor.getMaximumPoolSize());
            try {
                cn.jiguang.commons.w.a.f("SdkThreadPoolManager", "task rejected. executing in caller thread.");
                runnable.run();
                return;
            } catch (Exception e2) {
                e = e2;
                str = "error executing rejected task in caller thread";
            }
        }
        cn.jiguang.commons.w.a.a("SdkThreadPoolManager", str, e);
    }

    public /* synthetic */ a$c(a$a a_a) {
        this();
    }
}
