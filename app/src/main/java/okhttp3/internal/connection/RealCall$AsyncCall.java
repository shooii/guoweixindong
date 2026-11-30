package okhttp3.internal.connection;

import defpackage.ea1;
import defpackage.l21;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.Callback;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class RealCall$AsyncCall implements Runnable {
    private volatile AtomicInteger callsPerHost;
    private final Callback responseCallback;
    final /* synthetic */ RealCall this$0;

    public RealCall$AsyncCall(RealCall realCall, Callback callback) {
        callback.getClass();
        this.this$0 = realCall;
        this.responseCallback = callback;
        this.callsPerHost = new AtomicInteger(0);
    }

    public final void executeOn(ExecutorService executorService) {
        executorService.getClass();
        Dispatcher dispatcher = this.this$0.getClient().dispatcher();
        if (Util.assertionsEnabled && Thread.holdsLock(dispatcher)) {
            l21.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", dispatcher);
            return;
        }
        try {
            try {
                executorService.execute(this);
            } catch (RejectedExecutionException e) {
                InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                interruptedIOException.initCause(e);
                this.this$0.noMoreExchanges$okhttp(interruptedIOException);
                this.responseCallback.onFailure(this.this$0, interruptedIOException);
                this.this$0.getClient().dispatcher().finished$okhttp(this);
            }
        } catch (Throwable th) {
            this.this$0.getClient().dispatcher().finished$okhttp(this);
            throw th;
        }
    }

    public final RealCall getCall() {
        return this.this$0;
    }

    public final AtomicInteger getCallsPerHost() {
        return this.callsPerHost;
    }

    public final String getHost() {
        return this.this$0.getOriginalRequest().url().host();
    }

    public final Request getRequest() {
        return this.this$0.getOriginalRequest();
    }

    public final void reuseCallsPerHostFrom(RealCall$AsyncCall realCall$AsyncCall) {
        realCall$AsyncCall.getClass();
        this.callsPerHost = realCall$AsyncCall.callsPerHost;
    }

    @Override // java.lang.Runnable
    public void run() {
        OkHttpClient client;
        String str = "OkHttp " + this.this$0.redactedUrl$okhttp();
        RealCall realCall = this.this$0;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(str);
        try {
            RealCall.access$getTimeout$p(realCall).enter();
            boolean z = false;
            try {
                try {
                    try {
                        this.responseCallback.onResponse(realCall, realCall.getResponseWithInterceptorChain$okhttp());
                        client = realCall.getClient();
                    } catch (IOException e) {
                        e = e;
                        z = true;
                        if (z) {
                            Platform.Companion.get().log("Callback failure for " + RealCall.access$toLoggableString(realCall), 4, e);
                        } else {
                            this.responseCallback.onFailure(realCall, e);
                        }
                        client = realCall.getClient();
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        realCall.cancel();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            ea1.a(iOException, th);
                            this.responseCallback.onFailure(realCall, iOException);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    realCall.getClient().dispatcher().finished$okhttp(this);
                    throw th2;
                }
            } catch (IOException e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
            }
            client.dispatcher().finished$okhttp(this);
            threadCurrentThread.setName(name);
        } catch (Throwable th4) {
            threadCurrentThread.setName(name);
            throw th4;
        }
    }
}
