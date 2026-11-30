package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class io3 extends ho3 {
    public io3(int i, Surface surface) {
        this(new io3$a(new OutputConfiguration(i, surface)));
    }

    public static io3 h(OutputConfiguration outputConfiguration) {
        return new io3(new io3$a(outputConfiguration));
    }

    @Override // defpackage.fo3$a
    public void c(long j) {
        ((io3$a) this.a).b = j;
    }

    @Override // defpackage.fo3$a
    public void d(String str) {
        ((OutputConfiguration) g()).setPhysicalCameraId(str);
    }

    @Override // defpackage.ho3, defpackage.go3, defpackage.fo3$a
    public Object g() {
        hw3.a(this.a instanceof io3$a);
        return ((io3$a) this.a).a;
    }

    public io3(Object obj) {
        super(obj);
    }
}
