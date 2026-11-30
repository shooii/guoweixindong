package defpackage;

import android.hardware.camera2.CameraManager$AvailabilityCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class l00$e extends CameraManager$AvailabilityCallback implements h60$c {
    public final String a;
    public boolean b = true;
    public final /* synthetic */ l00 c;

    public l00$e(l00 l00Var, String str) {
        this.c = l00Var;
        this.a = str;
    }

    @Override // defpackage.h60$c
    public void a() {
        if (this.c.e == l00$i.PENDING_OPEN || this.c.e == l00$i.OPENING_WITH_ERROR) {
            this.c.L0(false);
        }
    }

    public boolean b() {
        return this.b;
    }

    @Override // android.hardware.camera2.CameraManager$AvailabilityCallback
    public void onCameraAvailable(String str) {
        if (this.a.equals(str)) {
            this.b = true;
            if (this.c.e == l00$i.PENDING_OPEN || this.c.e == l00$i.OPENING_WITH_ERROR) {
                this.c.L0(false);
            }
        }
    }

    @Override // android.hardware.camera2.CameraManager$AvailabilityCallback
    public void onCameraUnavailable(String str) {
        if (this.a.equals(str)) {
            this.b = false;
        }
    }
}
