package defpackage;

import android.media.MediaCodec;
import android.media.MediaCodec$CryptoInfo;
import android.media.MediaCodec$CryptoInfo$Pattern;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ze implements lt2 {
    public static final ArrayDeque g = new ArrayDeque();
    public static final Object h = new Object();
    public final MediaCodec a;
    public final HandlerThread b;
    public Handler c;
    public final AtomicReference d;
    public final ai0 e;
    public boolean f;

    public ze(MediaCodec mediaCodec, HandlerThread handlerThread, ai0 ai0Var) {
        this.a = mediaCodec;
        this.b = handlerThread;
        this.e = ai0Var;
        this.d = new AtomicReference();
    }

    public static /* synthetic */ void e(ze zeVar, Message message) {
        zeVar.j(message);
    }

    public static void g(ul0 ul0Var, MediaCodec$CryptoInfo mediaCodec$CryptoInfo) {
        mediaCodec$CryptoInfo.numSubSamples = ul0Var.f;
        mediaCodec$CryptoInfo.numBytesOfClearData = i(ul0Var.d, mediaCodec$CryptoInfo.numBytesOfClearData);
        mediaCodec$CryptoInfo.numBytesOfEncryptedData = i(ul0Var.e, mediaCodec$CryptoInfo.numBytesOfEncryptedData);
        mediaCodec$CryptoInfo.key = (byte[]) fw3.n(h(ul0Var.b, mediaCodec$CryptoInfo.key));
        mediaCodec$CryptoInfo.iv = (byte[]) fw3.n(h(ul0Var.a, mediaCodec$CryptoInfo.iv));
        mediaCodec$CryptoInfo.mode = ul0Var.c;
        mediaCodec$CryptoInfo.setPattern(new MediaCodec$CryptoInfo$Pattern(ul0Var.g, ul0Var.h));
    }

    public static byte[] h(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public static int[] i(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    public static ze$b o() {
        ArrayDeque arrayDeque = g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new ze$b();
                }
                return (ze$b) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void p(ze$b ze_b) {
        ArrayDeque arrayDeque = g;
        synchronized (arrayDeque) {
            arrayDeque.add(ze_b);
        }
    }

    @Override // defpackage.lt2
    public void a(int i, int i2, ul0 ul0Var, long j, int i3) {
        d();
        ze$b ze_bO = o();
        ze_bO.a(i, i2, 0, j, i3);
        g(ul0Var, ze_bO.d);
        ((Handler) f85.h(this.c)).obtainMessage(2, ze_bO).sendToTarget();
    }

    @Override // defpackage.lt2
    public void b(int i, int i2, int i3, long j, int i4) {
        d();
        ze$b ze_bO = o();
        ze_bO.a(i, i2, i3, j, i4);
        ((Handler) f85.h(this.c)).obtainMessage(1, ze_bO).sendToTarget();
    }

    @Override // defpackage.lt2
    public void c(Bundle bundle) {
        d();
        ((Handler) f85.h(this.c)).obtainMessage(4, bundle).sendToTarget();
    }

    @Override // defpackage.lt2
    public void d() {
        RuntimeException runtimeException = (RuntimeException) this.d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    public final void f() {
        this.e.d();
        ((Handler) fw3.n(this.c)).obtainMessage(3).sendToTarget();
        this.e.a();
    }

    @Override // defpackage.lt2
    public void flush() {
        if (this.f) {
            try {
                n();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                d43.a(e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0057  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public final void j(Message message) {
        ze$b ze_b;
        ze$b ze_b2;
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                ze_b2 = null;
                if (i == 3) {
                    this.e.f();
                } else if (i != 4) {
                    gx3.a(this.d, (Object) null, new IllegalStateException(String.valueOf(i)));
                } else {
                    m((Bundle) message.obj);
                }
            } else {
                ze_b = (ze$b) message.obj;
                l(ze_b.a, ze_b.b, ze_b.d, ze_b.e, ze_b.f);
            }
            if (ze_b2 != null) {
                p(ze_b2);
            }
        }
        ze_b = (ze$b) message.obj;
        k(ze_b.a, ze_b.b, ze_b.c, ze_b.e, ze_b.f);
        ze_b2 = ze_b;
        if (ze_b2 != null) {
            p(ze_b2);
        }
    }

    public final void k(int i, int i2, int i3, long j, int i4) {
        try {
            this.a.queueInputBuffer(i, i2, i3, j, i4);
        } catch (RuntimeException e) {
            gx3.a(this.d, (Object) null, e);
        }
    }

    public final void l(int i, int i2, MediaCodec$CryptoInfo mediaCodec$CryptoInfo, long j, int i3) {
        try {
            synchronized (h) {
                this.a.queueSecureInputBuffer(i, i2, mediaCodec$CryptoInfo, j, i3);
            }
        } catch (RuntimeException e) {
            gx3.a(this.d, (Object) null, e);
        }
    }

    public final void m(Bundle bundle) {
        try {
            this.a.setParameters(bundle);
        } catch (RuntimeException e) {
            gx3.a(this.d, (Object) null, e);
        }
    }

    public final void n() {
        ((Handler) fw3.n(this.c)).removeCallbacksAndMessages(null);
        f();
    }

    @Override // defpackage.lt2
    public void shutdown() {
        if (this.f) {
            flush();
            this.b.quit();
        }
        this.f = false;
    }

    @Override // defpackage.lt2
    public void start() {
        if (this.f) {
            return;
        }
        this.b.start();
        this.c = new ze$a(this, this.b.getLooper());
        this.f = true;
    }

    public ze(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new ai0());
    }
}
