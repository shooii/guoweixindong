package io.netty.handler.ssl;

import io.netty.buffer.Unpooled;
import io.netty.handler.codec.DecoderException;
import io.netty.util.concurrent.EventExecutor;
import java.util.concurrent.RejectedExecutionException;
import javax.net.ssl.SSLException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class SslHandler$SslTasksRunner implements Runnable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final boolean inUnwrap;
    private final Runnable runCompleteTask = new SslHandler$SslTasksRunner$1(this);
    final /* synthetic */ SslHandler this$0;

    public SslHandler$SslTasksRunner(SslHandler sslHandler, boolean z) {
        this.this$0 = sslHandler;
        this.inUnwrap = z;
    }

    public static /* synthetic */ void access$2000(SslHandler$SslTasksRunner sslHandler$SslTasksRunner) {
        sslHandler$SslTasksRunner.resumeOnEventExecutor();
    }

    public static /* synthetic */ void access$2100(SslHandler$SslTasksRunner sslHandler$SslTasksRunner, Throwable th) {
        sslHandler$SslTasksRunner.safeExceptionCaught(th);
    }

    private void handleException(Throwable th) {
        EventExecutor eventExecutorExecutor = SslHandler.access$900(this.this$0).executor();
        if (eventExecutorExecutor.inEventLoop()) {
            SslHandler.access$1400(this.this$0, 128);
            safeExceptionCaught(th);
        } else {
            try {
                eventExecutorExecutor.execute(new SslHandler$SslTasksRunner$3(this, th));
            } catch (RejectedExecutionException unused) {
                SslHandler.access$1400(this.this$0, 128);
                SslHandler.access$900(this.this$0).fireExceptionCaught(th);
            }
        }
    }

    private void resumeOnEventExecutor() {
        SslHandler.access$1400(this.this$0, 128);
        try {
            int i = SslHandler$11.$SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[SslHandler.access$100(this.this$0).getHandshakeStatus().ordinal()];
            if (i == 1) {
                SslHandler.access$1500(this.this$0, this);
                return;
            }
            if (i == 2 || i == 3) {
                SslHandler.access$1600(this.this$0);
                try {
                    SslHandler sslHandler = this.this$0;
                    SslHandler.access$1700(sslHandler, SslHandler.access$900(sslHandler), this.inUnwrap);
                    if (this.inUnwrap) {
                        SslHandler sslHandler2 = this.this$0;
                        SslHandler.access$1800(sslHandler2, SslHandler.access$900(sslHandler2));
                    }
                    SslHandler sslHandler3 = this.this$0;
                    SslHandler.access$1200(sslHandler3, SslHandler.access$900(sslHandler3));
                    tryDecodeAgain();
                    return;
                } catch (Throwable th) {
                    taskError(th);
                    return;
                }
            }
            if (i != 4) {
                if (i != 5) {
                    throw new AssertionError();
                }
                try {
                    SslHandler sslHandler4 = this.this$0;
                    SslHandler.access$1800(sslHandler4, SslHandler.access$900(sslHandler4));
                    tryDecodeAgain();
                    return;
                } catch (SSLException e) {
                    SslHandler sslHandler5 = this.this$0;
                    SslHandler.access$1000(sslHandler5, SslHandler.access$900(sslHandler5), e);
                    return;
                }
            }
            try {
                SslHandler sslHandler6 = this.this$0;
                if (!SslHandler.access$1900(sslHandler6, SslHandler.access$900(sslHandler6), false) && this.inUnwrap) {
                    SslHandler sslHandler7 = this.this$0;
                    SslHandler.access$1800(sslHandler7, SslHandler.access$900(sslHandler7));
                }
                SslHandler sslHandler8 = this.this$0;
                SslHandler.access$1200(sslHandler8, SslHandler.access$900(sslHandler8));
                tryDecodeAgain();
                return;
            } catch (Throwable th2) {
                taskError(th2);
                return;
            }
            safeExceptionCaught(th);
        } catch (Throwable th3) {
            safeExceptionCaught(th3);
        }
    }

    private void safeExceptionCaught(Throwable th) {
        try {
            SslHandler sslHandler = this.this$0;
            sslHandler.exceptionCaught(SslHandler.access$900(sslHandler), wrapIfNeeded(th));
        } catch (Throwable th2) {
            SslHandler.access$900(this.this$0).fireExceptionCaught(th2);
        }
    }

    private void taskError(Throwable th) {
        boolean z = this.inUnwrap;
        SslHandler sslHandler = this.this$0;
        if (!z) {
            SslHandler.access$1100(sslHandler, SslHandler.access$900(sslHandler), th);
            SslHandler sslHandler2 = this.this$0;
            SslHandler.access$1200(sslHandler2, SslHandler.access$900(sslHandler2));
        } else {
            try {
                SslHandler.access$1000(sslHandler, SslHandler.access$900(sslHandler), th);
            } catch (Throwable th2) {
                safeExceptionCaught(th2);
            }
        }
    }

    private void tryDecodeAgain() {
        try {
            SslHandler sslHandler = this.this$0;
            sslHandler.channelRead(SslHandler.access$900(sslHandler), Unpooled.EMPTY_BUFFER);
        } catch (Throwable th) {
            try {
                safeExceptionCaught(th);
            } finally {
                SslHandler.access$1300(this.this$0, SslHandler.access$900(this.this$0));
            }
        }
    }

    private Throwable wrapIfNeeded(Throwable th) {
        return (this.inUnwrap && !(th instanceof DecoderException)) ? new DecoderException(th) : th;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Runnable delegatedTask = SslHandler.access$100(this.this$0).getDelegatedTask();
            if (delegatedTask == null) {
                return;
            }
            if (delegatedTask instanceof AsyncRunnable) {
                ((AsyncRunnable) delegatedTask).run(this.runCompleteTask);
            } else {
                delegatedTask.run();
                runComplete();
            }
        } catch (Throwable th) {
            handleException(th);
        }
    }

    public void runComplete() {
        SslHandler.access$900(this.this$0).executor().execute(new SslHandler$SslTasksRunner$2(this));
    }
}
