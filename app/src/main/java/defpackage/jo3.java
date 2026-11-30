package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class jo3 extends io3 {
    public jo3(int i, Surface surface) {
        this(new OutputConfiguration(i, surface));
    }

    public static jo3 i(OutputConfiguration outputConfiguration) {
        return new jo3(outputConfiguration);
    }

    @Override // defpackage.ko3, defpackage.fo3$a
    public void a(long j) {
        if (j == -1) {
            return;
        }
        ((OutputConfiguration) g()).setStreamUseCase(j);
    }

    @Override // defpackage.ho3, defpackage.fo3$a
    public /* bridge */ /* synthetic */ void b(Surface surface) {
        super.b(surface);
    }

    @Override // defpackage.io3, defpackage.fo3$a
    public void c(long j) {
        ((OutputConfiguration) g()).setDynamicRangeProfile(j);
    }

    @Override // defpackage.io3, defpackage.fo3$a
    public /* bridge */ /* synthetic */ void d(String str) {
        super.d(str);
    }

    @Override // defpackage.ho3, defpackage.fo3$a
    public /* bridge */ /* synthetic */ void e() {
        super.e();
    }

    @Override // defpackage.ko3
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // defpackage.ko3, defpackage.fo3$a
    public void f(int i) {
        ((OutputConfiguration) g()).setMirrorMode(i);
    }

    @Override // defpackage.io3, defpackage.ho3, defpackage.go3, defpackage.fo3$a
    public Object g() {
        hw3.a(this.a instanceof OutputConfiguration);
        return this.a;
    }

    @Override // defpackage.go3, defpackage.fo3$a
    public /* bridge */ /* synthetic */ Surface getSurface() {
        return super.getSurface();
    }

    @Override // defpackage.ko3
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public jo3(Object obj) {
        super(obj);
    }
}
