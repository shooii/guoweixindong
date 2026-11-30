package defpackage;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraDevice$StateCallback;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class l00$j extends CameraDevice$StateCallback {
    public final Executor a;
    public final ScheduledExecutorService b;
    public l00$j$b c;
    public ScheduledFuture d;
    public final l00$j$a e;
    public final /* synthetic */ l00 f;

    public l00$j(l00 l00Var, Executor executor, ScheduledExecutorService scheduledExecutorService, long j) {
        this.f = l00Var;
        this.a = executor;
        this.b = scheduledExecutorService;
        this.e = new l00$j$a(this, j);
    }

    public boolean a() {
        if (this.d == null) {
            return false;
        }
        this.f.Z("Cancelling scheduled re-open: " + this.c);
        this.c.b();
        this.c = null;
        this.d.cancel(false);
        this.d = null;
        return true;
    }

    public final void b(CameraDevice cameraDevice, int i) {
        hw3.j(this.f.e == l00$i.OPENING || this.f.e == l00$i.OPENED || this.f.e == l00$i.CONFIGURED || this.f.e == l00$i.REOPENING || this.f.e == l00$i.REOPENING_QUIRK, "Attempt to handle open error from non open state: " + this.f.e);
        if (i == 1 || i == 2 || i == 4) {
            wn2.a("Camera2CameraImpl", String.format("Attempt to reopen camera[%s] after error[%s]", cameraDevice.getId(), l00.f0(i)));
            c(i);
            return;
        }
        wn2.c("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ": " + l00.f0(i) + " closing camera.");
        this.f.D0(l00$i.CLOSING, d60$b.a(i == 3 ? 5 : 6));
        this.f.U(false);
    }

    public final void c(int i) {
        int i2 = 1;
        hw3.j(this.f.l != 0, "Can only reopen camera device after error if the camera device is actually in an error state.");
        if (i == 1) {
            i2 = 2;
        } else if (i != 2) {
            i2 = 3;
        }
        this.f.D0(l00$i.REOPENING, d60$b.a(i2));
        this.f.U(false);
    }

    public void d() {
        this.e.e();
    }

    public void e() {
        hw3.i(this.c == null);
        hw3.i(this.d == null);
        if (!this.e.a()) {
            wn2.c("Camera2CameraImpl", "Camera reopening attempted for " + this.e.d() + "ms without success.");
            this.f.E0(l00$i.PENDING_OPEN, null, false);
            return;
        }
        this.c = new l00$j$b(this, this.a);
        this.f.Z("Attempting camera re-open in " + this.e.c() + "ms: " + this.c + " activeResuming = " + this.f.I);
        this.d = this.b.schedule(this.c, (long) this.e.c(), TimeUnit.MILLISECONDS);
    }

    public boolean f() {
        l00 l00Var = this.f;
        if (!l00Var.I) {
            return false;
        }
        int i = l00Var.l;
        return i == 1 || i == 2;
    }

    @Override // android.hardware.camera2.CameraDevice$StateCallback
    public void onClosed(CameraDevice cameraDevice) {
        this.f.Z("CameraDevice.onClosed()");
        hw3.j(this.f.k == null, "Unexpected onClose callback on camera device: " + cameraDevice);
        int iOrdinal = this.f.e.ordinal();
        if (iOrdinal == 1 || iOrdinal == 5) {
            hw3.i(this.f.n0());
            l00.O(this.f);
            return;
        }
        if (iOrdinal != 6 && iOrdinal != 7) {
            ik5.a("Camera closed while in state: ", this.f.e);
            return;
        }
        l00 l00Var = this.f;
        if (l00Var.l == 0) {
            l00Var.L0(false);
            return;
        }
        l00Var.Z("Camera closed due to error: " + l00.f0(this.f.l));
        e();
    }

    @Override // android.hardware.camera2.CameraDevice$StateCallback
    public void onDisconnected(CameraDevice cameraDevice) {
        this.f.Z("CameraDevice.onDisconnected()");
        onError(cameraDevice, 1);
    }

    @Override // android.hardware.camera2.CameraDevice$StateCallback
    public void onError(CameraDevice cameraDevice, int i) {
        l00 l00Var = this.f;
        l00Var.k = cameraDevice;
        l00Var.l = i;
        l00.P(l00Var).b();
        int iOrdinal = this.f.e.ordinal();
        if (iOrdinal != 1) {
            switch (iOrdinal) {
                case 5:
                    break;
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    wn2.a("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will attempt recovering from error.", cameraDevice.getId(), l00.f0(i), this.f.e.name()));
                    b(cameraDevice, i);
                    break;
                default:
                    ik5.a("onError() should not be possible from state: ", this.f.e);
                    break;
            }
            return;
        }
        wn2.c("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will finish closing camera.", cameraDevice.getId(), l00.f0(i), this.f.e.name()));
        this.f.U(false);
    }

    @Override // android.hardware.camera2.CameraDevice$StateCallback
    public void onOpened(CameraDevice cameraDevice) {
        this.f.Z("CameraDevice.onOpened()");
        l00 l00Var = this.f;
        l00Var.k = cameraDevice;
        l00Var.l = 0;
        d();
        int iOrdinal = this.f.e.ordinal();
        if (iOrdinal == 1 || iOrdinal == 5) {
            hw3.i(this.f.n0());
            this.f.k.close();
            this.f.k = null;
        } else {
            if (iOrdinal != 6 && iOrdinal != 7 && iOrdinal != 8) {
                ik5.a("onOpened() should not be possible from state: ", this.f.e);
                return;
            }
            this.f.C0(l00$i.OPENED);
            h60 h60Var = this.f.v;
            String id = cameraDevice.getId();
            l00 l00Var2 = this.f;
            if (h60Var.j(id, l00Var2.u.d(l00Var2.k.getId()))) {
                this.f.u0();
            }
        }
    }
}
