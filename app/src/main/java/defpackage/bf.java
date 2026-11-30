package defpackage;

import android.media.MediaCodec;
import android.media.MediaCodec$BufferInfo;
import android.media.MediaCodec$Callback;
import android.media.MediaCodec$CodecException;
import android.media.MediaCodec$CryptoException;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bf extends MediaCodec$Callback {
    public final HandlerThread b;
    public Handler c;
    public MediaFormat h;
    public MediaFormat i;
    public MediaCodec$CodecException j;
    public MediaCodec$CryptoException k;
    public long l;
    public boolean m;
    public IllegalStateException n;
    public jt2$c o;
    public final Object a = new Object();
    public final ta0 d = new ta0();
    public final ta0 e = new ta0();
    public final ArrayDeque f = new ArrayDeque();
    public final ArrayDeque g = new ArrayDeque();

    public bf(HandlerThread handlerThread) {
        this.b = handlerThread;
    }

    public static /* synthetic */ void a(bf bfVar) {
        bfVar.n();
    }

    public final void b(MediaFormat mediaFormat) {
        this.e.a(-2);
        this.g.add(mediaFormat);
    }

    public int c() {
        synchronized (this.a) {
            try {
                j();
                int iE = -1;
                if (i()) {
                    return -1;
                }
                if (!this.d.d()) {
                    iE = this.d.e();
                }
                return iE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int d(MediaCodec$BufferInfo mediaCodec$BufferInfo) {
        synchronized (this.a) {
            try {
                j();
                if (i()) {
                    return -1;
                }
                if (this.e.d()) {
                    return -1;
                }
                int iE = this.e.e();
                if (iE >= 0) {
                    fw3.n(this.h);
                    MediaCodec$BufferInfo mediaCodec$BufferInfo2 = (MediaCodec$BufferInfo) this.f.remove();
                    mediaCodec$BufferInfo.set(mediaCodec$BufferInfo2.offset, mediaCodec$BufferInfo2.size, mediaCodec$BufferInfo2.presentationTimeUs, mediaCodec$BufferInfo2.flags);
                } else if (iE == -2) {
                    this.h = (MediaFormat) this.g.remove();
                }
                return iE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        synchronized (this.a) {
            this.l++;
            ((Handler) f85.h(this.c)).post(new af(this));
        }
    }

    public final void f() {
        if (!this.g.isEmpty()) {
            this.i = (MediaFormat) this.g.getLast();
        }
        this.d.b();
        this.e.b();
        this.f.clear();
        this.g.clear();
    }

    public MediaFormat g() {
        MediaFormat mediaFormat;
        synchronized (this.a) {
            try {
                mediaFormat = this.h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    public void h(MediaCodec mediaCodec) {
        fw3.s(this.c == null);
        this.b.start();
        Handler handler = new Handler(this.b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.c = handler;
    }

    public final boolean i() {
        return this.l > 0 || this.m;
    }

    public final void j() {
        k();
        m();
        l();
    }

    public final void k() {
        IllegalStateException illegalStateException = this.n;
        if (illegalStateException == null) {
            return;
        }
        this.n = null;
        throw illegalStateException;
    }

    public final void l() {
        MediaCodec$CryptoException mediaCodec$CryptoException = this.k;
        if (mediaCodec$CryptoException == null) {
            return;
        }
        this.k = null;
        throw mediaCodec$CryptoException;
    }

    public final void m() {
        MediaCodec$CodecException mediaCodec$CodecException = this.j;
        if (mediaCodec$CodecException == null) {
            return;
        }
        this.j = null;
        throw mediaCodec$CodecException;
    }

    public final void n() {
        synchronized (this.a) {
            try {
                if (this.m) {
                    return;
                }
                long j = this.l - 1;
                this.l = j;
                if (j > 0) {
                    return;
                }
                if (j < 0) {
                    o(new IllegalStateException());
                } else {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(IllegalStateException illegalStateException) {
        synchronized (this.a) {
            this.n = illegalStateException;
        }
    }

    @Override // android.media.MediaCodec$Callback
    public void onCryptoError(MediaCodec mediaCodec, MediaCodec$CryptoException mediaCodec$CryptoException) {
        synchronized (this.a) {
            this.k = mediaCodec$CryptoException;
        }
    }

    @Override // android.media.MediaCodec$Callback
    public void onError(MediaCodec mediaCodec, MediaCodec$CodecException mediaCodec$CodecException) {
        synchronized (this.a) {
            this.j = mediaCodec$CodecException;
        }
    }

    @Override // android.media.MediaCodec$Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        synchronized (this.a) {
            try {
                this.d.a(i);
                jt2$c jt2_c = this.o;
                if (jt2_c != null) {
                    jt2_c.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec$Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec$BufferInfo mediaCodec$BufferInfo) {
        synchronized (this.a) {
            try {
                MediaFormat mediaFormat = this.i;
                if (mediaFormat != null) {
                    b(mediaFormat);
                    this.i = null;
                }
                this.e.a(i);
                this.f.add(mediaCodec$BufferInfo);
                jt2$c jt2_c = this.o;
                if (jt2_c != null) {
                    jt2_c.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec$Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.a) {
            b(mediaFormat);
            this.i = null;
        }
    }

    public void p(jt2$c jt2_c) {
        synchronized (this.a) {
            this.o = jt2_c;
        }
    }

    public void q() {
        synchronized (this.a) {
            this.m = true;
            this.b.quit();
            f();
        }
    }

    public void r(Runnable runnable) {
        synchronized (this.a) {
            j();
            runnable.run();
        }
    }
}
