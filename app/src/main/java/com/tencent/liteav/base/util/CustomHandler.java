package com.tencent.liteav.base.util;

import android.os.Handler;
import android.os.Handler$Callback;
import android.os.Looper;
import android.os.MessageQueue$IdleHandler;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav")
public class CustomHandler extends Handler {
    private static final long TIMEOUT_QUIT_LOOPER = 30000;
    private Runnable mQuitLooperTimeoutRunnable;
    private final String mTAG;
    private final Handler mUIHandler;

    public CustomHandler(Looper looper, Handler$Callback handler$Callback) {
        super(looper, handler$Callback);
        this.mUIHandler = new Handler(Looper.getMainLooper());
        this.mQuitLooperTimeoutRunnable = new CustomHandler$1(this);
        String str = "TXCHandler";
        try {
            str = "TXCHandler_" + hashCode();
            LiteavLog.i(str, "[" + Thread.currentThread().getName() + "]");
        } catch (Throwable th) {
            LiteavLog.e("CustomHandler", "init failed.", th);
        }
        this.mTAG = str;
    }

    public static /* synthetic */ String access$000(CustomHandler customHandler) {
        return customHandler.mTAG;
    }

    public static /* synthetic */ boolean lambda$quitLooper$2(CustomHandler customHandler) {
        LiteavLog.i(customHandler.mTAG, "queue idle handle.");
        if (LiteavSystemInfo.getSystemOSVersionInt() >= 18) {
            customHandler.getLooper().quitSafely();
        } else {
            customHandler.getLooper().quit();
        }
        customHandler.mUIHandler.removeCallbacks(customHandler.mQuitLooperTimeoutRunnable);
        return false;
    }

    public static /* synthetic */ void lambda$quitLooper$3(CustomHandler customHandler, MessageQueue$IdleHandler messageQueue$IdleHandler) {
        Looper looper = customHandler.getLooper();
        Looper mainLooper = Looper.getMainLooper();
        String str = customHandler.mTAG;
        if (looper == mainLooper) {
            LiteavLog.e(str, "try to quitLooper main looper!");
        } else {
            LiteavLog.i(str, "add idle handle.");
            Looper.myQueue().addIdleHandler(messageQueue$IdleHandler);
        }
    }

    public static /* synthetic */ void lambda$runAndWaitDone$0(Runnable runnable, CountDownLatch countDownLatch) {
        runnable.run();
        countDownLatch.countDown();
    }

    public static /* synthetic */ void lambda$runAndWaitDone$1(Runnable runnable, CountDownLatch countDownLatch) {
        runnable.run();
        countDownLatch.countDown();
    }

    public boolean isCurrentThread() {
        try {
            return Looper.myLooper() != null && Looper.myLooper() == getLooper();
        } catch (Throwable th) {
            LiteavLog.e("CustomHandler", "isCurrentThread failed.", th);
            return false;
        }
    }

    public boolean postDelayedTask(Runnable runnable, long j) {
        try {
            return postDelayed(runnable, j);
        } catch (Throwable th) {
            LiteavLog.e("CustomHandler", "postDelayedTask failed.", th);
            return false;
        }
    }

    public boolean postTask(Runnable runnable) {
        try {
            return post(runnable);
        } catch (Throwable th) {
            LiteavLog.e("CustomHandler", "postTask failed.", th);
            return false;
        }
    }

    public void quitLooper() {
        try {
            post(d.a(this, c.a(this)));
            this.mUIHandler.postDelayed(this.mQuitLooperTimeoutRunnable, TIMEOUT_QUIT_LOOPER);
        } catch (Throwable th) {
            LiteavLog.e("CustomHandler", "quitLooper failed.", th);
        }
    }

    public void quitLooperAndWaitDone() {
        quitLooper();
        try {
            getLooper().getThread().join();
        } catch (InterruptedException unused) {
        }
    }

    public boolean runAndWaitDone(Runnable runnable, long j) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        boolean zPost = post(b.a(runnable, countDownLatch));
        if (zPost) {
            try {
                countDownLatch.await(j, TimeUnit.MILLISECONDS);
                return zPost;
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        return zPost;
    }

    public boolean runOrPost(Runnable runnable, int i) {
        if (!getLooper().getThread().isAlive()) {
            return false;
        }
        if (Looper.myLooper() != getLooper() || i != 0) {
            return i == 0 ? post(runnable) : postDelayed(runnable, i);
        }
        runnable.run();
        return true;
    }

    public boolean runAndWaitDone(Runnable runnable) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        boolean zPost = post(a.a(runnable, countDownLatch));
        if (zPost) {
            try {
                countDownLatch.await();
                return zPost;
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        return zPost;
    }

    public boolean runOrPost(Runnable runnable) {
        return runOrPost(runnable, 0);
    }

    public CustomHandler(Looper looper) {
        this(looper, null);
    }
}
