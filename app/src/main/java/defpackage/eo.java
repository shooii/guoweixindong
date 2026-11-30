package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class eo implements fu3 {
    public final iz4$c b = new iz4$c();

    @Override // defpackage.fu3
    public final long D() {
        iz4 iz4VarS = s();
        if (iz4VarS.q()) {
            return -9223372036854775807L;
        }
        return iz4VarS.n(N(), this.b).d();
    }

    @Override // defpackage.fu3
    public final boolean H() {
        return Z() != -1;
    }

    @Override // defpackage.fu3
    public final boolean M() {
        iz4 iz4VarS = s();
        return !iz4VarS.q() && iz4VarS.n(N(), this.b).h;
    }

    @Override // defpackage.fu3
    public final void S() {
        h0(J(), 12);
    }

    @Override // defpackage.fu3
    public final void T() {
        h0(-W(), 11);
    }

    @Override // defpackage.fu3
    public final boolean X() {
        iz4 iz4VarS = s();
        return !iz4VarS.q() && iz4VarS.n(N(), this.b).e();
    }

    public final int Y() {
        iz4 iz4VarS = s();
        if (iz4VarS.q()) {
            return -1;
        }
        return iz4VarS.e(N(), a0(), Q());
    }

    public final int Z() {
        iz4 iz4VarS = s();
        if (iz4VarS.q()) {
            return -1;
        }
        return iz4VarS.l(N(), a0(), Q());
    }

    public final int a0() {
        int repeatMode = getRepeatMode();
        if (repeatMode == 1) {
            return 0;
        }
        return repeatMode;
    }

    public final void b0(int i) {
        d0(-1, -9223372036854775807L, i, false);
    }

    public final void c0(int i) {
        d0(N(), -9223372036854775807L, i, true);
    }

    public abstract void d0(int i, long j, int i2, boolean z);

    @Override // defpackage.fu3
    public final void e() {
        f0(N(), 4);
    }

    public final void e0(long j, int i) {
        d0(N(), j, i, false);
    }

    public final void f0(int i, int i2) {
        d0(i, -9223372036854775807L, i2, false);
    }

    public final void g0(int i) {
        int iY = Y();
        if (iY == -1) {
            b0(i);
        } else if (iY == N()) {
            c0(i);
        } else {
            f0(iY, i);
        }
    }

    @Override // defpackage.fu3
    public final void h() {
        if (s().q() || a()) {
            b0(7);
            return;
        }
        boolean zH = H();
        if (X() && !M()) {
            if (zH) {
                i0(7);
                return;
            } else {
                b0(7);
                return;
            }
        }
        if (!zH || V() > B()) {
            e0(0L, 7);
        } else {
            i0(7);
        }
    }

    public final void h0(long j, int i) {
        long jV = V() + j;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            jV = Math.min(jV, duration);
        }
        e0(Math.max(jV, 0L), i);
    }

    public final void i0(int i) {
        int iZ = Z();
        if (iZ == -1) {
            b0(i);
        } else if (iZ == N()) {
            c0(i);
        } else {
            f0(iZ, i);
        }
    }

    @Override // defpackage.fu3
    public final boolean isPlaying() {
        return getPlaybackState() == 3 && z() && r() == 0;
    }

    @Override // defpackage.fu3
    public final boolean m() {
        return Y() != -1;
    }

    @Override // defpackage.fu3
    public final boolean p(int i) {
        return y().b(i);
    }

    @Override // defpackage.fu3
    public final void pause() {
        j(false);
    }

    @Override // defpackage.fu3
    public final void play() {
        j(true);
    }

    @Override // defpackage.fu3
    public final boolean q() {
        iz4 iz4VarS = s();
        return !iz4VarS.q() && iz4VarS.n(N(), this.b).i;
    }

    @Override // defpackage.fu3
    public final void seekTo(long j) {
        e0(j, 5);
    }

    @Override // defpackage.fu3
    public final void v() {
        if (s().q() || a()) {
            b0(9);
            return;
        }
        if (m()) {
            g0(9);
        } else if (X() && q()) {
            f0(N(), 9);
        } else {
            b0(9);
        }
    }

    @Override // defpackage.fu3
    public final void x(int i, long j) {
        d0(i, j, 10, false);
    }
}
