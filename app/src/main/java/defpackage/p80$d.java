package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class p80$d extends lu4$c {
    public final /* synthetic */ p80 a;

    public p80$d(p80 p80Var) {
        this.a = p80Var;
    }

    @Override // defpackage.lu4$c
    public void t(lu4 lu4Var) {
        synchronized (this.a.a) {
            try {
                switch (this.a.j) {
                    case UNINITIALIZED:
                    case INITIALIZED:
                    case GET_SURFACE:
                    case OPENED:
                        throw new IllegalStateException("onConfigureFailed() should not be possible in state: " + this.a.j);
                    case RELEASED:
                        wn2.a("CaptureSession", "ConfigureFailed callback after change to RELEASED state");
                        break;
                    case RELEASING:
                    case CLOSED:
                    case OPENING:
                        this.a.s();
                        break;
                }
                wn2.c("CaptureSession", "CameraCaptureSession.onConfigureFailed() " + this.a.j);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.lu4$c
    public void u(lu4 lu4Var) {
        synchronized (this.a.a) {
            try {
                switch (this.a.j) {
                    case UNINITIALIZED:
                    case RELEASED:
                    case INITIALIZED:
                    case GET_SURFACE:
                    case OPENED:
                        throw new IllegalStateException("onConfigured() should not be possible in state: " + this.a.j);
                    case RELEASING:
                        lu4Var.close();
                        break;
                    case CLOSED:
                        this.a.e = lu4Var;
                        break;
                    case OPENING:
                        p80.o(this.a, p80$c.OPENED);
                        this.a.e = lu4Var;
                        wn2.a("CaptureSession", "Attempting to send capture request onConfigured");
                        p80 p80Var = this.a;
                        p80Var.y(p80Var.f);
                        this.a.x();
                        break;
                }
                wn2.a("CaptureSession", "CameraCaptureSession.onConfigured() mState=" + this.a.j);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.lu4$c
    public void v(lu4 lu4Var) {
        synchronized (this.a.a) {
            try {
                if (this.a.j.ordinal() == 0) {
                    throw new IllegalStateException("onReady() should not be possible in state: " + this.a.j);
                }
                wn2.a("CaptureSession", "CameraCaptureSession.onReady() " + this.a.j);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.lu4$c
    public void w(lu4 lu4Var) {
        synchronized (this.a.a) {
            try {
                if (this.a.j == p80$c.UNINITIALIZED) {
                    throw new IllegalStateException("onSessionFinished() should not be possible in state: " + this.a.j);
                }
                wn2.a("CaptureSession", "onSessionFinished()");
                this.a.s();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
