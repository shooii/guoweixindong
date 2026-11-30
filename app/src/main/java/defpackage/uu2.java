package defpackage;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec$CryptoException;
import android.media.MediaDrm$MediaDrmStateException;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackMetrics$Builder;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.media.metrics.TrackChangeEvent$Builder;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.media3.exoplayer.g;
import com.amap.api.services.core.AMapException;
import com.google.common.collect.p;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class uu2 implements i9, au3$a {
    public int A;
    public boolean B;
    public final Context a;
    public final au3 c;
    public final PlaybackSession d;
    public String j;
    public PlaybackMetrics$Builder k;
    public int l;
    public wt3 o;
    public uu2$b p;
    public uu2$b q;
    public uu2$b r;
    public zr1 s;
    public zr1 t;
    public zr1 u;
    public boolean v;
    public int w;
    public boolean x;
    public int y;
    public int z;
    public final Executor b = km.a();
    public final iz4$c f = new iz4$c();
    public final iz4$b g = new iz4$b();
    public final HashMap i = new HashMap();
    public final HashMap h = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public int m = 0;
    public int n = 0;

    public uu2(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        cu0 cu0Var = new cu0();
        this.c = cu0Var;
        cu0Var.g(this);
    }

    public static /* synthetic */ void A0(uu2 uu2Var, NetworkEvent networkEvent) {
        uu2Var.d.reportNetworkEvent(networkEvent);
    }

    public static /* synthetic */ void B0(uu2 uu2Var, TrackChangeEvent trackChangeEvent) {
        uu2Var.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public static /* synthetic */ void C0(uu2 uu2Var, PlaybackStateEvent playbackStateEvent) {
        uu2Var.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    public static uu2 E0(Context context) {
        MediaMetricsManager mediaMetricsManagerA = ou2.a(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerA == null) {
            return null;
        }
        return new uu2(context, mediaMetricsManagerA.createPlaybackSession());
    }

    public static int G0(int i) {
        switch (f85.X(i)) {
            case wt3.ERROR_CODE_DRM_PROVISIONING_FAILED /* 6002 */:
                return 24;
            case wt3.ERROR_CODE_DRM_CONTENT_ERROR /* 6003 */:
                return 28;
            case wt3.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED /* 6004 */:
                return 25;
            case wt3.ERROR_CODE_DRM_DISALLOWED_OPERATION /* 6005 */:
                return 26;
            default:
                return 27;
        }
    }

    public static w31 H0(p pVar) {
        w31 w31Var;
        e65 it = pVar.iterator();
        while (it.hasNext()) {
            o25$a o25_a = (o25$a) it.next();
            for (int i = 0; i < o25_a.a; i++) {
                if (o25_a.f(i) && (w31Var = o25_a.b(i).s) != null) {
                    return w31Var;
                }
            }
        }
        return null;
    }

    public static int I0(w31 w31Var) {
        for (int i = 0; i < w31Var.d; i++) {
            UUID uuid = w31Var.c(i).b;
            if (uuid.equals(ev.d)) {
                return 3;
            }
            if (uuid.equals(ev.e)) {
                return 2;
            }
            if (uuid.equals(ev.c)) {
                return 6;
            }
        }
        return 1;
    }

    public static uu2$a J0(wt3 wt3Var, Context context, boolean z) {
        int i;
        boolean z2;
        if (wt3Var.errorCode == 1001) {
            return new uu2$a(20, 0);
        }
        if (wt3Var instanceof g) {
            g gVar = (g) wt3Var;
            z2 = gVar.type == 1;
            i = gVar.rendererFormatSupport;
        } else {
            i = 0;
            z2 = false;
        }
        Throwable th = (Throwable) fw3.n(wt3Var.getCause());
        if (!(th instanceof IOException)) {
            if (z2 && (i == 0 || i == 1)) {
                return new uu2$a(35, 0);
            }
            if (z2 && i == 3) {
                return new uu2$a(15, 0);
            }
            if (z2 && i == 2) {
                return new uu2$a(23, 0);
            }
            if (th instanceof qt2$c) {
                return new uu2$a(13, f85.Y(((qt2$c) th).diagnosticInfo));
            }
            if (th instanceof mt2) {
                return new uu2$a(14, ((mt2) th).errorCode);
            }
            if (th instanceof OutOfMemoryError) {
                return new uu2$a(14, 0);
            }
            if (th instanceof eh$c) {
                return new uu2$a(17, ((eh$c) th).audioTrackState);
            }
            if (th instanceof eh$f) {
                return new uu2$a(18, ((eh$f) th).errorCode);
            }
            if (!(th instanceof MediaCodec$CryptoException)) {
                return new uu2$a(22, 0);
            }
            int errorCode = ((MediaCodec$CryptoException) th).getErrorCode();
            return new uu2$a(G0(errorCode), errorCode);
        }
        if (th instanceof h42) {
            return new uu2$a(5, ((h42) th).responseCode);
        }
        if ((th instanceof g42) || (th instanceof rp3)) {
            return new uu2$a(z ? 10 : 11, 0);
        }
        boolean z3 = th instanceof f42;
        if (z3 || (th instanceof u55$a)) {
            if (p43.e(context).g() == 1) {
                return new uu2$a(3, 0);
            }
            Throwable cause = th.getCause();
            if (cause instanceof UnknownHostException) {
                return new uu2$a(6, 0);
            }
            if (cause instanceof SocketTimeoutException) {
                return new uu2$a(7, 0);
            }
            return (z3 && ((f42) th).type == 1) ? new uu2$a(4, 0) : new uu2$a(8, 0);
        }
        if (wt3Var.errorCode == 1002) {
            return new uu2$a(21, 0);
        }
        if (!(th instanceof x31$a)) {
            if (!(th instanceof dp1$b) || !(th.getCause() instanceof FileNotFoundException)) {
                return new uu2$a(9, 0);
            }
            Throwable cause2 = ((Throwable) fw3.n(th.getCause())).getCause();
            return ((cause2 instanceof ErrnoException) && ((ErrnoException) cause2).errno == OsConstants.EACCES) ? new uu2$a(32, 0) : new uu2$a(31, 0);
        }
        Throwable th2 = (Throwable) fw3.n(th.getCause());
        if (th2 instanceof MediaDrm$MediaDrmStateException) {
            int iY = f85.Y(((MediaDrm$MediaDrmStateException) th2).getDiagnosticInfo());
            return new uu2$a(G0(iY), iY);
        }
        if (th2 instanceof MediaDrmResetException) {
            return new uu2$a(27, 0);
        }
        if (th2 instanceof NotProvisionedException) {
            return new uu2$a(24, 0);
        }
        if (th2 instanceof DeniedByServerException) {
            return new uu2$a(29, 0);
        }
        if (th2 instanceof o65) {
            return new uu2$a(23, 0);
        }
        return th2 instanceof dt0$e ? new uu2$a(28, 0) : new uu2$a(30, 0);
    }

    public static Pair K0(String str) {
        String[] strArrH1 = f85.h1(str, "-");
        return Pair.create(strArrH1[0], strArrH1.length >= 2 ? strArrH1[1] : null);
    }

    public static int M0(Context context) {
        switch (p43.e(context).g()) {
            case 0:
                return 0;
            case 1:
                return 9;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
            case 8:
            default:
                return 1;
            case 7:
                return 3;
            case 9:
                return 8;
            case 10:
                return 7;
        }
    }

    public static int N0(eu2 eu2Var) {
        eu2$h eu2_h = eu2Var.b;
        if (eu2_h == null) {
            return 0;
        }
        int iY0 = f85.y0(eu2_h.a, eu2_h.b);
        if (iY0 == 0) {
            return 3;
        }
        if (iY0 != 1) {
            return iY0 != 2 ? 1 : 4;
        }
        return 5;
    }

    public static int O0(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 1 : 4;
        }
        return 3;
    }

    public static /* synthetic */ void y0(uu2 uu2Var, PlaybackErrorEvent playbackErrorEvent) {
        uu2Var.d.reportPlaybackErrorEvent(playbackErrorEvent);
    }

    public static /* synthetic */ void z0(uu2 uu2Var, PlaybackMetrics playbackMetrics) {
        uu2Var.d.reportPlaybackMetrics(playbackMetrics);
    }

    @Override // defpackage.i9
    public void A(i9$a i9_a, fp0 fp0Var) {
        this.y += fp0Var.g;
        this.z += fp0Var.e;
    }

    public final boolean D0(uu2$b uu2_b) {
        return uu2_b != null && uu2_b.c.equals(this.c.a());
    }

    public final void F0() {
        PlaybackMetrics$Builder playbackMetrics$Builder = this.k;
        if (playbackMetrics$Builder != null && this.B) {
            playbackMetrics$Builder.setAudioUnderrunCount(this.A);
            this.k.setVideoFramesDropped(this.y);
            this.k.setVideoFramesPlayed(this.z);
            Long l = (Long) this.h.get(this.j);
            this.k.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.i.get(this.j);
            this.k.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.k.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            this.b.execute(new pu2(this, this.k.build()));
        }
        this.k = null;
        this.j = null;
        this.A = 0;
        this.y = 0;
        this.z = 0;
        this.s = null;
        this.t = null;
        this.u = null;
        this.B = false;
    }

    @Override // defpackage.au3$a
    public void J(i9$a i9_a, String str, boolean z) {
        cv2$b cv2_b = i9_a.d;
        if ((cv2_b == null || !cv2_b.b()) && str.equals(this.j)) {
            F0();
        }
        this.h.remove(str);
        this.i.remove(str);
    }

    public LogSessionId L0() {
        return this.d.getSessionId();
    }

    public final void P0(i9$b i9_b) {
        for (int i = 0; i < i9_b.d(); i++) {
            int iB = i9_b.b(i);
            i9$a i9_aC = i9_b.c(iB);
            if (iB == 0) {
                this.c.b(i9_aC);
            } else {
                au3 au3Var = this.c;
                if (iB == 11) {
                    au3Var.e(i9_aC, this.l);
                } else {
                    au3Var.c(i9_aC);
                }
            }
        }
    }

    public final void Q0(long j) {
        int iM0 = M0(this.a);
        if (iM0 != this.n) {
            this.n = iM0;
            this.b.execute(new su2(this, ju2.a().setNetworkType(iM0).setTimeSinceCreatedMillis(j - this.e).build()));
        }
    }

    public final void R0(long j) {
        wt3 wt3Var = this.o;
        if (wt3Var == null) {
            return;
        }
        uu2$a uu2_aJ0 = J0(wt3Var, this.a, this.w == 4);
        this.b.execute(new tu2(this, lu2.a().setTimeSinceCreatedMillis(j - this.e).setErrorCode(uu2_aJ0.a).setSubErrorCode(uu2_aJ0.b).setException(wt3Var).build()));
        this.B = true;
        this.o = null;
    }

    public final void S0(fu3 fu3Var, i9$b i9_b, long j) {
        if (fu3Var.getPlaybackState() != 2) {
            this.v = false;
        }
        if (fu3Var.i() == null) {
            this.x = false;
        } else if (i9_b.a(10)) {
            this.x = true;
        }
        int iA1 = a1(fu3Var);
        if (this.m != iA1) {
            this.m = iA1;
            this.B = true;
            this.b.execute(new qu2(this, mu2.a().setState(this.m).setTimeSinceCreatedMillis(j - this.e).build()));
        }
    }

    public final void T0(fu3 fu3Var, i9$b i9_b, long j) {
        if (i9_b.a(2)) {
            o25 o25VarK = fu3Var.k();
            boolean zC = o25VarK.c(2);
            boolean zC2 = o25VarK.c(1);
            boolean zC3 = o25VarK.c(3);
            if (zC || zC2 || zC3) {
                if (!zC) {
                    Y0(j, null, 0);
                }
                if (!zC2) {
                    U0(j, null, 0);
                }
                if (!zC3) {
                    W0(j, null, 0);
                }
            }
        }
        if (D0(this.p)) {
            uu2$b uu2_b = this.p;
            zr1 zr1Var = uu2_b.a;
            if (zr1Var.w != -1) {
                Y0(j, zr1Var, uu2_b.b);
                this.p = null;
            }
        }
        if (D0(this.q)) {
            uu2$b uu2_b2 = this.q;
            U0(j, uu2_b2.a, uu2_b2.b);
            this.q = null;
        }
        if (D0(this.r)) {
            uu2$b uu2_b3 = this.r;
            W0(j, uu2_b3.a, uu2_b3.b);
            this.r = null;
        }
    }

    public final void U0(long j, zr1 zr1Var, int i) {
        if (Objects.equals(this.t, zr1Var)) {
            return;
        }
        if (this.t == null && i == 0) {
            i = 1;
        }
        this.t = zr1Var;
        Z0(0, j, zr1Var, i);
    }

    public final void V0(fu3 fu3Var, i9$b i9_b) {
        w31 w31VarH0;
        if (i9_b.a(0)) {
            i9$a i9_aC = i9_b.c(0);
            if (this.k != null) {
                X0(i9_aC.b, i9_aC.d);
            }
        }
        if (i9_b.a(2) && this.k != null && (w31VarH0 = H0(fu3Var.k().a())) != null) {
            nu2.a(f85.h(this.k)).setDrmType(I0(w31VarH0));
        }
        if (i9_b.a(AMapException.CODE_AMAP_NOT_SUPPORT_HTTPS)) {
            this.A++;
        }
    }

    public final void W0(long j, zr1 zr1Var, int i) {
        if (Objects.equals(this.u, zr1Var)) {
            return;
        }
        if (this.u == null && i == 0) {
            i = 1;
        }
        this.u = zr1Var;
        Z0(2, j, zr1Var, i);
    }

    public final void X0(iz4 iz4Var, cv2$b cv2_b) {
        int iB;
        PlaybackMetrics$Builder playbackMetrics$Builder = this.k;
        if (cv2_b == null || (iB = iz4Var.b(cv2_b.a)) == -1) {
            return;
        }
        iz4Var.f(iB, this.g);
        iz4Var.n(this.g.c, this.f);
        playbackMetrics$Builder.setStreamType(N0(this.f.c));
        iz4$c iz4_c = this.f;
        if (iz4_c.m != -9223372036854775807L && !iz4_c.k && !iz4_c.i && !iz4_c.e()) {
            playbackMetrics$Builder.setMediaDurationMillis(this.f.d());
        }
        playbackMetrics$Builder.setPlaybackType(this.f.e() ? 2 : 1);
        this.B = true;
    }

    public final void Y0(long j, zr1 zr1Var, int i) {
        if (Objects.equals(this.s, zr1Var)) {
            return;
        }
        if (this.s == null && i == 0) {
            i = 1;
        }
        this.s = zr1Var;
        Z0(1, j, zr1Var, i);
    }

    public final void Z0(int i, long j, zr1 zr1Var, int i2) {
        TrackChangeEvent$Builder timeSinceCreatedMillis = iu2.a(i).setTimeSinceCreatedMillis(j - this.e);
        if (zr1Var != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(O0(i2));
            String str = zr1Var.n;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = zr1Var.o;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = zr1Var.k;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i3 = zr1Var.j;
            if (i3 != -1) {
                timeSinceCreatedMillis.setBitrate(i3);
            }
            int i4 = zr1Var.v;
            if (i4 != -1) {
                timeSinceCreatedMillis.setWidth(i4);
            }
            int i5 = zr1Var.w;
            if (i5 != -1) {
                timeSinceCreatedMillis.setHeight(i5);
            }
            int i6 = zr1Var.G;
            if (i6 != -1) {
                timeSinceCreatedMillis.setChannelCount(i6);
            }
            int i7 = zr1Var.H;
            if (i7 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i7);
            }
            String str4 = zr1Var.d;
            if (str4 != null) {
                Pair pairK0 = K0(str4);
                timeSinceCreatedMillis.setLanguage((String) pairK0.first);
                Object obj = pairK0.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = zr1Var.z;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.B = true;
        this.b.execute(new ru2(this, timeSinceCreatedMillis.build()));
    }

    public final int a1(fu3 fu3Var) {
        int playbackState = fu3Var.getPlaybackState();
        if (this.v) {
            return 5;
        }
        if (this.x) {
            return 13;
        }
        if (playbackState == 4) {
            return 11;
        }
        if (playbackState == 2) {
            int i = this.m;
            if (i == 0 || i == 2 || i == 12) {
                return 2;
            }
            if (fu3Var.z()) {
                return fu3Var.r() != 0 ? 10 : 6;
            }
            return 7;
        }
        if (playbackState == 3) {
            if (fu3Var.z()) {
                return fu3Var.r() != 0 ? 9 : 3;
            }
            return 4;
        }
        if (playbackState != 1 || this.m == 0) {
            return this.m;
        }
        return 12;
    }

    @Override // defpackage.i9
    public void g0(i9$a i9_a, int i, long j, long j2) {
        cv2$b cv2_b = i9_a.d;
        if (cv2_b != null) {
            String strD = this.c.d(i9_a.b, (cv2$b) fw3.n(cv2_b));
            Long l = (Long) this.i.get(strD);
            Long l2 = (Long) this.h.get(strD);
            this.i.put(strD, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            this.h.put(strD, Long.valueOf((l2 != null ? l2.longValue() : 0L) + ((long) i)));
        }
    }

    @Override // defpackage.i9
    public void h(i9$a i9_a, fu3$e fu3_e, fu3$e fu3_e2, int i) {
        if (i == 1) {
            this.v = true;
        }
        this.l = i;
    }

    @Override // defpackage.i9
    public void h0(i9$a i9_a, gu2 gu2Var) {
        if (i9_a.d == null) {
            return;
        }
        uu2$b uu2_b = new uu2$b((zr1) fw3.n(gu2Var.c), gu2Var.d, this.c.d(i9_a.b, (cv2$b) fw3.n(i9_a.d)));
        int i = gu2Var.b;
        if (i != 0) {
            if (i == 1) {
                this.q = uu2_b;
                return;
            } else if (i != 2) {
                if (i != 3) {
                    return;
                }
                this.r = uu2_b;
                return;
            }
        }
        this.p = uu2_b;
    }

    @Override // defpackage.i9
    public void j(i9$a i9_a, om2 om2Var, gu2 gu2Var, IOException iOException, boolean z) {
        this.w = gu2Var.a;
    }

    @Override // defpackage.au3$a
    public void r(i9$a i9_a, String str) {
        cv2$b cv2_b = i9_a.d;
        if (cv2_b == null || !cv2_b.b()) {
            F0();
            this.j = str;
            this.k = ku2.a().setPlayerName("AndroidXMedia3").setPlayerVersion("1.9.3");
            X0(i9_a.b, i9_a.d);
        }
    }

    @Override // defpackage.i9
    public void t(i9$a i9_a, ha5 ha5Var) {
        uu2$b uu2_b = this.p;
        if (uu2_b != null) {
            zr1 zr1Var = uu2_b.a;
            if (zr1Var.w == -1) {
                this.p = new uu2$b(zr1Var.b().D0(ha5Var.a).h0(ha5Var.b).P(), uu2_b.b, uu2_b.c);
            }
        }
    }

    @Override // defpackage.i9
    public void w0(i9$a i9_a, wt3 wt3Var) {
        this.o = wt3Var;
    }

    @Override // defpackage.i9
    public void x0(fu3 fu3Var, i9$b i9_b) {
        if (i9_b.d() == 0) {
            return;
        }
        P0(i9_b);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        V0(fu3Var, i9_b);
        R0(jElapsedRealtime);
        T0(fu3Var, i9_b, jElapsedRealtime);
        Q0(jElapsedRealtime);
        S0(fu3Var, i9_b, jElapsedRealtime);
        if (i9_b.a(1028)) {
            this.c.f(i9_b.c(1028));
        }
    }

    @Override // defpackage.au3$a
    public void G(i9$a i9_a, String str) {
    }

    @Override // defpackage.au3$a
    public void z(i9$a i9_a, String str, String str2) {
    }
}
