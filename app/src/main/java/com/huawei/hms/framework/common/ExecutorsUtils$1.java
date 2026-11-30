package com.huawei.hms.framework.common;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ExecutorsUtils$1 implements ThreadFactory {
    private final AtomicInteger threadNumbers = new AtomicInteger(0);
    final /* synthetic */ String val$threadName;

    public ExecutorsUtils$1(String str) {
        this.val$threadName = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return ExecutorsUtils.newThread(runnable, this.val$threadName + BundleUtil.UNDERLINE_TAG + this.threadNumbers.getAndIncrement());
    }
}
