package defpackage;

import android.graphics.Color;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hp3$e {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;
    public int g;
    public int h;
    public float[] i;

    public hp3$e(int i, int i2) {
        this.a = Color.red(i);
        this.b = Color.green(i);
        this.c = Color.blue(i);
        this.d = i;
        this.e = i2;
    }

    public final void a() {
        if (this.f) {
            return;
        }
        int iF = vf0.f(-1, this.d, 4.5f);
        int iF2 = vf0.f(-1, this.d, 3.0f);
        if (iF != -1 && iF2 != -1) {
            this.h = vf0.o(-1, iF);
            this.g = vf0.o(-1, iF2);
            this.f = true;
            return;
        }
        int iF3 = vf0.f(-16777216, this.d, 4.5f);
        int iF4 = vf0.f(-16777216, this.d, 3.0f);
        if (iF3 == -1 || iF4 == -1) {
            this.h = iF != -1 ? vf0.o(-1, iF) : vf0.o(-16777216, iF3);
            this.g = iF2 != -1 ? vf0.o(-1, iF2) : vf0.o(-16777216, iF4);
            this.f = true;
        } else {
            this.h = vf0.o(-16777216, iF3);
            this.g = vf0.o(-16777216, iF4);
            this.f = true;
        }
    }

    public int b() {
        a();
        return this.h;
    }

    public float[] c() {
        float[] fArr = this.i;
        if (fArr == null) {
            fArr = new float[3];
            this.i = fArr;
        }
        vf0.a(this.a, this.b, this.c, fArr);
        return this.i;
    }

    public int d() {
        return this.e;
    }

    public int e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hp3$e.class == obj.getClass()) {
            hp3$e hp3_e = (hp3$e) obj;
            if (this.e == hp3_e.e && this.d == hp3_e.d) {
                return true;
            }
        }
        return false;
    }

    public int f() {
        a();
        return this.g;
    }

    public int hashCode() {
        return (this.d * 31) + this.e;
    }

    public String toString() {
        return hp3$e.class.getSimpleName() + " [RGB: #" + Integer.toHexString(e()) + "] [HSL: " + Arrays.toString(c()) + "] [Population: " + this.e + "] [Title Text: #" + Integer.toHexString(f()) + "] [Body Text: #" + Integer.toHexString(b()) + ']';
    }
}
