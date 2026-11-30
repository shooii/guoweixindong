package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraDevice$StateCallback;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CameraManager$AvailabilityCallback;
import android.os.Handler;
import android.util.ArrayMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d50 {
    public final d50$a a;
    public final Map b = new ArrayMap(4);

    public d50(d50$a d50_a) {
        this.a = d50_a;
    }

    public static d50 a(Context context) {
        return b(context, uq2.a());
    }

    public static d50 b(Context context, Handler handler) {
        return new d50(d50$a.h(context, handler));
    }

    public r30 c(String str) {
        r30 r30VarK;
        synchronized (this.b) {
            r30VarK = (r30) this.b.get(str);
            if (r30VarK == null) {
                try {
                    r30VarK = r30.k(this.a.c(str), str);
                    this.b.put(str, r30VarK);
                } catch (AssertionError e) {
                    throw new s20(s20.CAMERA_CHARACTERISTICS_CREATION_ERROR, e.getMessage(), e);
                }
            }
        }
        return r30VarK;
    }

    public String[] d() {
        return this.a.f();
    }

    public Set e() {
        return this.a.d();
    }

    public void f(String str, Executor executor, CameraDevice$StateCallback cameraDevice$StateCallback) {
        this.a.e(str, executor, cameraDevice$StateCallback);
    }

    public void g(Executor executor, CameraManager$AvailabilityCallback cameraManager$AvailabilityCallback) {
        this.a.b(executor, cameraManager$AvailabilityCallback);
    }

    public void h(CameraManager$AvailabilityCallback cameraManager$AvailabilityCallback) {
        this.a.g(cameraManager$AvailabilityCallback);
    }

    public CameraManager i() {
        return this.a.a();
    }
}
