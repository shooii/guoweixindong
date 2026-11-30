package cn.jiguang.au;

import cn.jiguang.w.f;
import java.util.HashMap;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d {
    private static final HashMap<String, ExecutorService> a = new HashMap<>();
    private static final HashMap<String, String> b;

    static {
        HashMap<String, String> map = new HashMap<>();
        b = map;
        map.put("SDK_INIT", "ic");
        map.put("SDK_SERVICE_INIT", "mn");
        map.put("TCP_CONN_TASK", "tc");
        map.put("UPLOAD_REPORT", "rp");
        map.put("ONCE_TASK", "oc");
        map.put("GET_ON_EVENT_TASK", "gt");
        map.put("SCHEDULE_TASK", "sc");
        map.put("MAJOR_TASK", "mj");
        map.put("NORMAL_TASK", "nr");
        map.put("FUTURE_TASK", "fr");
        map.put("DELAY_TASK", "dl");
        map.put("AIDL_TASK", "al");
        map.put("DYNAMIC_LOAD_TASK", "dl");
        map.put("IPC_ACTION_TASK", "ca");
        map.put("MAIN_IPC_ACTION_TASK", "m_ca");
    }

    private static void a(ExecutorService executorService) {
        if (executorService == null) {
            return;
        }
        try {
            executorService.shutdown();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (executorService.awaitTermination(100L, timeUnit)) {
                return;
            }
            executorService.shutdownNow();
            if (executorService.awaitTermination(100L, timeUnit)) {
                return;
            }
            f.a("SDKWorker_XExecutor", "executor did not terminate");
        } catch (InterruptedException unused) {
            executorService.shutdownNow();
            f.a("SDKWorker_XExecutor", "current thread is interrupted by self");
            Thread.currentThread().interrupt();
        } catch (Throwable th) {
            f.i("SDKWorker_XExecutor", "shutDown e:" + th);
        }
    }

    public static boolean b(String str) {
        try {
            ExecutorService executorServiceC = c(str);
            return (executorServiceC == null || executorServiceC.isShutdown() || executorServiceC.isTerminated()) ? false : true;
        } catch (Throwable th) {
            f.l("SDKWorker_XExecutor", "check executor " + str + " isAlive error: " + th);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0177 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:14:0x0028, B:16:0x0030, B:71:0x019d, B:21:0x003b, B:22:0x0040, B:69:0x0177, B:70:0x018f, B:24:0x0045, B:25:0x004d, B:27:0x0055, B:29:0x0072, B:68:0x0160, B:32:0x007c, B:53:0x00d4, B:35:0x0085, B:38:0x008e, B:65:0x0141, B:50:0x00c8, B:41:0x0098, B:44:0x00a2, B:47:0x00ab, B:49:0x00b3, B:51:0x00cc, B:54:0x00ea, B:56:0x00f2, B:57:0x0109, B:59:0x0111, B:60:0x011b, B:62:0x0123, B:63:0x0139, B:66:0x0158), top: B:75:0x0028 }] */
    private static ExecutorService c(String str) {
        ExecutorService executorServiceNewScheduledThreadPool;
        ThreadPoolExecutor threadPoolExecutor;
        HashMap<String, String> map = b;
        if (map.get(str) == null) {
            str = "NORMAL_TASK";
        }
        String str2 = map.get(str);
        HashMap<String, ExecutorService> map2 = a;
        ExecutorService executorService = map2.get(str);
        if (executorService != null && !executorService.isShutdown()) {
            return executorService;
        }
        synchronized (d.class) {
            try {
                executorServiceNewScheduledThreadPool = map2.get(str);
                if (executorServiceNewScheduledThreadPool == null || executorServiceNewScheduledThreadPool.isShutdown()) {
                    int i = 1;
                    switch (str.hashCode()) {
                        case -1761572955:
                            if (str.equals("MAIN_IPC_ACTION_TASK")) {
                                threadPoolExecutor = new ThreadPoolExecutor(1, 1, 15L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(), (ThreadFactory) new c(str2));
                            } else {
                                threadPoolExecutor = new ThreadPoolExecutor(1, 5, 1L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(2), (ThreadFactory) new c(str2));
                            }
                            executorServiceNewScheduledThreadPool = threadPoolExecutor;
                            break;
                        case -1642909390:
                            if (str.equals("UPLOAD_REPORT")) {
                                threadPoolExecutor = new ThreadPoolExecutor(2, 2, 10L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(), (ThreadFactory) new c(str2));
                                threadPoolExecutor.allowCoreThreadTimeOut(true);
                            } else {
                                threadPoolExecutor = new ThreadPoolExecutor(1, 5, 1L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(2), (ThreadFactory) new c(str2));
                            }
                            executorServiceNewScheduledThreadPool = threadPoolExecutor;
                            break;
                        case -1155811197:
                            if (str.equals("ONCE_TASK")) {
                                threadPoolExecutor = new ThreadPoolExecutor(1, 1, 3L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(), (ThreadFactory) new c(str2));
                                threadPoolExecutor.allowCoreThreadTimeOut(true);
                            } else {
                                threadPoolExecutor = new ThreadPoolExecutor(1, 5, 1L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(2), (ThreadFactory) new c(str2));
                            }
                            executorServiceNewScheduledThreadPool = threadPoolExecutor;
                            break;
                        case -1132229919:
                            if (!str.equals("DELAY_TASK")) {
                                threadPoolExecutor = new ThreadPoolExecutor(1, 5, 1L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(2), (ThreadFactory) new c(str2));
                                executorServiceNewScheduledThreadPool = threadPoolExecutor;
                            } else {
                                executorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new c(str2));
                            }
                            break;
                        case -657461836:
                            if (str.equals("AIDL_TASK")) {
                                threadPoolExecutor = new ThreadPoolExecutor(1, 1, 15L, TimeUnit.MILLISECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(), (ThreadFactory) new c(str2));
                            } else {
                                threadPoolExecutor = new ThreadPoolExecutor(1, 5, 1L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(2), (ThreadFactory) new c(str2));
                            }
                            executorServiceNewScheduledThreadPool = threadPoolExecutor;
                            break;
                        case -96658502:
                            if (str.equals("TCP_CONN_TASK")) {
                                threadPoolExecutor = new ThreadPoolExecutor(2, 2, 0L, TimeUnit.MILLISECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(), (ThreadFactory) new c(str2));
                            } else {
                                threadPoolExecutor = new ThreadPoolExecutor(1, 5, 1L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(2), (ThreadFactory) new c(str2));
                            }
                            executorServiceNewScheduledThreadPool = threadPoolExecutor;
                            break;
                        case 92320065:
                            if (str.equals("GET_ON_EVENT_TASK")) {
                                threadPoolExecutor = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(), (ThreadFactory) new c(str2));
                                threadPoolExecutor.allowCoreThreadTimeOut(true);
                            } else {
                                threadPoolExecutor = new ThreadPoolExecutor(1, 5, 1L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(2), (ThreadFactory) new c(str2));
                            }
                            executorServiceNewScheduledThreadPool = threadPoolExecutor;
                            break;
                        case 183091307:
                            if (str.equals("MAJOR_TASK")) {
                                threadPoolExecutor = new ThreadPoolExecutor(2, 2, 0L, TimeUnit.MILLISECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(), (ThreadFactory) new c(str2));
                            } else {
                                threadPoolExecutor = new ThreadPoolExecutor(1, 5, 1L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(2), (ThreadFactory) new c(str2));
                            }
                            executorServiceNewScheduledThreadPool = threadPoolExecutor;
                            break;
                        case 467326238:
                            if (str.equals("DYNAMIC_LOAD_TASK")) {
                                threadPoolExecutor = new ThreadPoolExecutor(1, 1, 15L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(), (ThreadFactory) new c(str2));
                            } else {
                                threadPoolExecutor = new ThreadPoolExecutor(1, 5, 1L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(2), (ThreadFactory) new c(str2));
                            }
                            executorServiceNewScheduledThreadPool = threadPoolExecutor;
                            break;
                        case 528640557:
                            if (str.equals("SCHEDULE_TASK")) {
                                threadPoolExecutor = new ThreadPoolExecutor(2, 2, 10L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(), (ThreadFactory) new c(str2));
                                threadPoolExecutor.allowCoreThreadTimeOut(true);
                            } else {
                                threadPoolExecutor = new ThreadPoolExecutor(1, 5, 1L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(2), (ThreadFactory) new c(str2));
                            }
                            executorServiceNewScheduledThreadPool = threadPoolExecutor;
                            break;
                        case 1082250773:
                            if (str.equals("SDK_INIT")) {
                                threadPoolExecutor = new ThreadPoolExecutor(2, 2, 0L, TimeUnit.MILLISECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(), (ThreadFactory) new c(str2));
                            } else {
                                threadPoolExecutor = new ThreadPoolExecutor(1, 5, 1L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(2), (ThreadFactory) new c(str2));
                            }
                            executorServiceNewScheduledThreadPool = threadPoolExecutor;
                            break;
                        case 1350548607:
                            if (str.equals("SDK_SERVICE_INIT")) {
                                threadPoolExecutor = new ThreadPoolExecutor(2, 2, 0L, TimeUnit.MILLISECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(), (ThreadFactory) new c(str2));
                            } else {
                                threadPoolExecutor = new ThreadPoolExecutor(1, 5, 1L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(2), (ThreadFactory) new c(str2));
                            }
                            executorServiceNewScheduledThreadPool = threadPoolExecutor;
                            break;
                        case 1553188395:
                            if (str.equals("IPC_ACTION_TASK")) {
                                threadPoolExecutor = new ThreadPoolExecutor(1, 1, 15L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(), (ThreadFactory) new c(str2));
                            } else {
                                threadPoolExecutor = new ThreadPoolExecutor(1, 5, 1L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(2), (ThreadFactory) new c(str2));
                            }
                            executorServiceNewScheduledThreadPool = threadPoolExecutor;
                            break;
                        case 1677919873:
                            if (str.equals("FUTURE_TASK")) {
                                threadPoolExecutor = new ThreadPoolExecutor(3, 3, 15L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(5), (ThreadFactory) new c(str2));
                                threadPoolExecutor.allowCoreThreadTimeOut(true);
                                i = 3;
                            } else {
                                threadPoolExecutor = new ThreadPoolExecutor(1, 5, 1L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(2), (ThreadFactory) new c(str2));
                            }
                            executorServiceNewScheduledThreadPool = threadPoolExecutor;
                            break;
                        case 1921363421:
                            str.equals("NORMAL_TASK");
                            threadPoolExecutor = new ThreadPoolExecutor(1, 5, 1L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(2), (ThreadFactory) new c(str2));
                            executorServiceNewScheduledThreadPool = threadPoolExecutor;
                            break;
                        default:
                            threadPoolExecutor = new ThreadPoolExecutor(1, 5, 1L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingDeque(2), (ThreadFactory) new c(str2));
                            executorServiceNewScheduledThreadPool = threadPoolExecutor;
                            break;
                    }
                    ((ThreadPoolExecutor) executorServiceNewScheduledThreadPool).setRejectedExecutionHandler(new a(str2, i));
                    map2.put(str, executorServiceNewScheduledThreadPool);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return executorServiceNewScheduledThreadPool;
    }

    public static void a(String str, Runnable runnable) {
        a(str, runnable, 0L, true);
    }

    public static void a(String str, Runnable runnable, long j) {
        a(str, runnable, j, true);
    }

    public static void a(String str, Runnable runnable, long j, boolean z) {
        try {
            d$1 d_1 = new d$1(z, runnable);
            ExecutorService executorServiceC = c(str);
            if (executorServiceC != null) {
                if (j <= 0 || !(executorServiceC instanceof ScheduledExecutorService)) {
                    executorServiceC.execute(d_1);
                } else {
                    ((ScheduledExecutorService) executorServiceC).schedule(d_1, j, TimeUnit.MILLISECONDS);
                }
            }
        } catch (Throwable th) {
            f.l("SDKWorker_XExecutor", "execute failed, try again e:" + th);
        }
    }

    public static void a(String str, Runnable runnable, boolean z) {
        a(str, runnable, 0L, z);
    }

    public static void a(String str) {
        try {
            a(c(str));
        } catch (Throwable th) {
            f.l("SDKWorker_XExecutor", "shutdown executor " + str + "error: " + th);
        }
    }
}
