package com.bluetrum.utils;

import android.os.Handler;
import android.os.Looper;
import defpackage.tl5;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ThreadUtils {
    public static volatile Thread a;
    public static volatile Handler b;
    public static volatile ExecutorService c;

    public static void ensureMainThread() {
        if (isMainThread()) {
            return;
        }
        tl5.a("Must be called on the UI thread");
    }

    public static Handler getUiThreadHandler() {
        if (b == null) {
            b = new Handler(Looper.getMainLooper());
        }
        return b;
    }

    public static boolean isMainThread() {
        if (a == null) {
            a = Looper.getMainLooper().getThread();
        }
        return Thread.currentThread() == a;
    }

    public static Future<?> postOnBackgroundThread(Runnable runnable) {
        ExecutorService executorService;
        synchronized (ThreadUtils.class) {
            try {
                if (c == null) {
                    c = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
                }
                executorService = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return executorService.submit(runnable);
    }

    public static void postOnMainThread(Runnable runnable) {
        getUiThreadHandler().post(runnable);
    }

    public static void postOnMainThreadDelayed(Runnable runnable, long j) {
        getUiThreadHandler().postDelayed(runnable, j);
    }

    public static Future<?> postOnBackgroundThread(Callable<?> callable) {
        ExecutorService executorService;
        synchronized (ThreadUtils.class) {
            try {
                if (c == null) {
                    c = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
                }
                executorService = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return executorService.submit(callable);
    }
}
