package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class nx3$b {
    public wj4 a;
    public nx3 b;
    public final /* synthetic */ nx3 c;

    public nx3$b(nx3 nx3Var, nx3 nx3Var2) {
        this.c = nx3Var;
        this.b = nx3Var2;
    }

    public boolean a(wj4 wj4Var, float f) {
        boolean z = true;
        if (!this.a.a) {
            for (int i = 0; i < 9; i++) {
                float f2 = wj4Var.i[i];
                if (f2 != BitmapDescriptorFactory.HUE_RED) {
                    float f3 = f2 * f;
                    if (Math.abs(f3) < 1.0E-4f) {
                        f3 = 0.0f;
                    }
                    this.a.i[i] = f3;
                } else {
                    this.a.i[i] = 0.0f;
                }
            }
            return true;
        }
        for (int i2 = 0; i2 < 9; i2++) {
            float[] fArr = this.a.i;
            float f4 = fArr[i2] + (wj4Var.i[i2] * f);
            fArr[i2] = f4;
            if (Math.abs(f4) < 1.0E-4f) {
                this.a.i[i2] = 0.0f;
            } else {
                z = false;
            }
        }
        if (z) {
            nx3.E(this.c, this.a);
        }
        return false;
    }

    public void b(wj4 wj4Var) {
        this.a = wj4Var;
    }

    public final boolean c() {
        for (int i = 8; i >= 0; i--) {
            float f = this.a.i[i];
            if (f > BitmapDescriptorFactory.HUE_RED) {
                return false;
            }
            if (f < BitmapDescriptorFactory.HUE_RED) {
                return true;
            }
        }
        return false;
    }

    public final boolean d(wj4 wj4Var) {
        for (int i = 8; i >= 0; i--) {
            float f = wj4Var.i[i];
            float f2 = this.a.i[i];
            if (f2 != f) {
                if (f2 < f) {
                    return true;
                }
            }
        }
        return false;
    }

    public void e() {
        Arrays.fill(this.a.i, BitmapDescriptorFactory.HUE_RED);
    }

    public String toString() {
        String str = "[ ";
        if (this.a != null) {
            for (int i = 0; i < 9; i++) {
                str = str + this.a.i[i] + " ";
            }
        }
        return str + "] " + this.a;
    }
}
