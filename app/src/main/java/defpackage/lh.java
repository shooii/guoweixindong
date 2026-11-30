package defpackage;

import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Build$VERSION;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lh implements kg {
    public static final Object q = new Object();
    public static ScheduledExecutorService r;
    public static int s;
    public final AudioTrack a;
    public final lg$g b;
    public final lh$b c;
    public lh$d d;
    public final xh e;
    public final boolean f;
    public final int g;
    public final lh$f h;
    public final cm2 i;
    public boolean j;
    public long k;
    public long l;
    public long m;
    public int n;
    public int o;
    public int p;

    public lh(AudioTrack audioTrack, lg$g lg_g, lh$b lh_b, jc0 jc0Var) {
        int iI0;
        this.a = audioTrack;
        this.b = lg_g;
        this.c = lh_b;
        cm2 cm2Var = new cm2(Thread.currentThread());
        this.i = cm2Var;
        cm2Var.l(false);
        boolean zE0 = f85.E0(lg_g.a);
        this.f = zE0;
        if (zE0) {
            iI0 = f85.i0(lg_g.a, Integer.bitCount(lg_g.c));
            this.g = iI0;
        } else {
            iI0 = -1;
            this.g = -1;
        }
        this.e = new xh(new lh$e(this, null), jc0Var, audioTrack, lg_g.a, iI0, lg_g.f);
        if (lh_b != null) {
            this.d = new lh$d(audioTrack, lh_b, null);
        }
        this.h = p() ? new lh$f(this, null) : null;
    }

    public static void A(AudioTrack audioTrack, cm2 cm2Var) {
        Handler handlerZ = f85.z();
        synchronized (q) {
            try {
                ScheduledExecutorService scheduledExecutorServiceQ0 = r;
                if (scheduledExecutorServiceQ0 == null) {
                    scheduledExecutorServiceQ0 = f85.Q0("ExoPlayer:AudioTrackReleaseThread");
                    r = scheduledExecutorServiceQ0;
                }
                s++;
                scheduledExecutorServiceQ0.schedule(new ih(audioTrack, handlerZ, cm2Var), 20L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void a(AudioTrack audioTrack, Handler handler, cm2 cm2Var) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new jh(cm2Var));
            }
            synchronized (q) {
                try {
                    int i = s - 1;
                    s = i;
                    if (i == 0) {
                        ((ScheduledExecutorService) fw3.n(r)).shutdown();
                        r = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new jh(cm2Var));
            }
            synchronized (q) {
                try {
                    int i2 = s - 1;
                    s = i2;
                    if (i2 == 0) {
                        ((ScheduledExecutorService) fw3.n(r)).shutdown();
                        r = null;
                    }
                    throw th2;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public static /* synthetic */ void d(cm2 cm2Var) {
        cm2Var.k(new kh());
    }

    public static /* synthetic */ long s(lh lhVar) {
        return lhVar.w();
    }

    public static /* synthetic */ cm2 t(lh lhVar) {
        return lhVar.i;
    }

    public static /* synthetic */ AudioTrack u(lh lhVar) {
        return lhVar.a;
    }

    public static boolean y(int i) {
        return i == -6 || i == -32;
    }

    public final int B(AudioTrack audioTrack, ByteBuffer byteBuffer, long j) {
        return audioTrack.write(byteBuffer, byteBuffer.remaining(), 1, j * 1000);
    }

    @Override // defpackage.kg
    public zt3 b() {
        PlaybackParams playbackParams = this.a.getPlaybackParams();
        return new zt3(playbackParams.getSpeed(), playbackParams.getPitch());
    }

    @Override // defpackage.kg
    public void c(zt3 zt3Var) {
        try {
            this.a.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(zt3Var.a).setPitch(zt3Var.b).setAudioFallbackMode(2));
        } catch (IllegalArgumentException e) {
            nn2.i("AudioTrackAudioOutput", "Failed to set playback params", e);
        }
        this.e.o(this.a.getPlaybackParams().getSpeed());
    }

    @Override // defpackage.kg
    public void e(int i, int i2) {
        this.a.setOffloadDelayPadding(i, i2);
    }

    @Override // defpackage.kg
    public void f(float f) {
        this.a.setVolume(f);
    }

    @Override // defpackage.kg
    public void g(dv3 dv3Var) {
        if (Build$VERSION.SDK_INT < 31) {
            return;
        }
        LogSessionId logSessionIdA = dv3Var.a();
        if (logSessionIdA.equals(cv3.a())) {
            return;
        }
        this.a.setLogSessionId(logSessionIdA);
    }

    @Override // defpackage.kg
    public long h() {
        return this.e.b();
    }

    @Override // defpackage.kg
    public boolean i() {
        return this.e.i(w());
    }

    @Override // defpackage.kg
    public int j() {
        return this.a.getSampleRate();
    }

    @Override // defpackage.kg
    public void k(int i) {
        this.a.attachAuxEffect(i);
    }

    @Override // defpackage.kg
    public void l() {
        if (this.a.getPlayState() != 3) {
            return;
        }
        this.a.setOffloadEndOfStream();
        this.e.a();
    }

    @Override // defpackage.kg
    public boolean m(ByteBuffer byteBuffer, int i, long j) throws kg$b {
        int iWrite;
        lh$b lh_b;
        if (!this.f && this.o == 0) {
            this.o = ms0.Y(this.b.a, byteBuffer);
        }
        z();
        int iRemaining = byteBuffer.remaining();
        if (this.b.d) {
            if (j == Long.MIN_VALUE) {
                j = this.m;
            } else {
                this.m = j;
            }
            iWrite = B(this.a, byteBuffer, j);
        } else {
            iWrite = this.a.write(byteBuffer, byteBuffer.remaining(), 1);
        }
        if (iWrite < 0) {
            boolean zY = y(iWrite);
            if (zY && (lh_b = this.c) != null) {
                lh_b.a();
            }
            throw new kg$b(iWrite, zY);
        }
        boolean z = iWrite == iRemaining;
        if (this.f) {
            this.k += (long) iWrite;
            return z;
        }
        if (z) {
            this.l += ((long) this.o) * ((long) i);
        }
        return z;
    }

    @Override // defpackage.kg
    public void n(float f) {
        this.a.setAuxEffectSendLevel(f);
    }

    @Override // defpackage.kg
    public void o(kg$a kg_a) {
        this.i.c(kg_a);
    }

    @Override // defpackage.kg
    public boolean p() {
        return this.a.isOffloadedPlayback();
    }

    @Override // defpackage.kg
    public void pause() {
        this.e.m();
        if (!this.j || p()) {
            this.a.pause();
        }
    }

    @Override // defpackage.kg
    public void play() {
        this.e.p();
        if (!this.j || p()) {
            this.a.play();
        }
    }

    @Override // defpackage.kg
    public long q() {
        return this.a.getBufferSizeInFrames();
    }

    @Override // defpackage.kg
    public int r() {
        return this.a.getAudioSessionId();
    }

    @Override // defpackage.kg
    public void release() {
        if (this.e.h()) {
            this.a.pause();
        }
        if (p()) {
            lh$f.a((lh$f) fw3.n(this.h));
        }
        lh$d lh_d = this.d;
        if (lh_d != null) {
            lh$d.d(lh_d);
            this.d = null;
        }
        A(this.a, this.i);
    }

    @Override // defpackage.kg
    public void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        this.a.setPreferredDevice(audioDeviceInfo);
    }

    @Override // defpackage.kg
    public void stop() {
        if (this.j) {
            return;
        }
        this.j = true;
        this.e.g(w());
        this.a.stop();
        this.n = 0;
    }

    public final int v(long j) {
        return this.a.getUnderrunCount();
    }

    public final long w() {
        return this.f ? f85.k(this.k, this.g) : this.l;
    }

    public final boolean x(long j) {
        int iV = v(j);
        boolean z = iV > this.p;
        this.p = iV;
        return z;
    }

    public final void z() {
        if (x(w())) {
            this.i.k(new hh());
        }
    }
}
