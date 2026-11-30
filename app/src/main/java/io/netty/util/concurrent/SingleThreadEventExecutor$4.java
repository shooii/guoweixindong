package io.netty.util.concurrent;

import io.netty.util.internal.logging.InternalLogger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SingleThreadEventExecutor$4 implements Runnable {
    final /* synthetic */ SingleThreadEventExecutor this$0;

    public SingleThreadEventExecutor$4(SingleThreadEventExecutor singleThreadEventExecutor) {
        this.this$0 = singleThreadEventExecutor;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iAccess$400;
        int iAccess$401;
        int iAccess$402;
        int iAccess$403;
        int iDrainTasks;
        boolean zIsWarnEnabled;
        InternalLogger internalLoggerAccess$300;
        StringBuilder sb;
        int iAccess$404;
        int iAccess$405;
        boolean zIsWarnEnabled2;
        SingleThreadEventExecutor.access$102(this.this$0, Thread.currentThread());
        if (SingleThreadEventExecutor.access$200(this.this$0)) {
            SingleThreadEventExecutor.access$100(this.this$0).interrupt();
        }
        this.this$0.updateLastExecutionTime();
        try {
            this.this$0.run();
            do {
                iAccess$404 = SingleThreadEventExecutor.access$400(this.this$0);
                if (iAccess$404 >= 3) {
                    break;
                }
            } while (!SingleThreadEventExecutor.access$500().compareAndSet(this.this$0, iAccess$404, 3));
            if (SingleThreadEventExecutor.access$600(this.this$0) == 0 && SingleThreadEventExecutor.access$300().isErrorEnabled()) {
                SingleThreadEventExecutor.access$300().error("Buggy " + EventExecutor.class.getSimpleName() + " implementation; " + SingleThreadEventExecutor.class.getSimpleName() + ".confirmShutdown() must be called before run() implementation terminates.");
            }
            do {
                try {
                } catch (Throwable th) {
                    try {
                        this.this$0.cleanup();
                        throw th;
                    } finally {
                        FastThreadLocal.removeAll();
                        SingleThreadEventExecutor.access$500().set(this.this$0, 5);
                        SingleThreadEventExecutor.access$700(this.this$0).countDown();
                        int iDrainTasks2 = this.this$0.drainTasks();
                        if (iDrainTasks2 > 0 && SingleThreadEventExecutor.access$300().isWarnEnabled()) {
                            SingleThreadEventExecutor.access$300().warn("An event executor terminated with non-empty task queue (" + iDrainTasks2 + ')');
                        }
                        SingleThreadEventExecutor.access$800(this.this$0).setSuccess(null);
                    }
                }
            } while (!this.this$0.confirmShutdown());
            do {
                iAccess$405 = SingleThreadEventExecutor.access$400(this.this$0);
                if (iAccess$405 >= 4) {
                    break;
                }
            } while (!SingleThreadEventExecutor.access$500().compareAndSet(this.this$0, iAccess$405, 4));
            this.this$0.confirmShutdown();
            try {
                this.this$0.cleanup();
                FastThreadLocal.removeAll();
                SingleThreadEventExecutor.access$500().set(this.this$0, 5);
                SingleThreadEventExecutor.access$700(this.this$0).countDown();
                iDrainTasks = this.this$0.drainTasks();
                if (iDrainTasks > 0) {
                    if (zIsWarnEnabled2) {
                        internalLoggerAccess$300 = SingleThreadEventExecutor.access$300();
                        sb = new StringBuilder("An event executor terminated with non-empty task queue (");
                        sb.append(iDrainTasks);
                        sb.append(')');
                        internalLoggerAccess$300.warn(sb.toString());
                    }
                }
            } finally {
                FastThreadLocal.removeAll();
                SingleThreadEventExecutor.access$500().set(this.this$0, 5);
                SingleThreadEventExecutor.access$700(this.this$0).countDown();
                int iDrainTasks3 = this.this$0.drainTasks();
                if (iDrainTasks3 > 0 && SingleThreadEventExecutor.access$300().isWarnEnabled()) {
                    SingleThreadEventExecutor.access$300().warn("An event executor terminated with non-empty task queue (" + iDrainTasks3 + ')');
                }
                SingleThreadEventExecutor.access$800(this.this$0).setSuccess(null);
            }
        } catch (Throwable th2) {
            try {
                SingleThreadEventExecutor.access$300().warn("Unexpected exception from an event executor: ", th2);
                do {
                    iAccess$402 = SingleThreadEventExecutor.access$400(this.this$0);
                    if (iAccess$402 >= 3) {
                        break;
                    }
                } while (!SingleThreadEventExecutor.access$500().compareAndSet(this.this$0, iAccess$402, 3));
                do {
                    try {
                    } catch (Throwable th3) {
                        try {
                            this.this$0.cleanup();
                            throw th3;
                        } finally {
                            FastThreadLocal.removeAll();
                            SingleThreadEventExecutor.access$500().set(this.this$0, 5);
                            SingleThreadEventExecutor.access$700(this.this$0).countDown();
                            int iDrainTasks4 = this.this$0.drainTasks();
                            if (iDrainTasks4 > 0 && SingleThreadEventExecutor.access$300().isWarnEnabled()) {
                                SingleThreadEventExecutor.access$300().warn("An event executor terminated with non-empty task queue (" + iDrainTasks4 + ')');
                            }
                            SingleThreadEventExecutor.access$800(this.this$0).setSuccess(null);
                        }
                    }
                } while (!this.this$0.confirmShutdown());
                do {
                    iAccess$403 = SingleThreadEventExecutor.access$400(this.this$0);
                    if (iAccess$403 >= 4) {
                        break;
                    }
                } while (!SingleThreadEventExecutor.access$500().compareAndSet(this.this$0, iAccess$403, 4));
                this.this$0.confirmShutdown();
                try {
                    this.this$0.cleanup();
                    FastThreadLocal.removeAll();
                    SingleThreadEventExecutor.access$500().set(this.this$0, 5);
                    SingleThreadEventExecutor.access$700(this.this$0).countDown();
                    iDrainTasks = this.this$0.drainTasks();
                    if (iDrainTasks > 0) {
                        if (zIsWarnEnabled) {
                            internalLoggerAccess$300 = SingleThreadEventExecutor.access$300();
                            sb = new StringBuilder("An event executor terminated with non-empty task queue (");
                        }
                    }
                } finally {
                    FastThreadLocal.removeAll();
                    SingleThreadEventExecutor.access$500().set(this.this$0, 5);
                    SingleThreadEventExecutor.access$700(this.this$0).countDown();
                    int iDrainTasks5 = this.this$0.drainTasks();
                    if (iDrainTasks5 > 0 && SingleThreadEventExecutor.access$300().isWarnEnabled()) {
                        SingleThreadEventExecutor.access$300().warn("An event executor terminated with non-empty task queue (" + iDrainTasks5 + ')');
                    }
                    SingleThreadEventExecutor.access$800(this.this$0).setSuccess(null);
                }
            } catch (Throwable th4) {
                do {
                    iAccess$400 = SingleThreadEventExecutor.access$400(this.this$0);
                    if (iAccess$400 >= 3) {
                        break;
                    }
                } while (!SingleThreadEventExecutor.access$500().compareAndSet(this.this$0, iAccess$400, 3));
                do {
                    try {
                    } catch (Throwable th5) {
                        try {
                            this.this$0.cleanup();
                            throw th5;
                        } finally {
                            FastThreadLocal.removeAll();
                            SingleThreadEventExecutor.access$500().set(this.this$0, 5);
                            SingleThreadEventExecutor.access$700(this.this$0).countDown();
                            int iDrainTasks6 = this.this$0.drainTasks();
                            if (iDrainTasks6 > 0 && SingleThreadEventExecutor.access$300().isWarnEnabled()) {
                                SingleThreadEventExecutor.access$300().warn("An event executor terminated with non-empty task queue (" + iDrainTasks6 + ')');
                            }
                            SingleThreadEventExecutor.access$800(this.this$0).setSuccess(null);
                        }
                    }
                } while (!this.this$0.confirmShutdown());
                do {
                    iAccess$401 = SingleThreadEventExecutor.access$400(this.this$0);
                    if (iAccess$401 >= 4) {
                        break;
                    }
                } while (!SingleThreadEventExecutor.access$500().compareAndSet(this.this$0, iAccess$401, 4));
                this.this$0.confirmShutdown();
                try {
                    this.this$0.cleanup();
                    throw th4;
                } finally {
                    FastThreadLocal.removeAll();
                    SingleThreadEventExecutor.access$500().set(this.this$0, 5);
                    SingleThreadEventExecutor.access$700(this.this$0).countDown();
                    int iDrainTasks7 = this.this$0.drainTasks();
                    if (iDrainTasks7 > 0 && SingleThreadEventExecutor.access$300().isWarnEnabled()) {
                        SingleThreadEventExecutor.access$300().warn("An event executor terminated with non-empty task queue (" + iDrainTasks7 + ')');
                    }
                    SingleThreadEventExecutor.access$800(this.this$0).setSuccess(null);
                }
            }
        }
    }
}
