package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ew4 {
    public static final ew4 e;
    public static final ew4 f;
    public static final ew4 g;
    public static final ew4 h;
    public static final ew4 i;
    public static final ew4 j;
    public final float[] a;
    public final float[] b;
    public final float[] c = new float[3];
    public boolean d = true;

    static {
        ew4 ew4Var = new ew4();
        e = ew4Var;
        m(ew4Var);
        p(ew4Var);
        ew4 ew4Var2 = new ew4();
        f = ew4Var2;
        o(ew4Var2);
        p(ew4Var2);
        ew4 ew4Var3 = new ew4();
        g = ew4Var3;
        l(ew4Var3);
        p(ew4Var3);
        ew4 ew4Var4 = new ew4();
        h = ew4Var4;
        m(ew4Var4);
        n(ew4Var4);
        ew4 ew4Var5 = new ew4();
        i = ew4Var5;
        o(ew4Var5);
        n(ew4Var5);
        ew4 ew4Var6 = new ew4();
        j = ew4Var6;
        l(ew4Var6);
        n(ew4Var6);
    }

    public ew4() {
        float[] fArr = new float[3];
        this.a = fArr;
        float[] fArr2 = new float[3];
        this.b = fArr2;
        r(fArr);
        r(fArr2);
        q();
    }

    public static void l(ew4 ew4Var) {
        float[] fArr = ew4Var.b;
        fArr[1] = 0.26f;
        fArr[2] = 0.45f;
    }

    public static void m(ew4 ew4Var) {
        float[] fArr = ew4Var.b;
        fArr[0] = 0.55f;
        fArr[1] = 0.74f;
    }

    public static void n(ew4 ew4Var) {
        float[] fArr = ew4Var.a;
        fArr[1] = 0.3f;
        fArr[2] = 0.4f;
    }

    public static void o(ew4 ew4Var) {
        float[] fArr = ew4Var.b;
        fArr[0] = 0.3f;
        fArr[1] = 0.5f;
        fArr[2] = 0.7f;
    }

    public static void p(ew4 ew4Var) {
        float[] fArr = ew4Var.a;
        fArr[0] = 0.35f;
        fArr[1] = 1.0f;
    }

    public static void r(float[] fArr) {
        fArr[0] = 0.0f;
        fArr[1] = 0.5f;
        fArr[2] = 1.0f;
    }

    public float a() {
        return this.c[1];
    }

    public float b() {
        return this.b[2];
    }

    public float c() {
        return this.a[2];
    }

    public float d() {
        return this.b[0];
    }

    public float e() {
        return this.a[0];
    }

    public float f() {
        return this.c[2];
    }

    public float g() {
        return this.c[0];
    }

    public float h() {
        return this.b[1];
    }

    public float i() {
        return this.a[1];
    }

    public boolean j() {
        return this.d;
    }

    public void k() {
        int length = this.c.length;
        float f2 = 0.0f;
        for (int i2 = 0; i2 < length; i2++) {
            float f3 = this.c[i2];
            if (f3 > BitmapDescriptorFactory.HUE_RED) {
                f2 += f3;
            }
        }
        if (f2 != BitmapDescriptorFactory.HUE_RED) {
            int length2 = this.c.length;
            for (int i3 = 0; i3 < length2; i3++) {
                float[] fArr = this.c;
                float f4 = fArr[i3];
                if (f4 > BitmapDescriptorFactory.HUE_RED) {
                    fArr[i3] = f4 / f2;
                }
            }
        }
    }

    public final void q() {
        float[] fArr = this.c;
        fArr[0] = 0.24f;
        fArr[1] = 0.52f;
        fArr[2] = 0.24f;
    }
}
