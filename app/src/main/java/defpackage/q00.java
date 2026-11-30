package defpackage;

import android.hardware.camera2.CameraCharacteristics$Key;
import android.util.Pair;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class q00 {
    public s00 a;
    public List b;

    public q00(s00 s00Var) {
        this.a = s00Var;
    }

    public static q00 a(v40 v40Var) {
        w40 w40VarB = ((w40) v40Var).b();
        hw3.b(w40VarB instanceof s00, "CameraInfo doesn't contain Camera2 implementation.");
        q00 q00VarA = ((s00) w40VarB).a();
        if (v40Var instanceof k3) {
            ((k3) v40Var).z();
        }
        return q00VarA;
    }

    public Object b(CameraCharacteristics$Key cameraCharacteristics$Key) {
        List<Pair> list = this.b;
        if (list != null) {
            for (Pair pair : list) {
                if (((CameraCharacteristics$Key) pair.first).equals(cameraCharacteristics$Key)) {
                    return pair.second;
                }
            }
        }
        return this.a.y().a(cameraCharacteristics$Key);
    }

    public String c() {
        return this.a.g();
    }
}
