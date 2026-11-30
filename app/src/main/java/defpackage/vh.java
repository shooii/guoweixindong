package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioAttributes$Builder;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat$Builder;
import android.media.AudioTrack;
import android.media.AudioTrack$Builder;
import android.os.Build$VERSION;
import android.os.Looper;
import android.util.Pair;
import java.util.Objects;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vh implements lg {
    public static boolean l = false;
    public final Context a;
    public final BiConsumer b;
    public final ms0$d c;
    public final ms0$b d;
    public final vh$c e;
    public cm2 f;
    public jc0 g;
    public nf h;
    public of i;
    public Looper j;
    public Context k;

    public vh(vh$b vh_b) {
        this.a = vh$b.a(vh_b);
        this.b = vh$b.b(vh_b);
        this.d = (ms0$b) fw3.n(vh$b.c(vh_b));
        this.c = vh$b.d(vh_b);
        this.h = vh$b.e(vh_b);
        vh$b.f(vh_b);
        this.e = vh$b.a(vh_b) != null ? new vh$c(this, null) : null;
        this.g = jc0.a;
    }

    public static /* synthetic */ of a(vh vhVar) {
        return vhVar.i;
    }

    public static /* synthetic */ nf b(vh vhVar, nf nfVar) {
        vhVar.h = nfVar;
        return nfVar;
    }

    public static String n(Looper looper) {
        return looper == null ? "null" : looper.getThread().getName();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001d A[Catch: IllegalArgumentException | UnsupportedOperationException -> 0x009e, PHI: r1
  0x001d: PHI (r1v6 int) = (r1v0 int), (r1v9 int) binds: [B:9:0x0013, B:11:0x001b] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {IllegalArgumentException | UnsupportedOperationException -> 0x009e, blocks: (B:2:0x0000, B:4:0x0009, B:6:0x000d, B:8:0x0011, B:10:0x0015, B:13:0x0025, B:15:0x002d, B:18:0x0077, B:19:0x007a, B:21:0x007e, B:22:0x0081, B:12:0x001d), top: B:34:0x0000 }] */
    public lh c(lg$g lg_g) throws lg$e {
        Context context;
        try {
            int i = lg_g.h;
            int i2 = lg_g.i;
            if (i2 == -1 || this.a == null || Build$VERSION.SDK_INT < 34) {
                context = null;
            } else {
                Context context2 = this.k;
                if (context2 != null) {
                    int deviceId = context2.getDeviceId();
                    i2 = lg_g.i;
                    if (deviceId != i2) {
                        this.k = this.a.createDeviceContext(i2);
                    }
                } else {
                    this.k = this.a.createDeviceContext(i2);
                }
                context = this.k;
                i = 0;
            }
            AudioTrack$Builder sessionId = new AudioTrack$Builder().setAudioAttributes(e(lg_g.g, lg_g.d)).setAudioFormat(new AudioFormat$Builder().setSampleRate(lg_g.b).setChannelMask(lg_g.c).setEncoding(lg_g.a).build()).setTransferMode(1).setBufferSizeInBytes(lg_g.f).setSessionId(i);
            sessionId.setOffloadedPlayback(lg_g.e);
            if (Build$VERSION.SDK_INT >= 34 && context != null) {
                sessionId.setContext(context);
            }
            BiConsumer biConsumer = this.b;
            if (biConsumer != null) {
                biConsumer.accept(sessionId, lg_g);
            }
            AudioTrack audioTrackBuild = sessionId.build();
            if (audioTrackBuild.getState() == 1) {
                return new lh(audioTrackBuild, lg_g, this.e, this.g);
            }
            try {
                audioTrackBuild.release();
            } catch (Exception unused) {
            }
            throw new lg$e();
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new lg$e(e);
        }
    }

    public final int d(int i) {
        return f85.L(i);
    }

    public final AudioAttributes e(gf gfVar, boolean z) {
        return z ? g() : gfVar.a();
    }

    public final int f(int i, int i2, int i3) {
        int minBufferSize = AudioTrack.getMinBufferSize(i, i2, i3);
        fw3.s(minBufferSize != -2);
        return minBufferSize;
    }

    public final AudioAttributes g() {
        return new AudioAttributes$Builder().setContentType(3).setFlags(16).setUsage(1).build();
    }

    @Override // defpackage.lg
    public void h(jc0 jc0Var) {
        this.g = jc0Var;
    }

    @Override // defpackage.lg
    public lg$g i(lg$c lg_c) throws lg$b {
        int i;
        boolean z;
        int i2;
        int i3;
        int iD;
        int iI0;
        boolean z2;
        zr1 zr1Var = lg_c.a;
        p(lg_c);
        if (Objects.equals(zr1Var.o, "audio/raw")) {
            fw3.d(f85.E0(zr1Var.I));
            int i4 = zr1Var.I;
            i = zr1Var.H;
            iD = d(zr1Var.G);
            iI0 = f85.i0(i4, zr1Var.G);
            z = lg_c.e;
            i2 = i4;
            z2 = false;
            i3 = 0;
        } else {
            i = zr1Var.H;
            jg jgVarA = lg_c.f ? this.d.a(zr1Var, lg_c.b) : jg.d;
            if (lg_c.f && jgVarA.a) {
                int iD2 = vz2.d((String) fw3.n(zr1Var.o), zr1Var.k);
                int iD3 = d(zr1Var.G);
                z2 = jgVarA.b;
                z = true;
                i3 = 1;
                i2 = iD2;
                iD = iD3;
                iI0 = -1;
            } else {
                Pair pairI = this.h.i(zr1Var, lg_c.b);
                if (pairI == null) {
                    throw new lg$b("Unable to configure passthrough for: " + zr1Var);
                }
                int iIntValue = ((Integer) pairI.first).intValue();
                int iIntValue2 = ((Integer) pairI.second).intValue();
                z = lg_c.e;
                i2 = iIntValue;
                i3 = 2;
                iD = iIntValue2;
                iI0 = -1;
                z2 = false;
            }
        }
        int i5 = zr1Var.j;
        if (Objects.equals(zr1Var.o, "audio/vnd.dts.hd;profile=lbr") && i5 == -1) {
            i5 = 768000;
        }
        int i6 = i5;
        int iA = lg_c.j;
        if (iA == -1) {
            int i7 = i;
            iA = this.c.a(f(i, iD, i2), i2, i3, iI0 != -1 ? iI0 : 1, i7, i6, z ? 8.0d : 1.0d);
            i = i7;
        }
        return new lg$g$a().t(i).p(iD).q(i2).o(iA).n(lg_c.g).m(lg_c.b).r(i3 == 1).s(lg_c.i).v(z).u(z2).w(lg_c.h).l();
    }

    @Override // defpackage.lg
    public void j(lg$f lg_f) {
        q();
        if (this.f == null) {
            cm2 cm2Var = new cm2(Thread.currentThread());
            this.f = cm2Var;
            cm2Var.l(false);
        }
        this.f.c(lg_f);
    }

    @Override // defpackage.lg
    public lg$d k(lg$c lg_c) {
        p(lg_c);
        jg jgVarA = this.d.a(lg_c.a, lg_c.b);
        return new lg$d$a().f(m(lg_c)).g(jgVarA.a).h(jgVarA.b).i(jgVarA.c).e();
    }

    @Override // defpackage.lg
    public /* bridge */ /* synthetic */ kg l(lg$g lg_g) {
        return c(lg_g);
    }

    public final int m(lg$c lg_c) {
        zr1 zr1Var = lg_c.a;
        if (!Objects.equals(zr1Var.o, "audio/raw")) {
            return this.h.l(zr1Var, lg_c.b) ? 2 : 0;
        }
        int i = zr1Var.I;
        if (i == 2) {
            return 2;
        }
        if (!lg_c.d) {
            return 0;
        }
        boolean zE0 = f85.E0(i);
        int i2 = zr1Var.I;
        if (zE0) {
            return Build$VERSION.SDK_INT < f85.J(i2) ? 0 : 2;
        }
        nn2.h("ATAudioOutputProvider", "Invalid PCM encoding: " + i2);
        return 0;
    }

    public void o(nf nfVar) {
        q();
        nf nfVar2 = this.h;
        if (nfVar2 == null || nfVar.equals(nfVar2)) {
            return;
        }
        this.h = nfVar;
        cm2 cm2Var = this.f;
        if (cm2Var != null) {
            cm2Var.k(new uh());
        }
    }

    public final void p(lg$c lg_c) {
        Context context;
        q();
        of ofVar = this.i;
        if (ofVar == null && (context = this.a) != null) {
            of ofVar2 = new of(context, new th(this), lg_c.b, lg_c.c);
            this.i = ofVar2;
            this.h = ofVar2.h();
        } else if (ofVar != null) {
            AudioDeviceInfo audioDeviceInfo = lg_c.c;
            if (audioDeviceInfo != null) {
                ofVar.j(audioDeviceInfo);
            }
            this.i.i(lg_c.b);
        }
        fw3.n(this.h);
    }

    public final void q() {
        if (this.a == null) {
            return;
        }
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.j;
        fw3.x(looper == null || looper == looperMyLooper, "AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", n(looper), n(looperMyLooper));
        this.j = looperMyLooper;
    }

    @Override // defpackage.lg
    public void release() {
        cm2 cm2Var = this.f;
        if (cm2Var != null) {
            cm2Var.h();
        }
        of ofVar = this.i;
        if (ofVar != null) {
            ofVar.k();
        }
    }

    public /* synthetic */ vh(vh$b vh_b, vh$a vh_a) {
        this(vh_b);
    }
}
