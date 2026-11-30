package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class md implements qd$a {
    public static float l = 0.001f;
    public final qd b;
    public final iv c;
    public int a = 0;
    public int d = 8;
    public wj4 e = null;
    public int[] f = new int[8];
    public int[] g = new int[8];
    public float[] h = new float[8];
    public int i = -1;
    public int j = -1;
    public boolean k = false;

    public md(qd qdVar, iv ivVar) {
        this.b = qdVar;
        this.c = ivVar;
    }

    @Override // defpackage.qd$a
    public boolean a(wj4 wj4Var) {
        int i = this.i;
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i != -1 && i2 < this.a; i2++) {
            if (this.f[i] == wj4Var.c) {
                return true;
            }
            i = this.g[i];
        }
        return false;
    }

    @Override // defpackage.qd$a
    public wj4 b(int i) {
        int i2 = this.i;
        for (int i3 = 0; i2 != -1 && i3 < this.a; i3++) {
            if (i3 == i) {
                return this.c.d[this.f[i2]];
            }
            i2 = this.g[i2];
        }
        return null;
    }

    @Override // defpackage.qd$a
    public void c() {
        int i = this.i;
        for (int i2 = 0; i != -1 && i2 < this.a; i2++) {
            float[] fArr = this.h;
            fArr[i] = fArr[i] * (-1.0f);
            i = this.g[i];
        }
    }

    @Override // defpackage.qd$a
    public final void clear() {
        int i = this.i;
        for (int i2 = 0; i != -1 && i2 < this.a; i2++) {
            wj4 wj4Var = this.c.d[this.f[i]];
            if (wj4Var != null) {
                wj4Var.d(this.b);
            }
            i = this.g[i];
        }
        this.i = -1;
        this.j = -1;
        this.k = false;
        this.a = 0;
    }

    @Override // defpackage.qd$a
    public float d(qd qdVar, boolean z) {
        float fE = e(qdVar.a);
        i(qdVar.a, z);
        qd$a qd_a = qdVar.e;
        int iF = qd_a.f();
        for (int i = 0; i < iF; i++) {
            wj4 wj4VarB = qd_a.b(i);
            g(wj4VarB, qd_a.e(wj4VarB) * fE, z);
        }
        return fE;
    }

    @Override // defpackage.qd$a
    public final float e(wj4 wj4Var) {
        int i = this.i;
        for (int i2 = 0; i != -1 && i2 < this.a; i2++) {
            if (this.f[i] == wj4Var.c) {
                return this.h[i];
            }
            i = this.g[i];
        }
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // defpackage.qd$a
    public int f() {
        return this.a;
    }

    @Override // defpackage.qd$a
    public void g(wj4 wj4Var, float f, boolean z) {
        int[] iArr;
        float f2 = l;
        if (f <= (-f2) || f >= f2) {
            int i = this.i;
            if (i == -1) {
                this.i = 0;
                this.h[0] = f;
                this.f[0] = wj4Var.c;
                this.g[0] = -1;
                wj4Var.m++;
                wj4Var.a(this.b);
                this.a++;
                if (this.k) {
                    return;
                }
                int i2 = this.j + 1;
                this.j = i2;
                int[] iArr2 = this.f;
                if (i2 >= iArr2.length) {
                    this.k = true;
                    this.j = iArr2.length - 1;
                    return;
                }
                return;
            }
            int i3 = -1;
            for (int i4 = 0; i != -1 && i4 < this.a; i4++) {
                int i5 = this.f[i];
                int i6 = wj4Var.c;
                if (i5 == i6) {
                    float[] fArr = this.h;
                    float f3 = fArr[i] + f;
                    float f4 = l;
                    if (f3 > (-f4) && f3 < f4) {
                        f3 = 0.0f;
                    }
                    fArr[i] = f3;
                    if (f3 == BitmapDescriptorFactory.HUE_RED) {
                        int i7 = this.i;
                        int[] iArr3 = this.g;
                        if (i == i7) {
                            this.i = iArr3[i];
                        } else {
                            iArr3[i3] = iArr3[i];
                        }
                        if (z) {
                            wj4Var.d(this.b);
                        }
                        if (this.k) {
                            this.j = i;
                        }
                        wj4Var.m--;
                        this.a--;
                        return;
                    }
                    return;
                }
                if (i5 < i6) {
                    i3 = i;
                }
                i = this.g[i];
            }
            int length = this.j;
            int i8 = length + 1;
            if (this.k) {
                int[] iArr4 = this.f;
                if (iArr4[length] != -1) {
                    length = iArr4.length;
                }
            } else {
                length = i8;
            }
            int[] iArr5 = this.f;
            if (length < iArr5.length || this.a >= iArr5.length) {
                iArr = iArr5;
                break;
            }
            int i9 = 0;
            while (true) {
                iArr = this.f;
                if (i9 >= iArr.length) {
                    iArr5 = iArr;
                    iArr = iArr5;
                    break;
                } else {
                    if (iArr[i9] == -1) {
                        length = i9;
                        break;
                    }
                    i9++;
                }
            }
            if (length >= iArr.length) {
                length = iArr.length;
                int i10 = this.d * 2;
                this.d = i10;
                this.k = false;
                this.j = length - 1;
                this.h = Arrays.copyOf(this.h, i10);
                this.f = Arrays.copyOf(this.f, this.d);
                this.g = Arrays.copyOf(this.g, this.d);
            }
            this.f[length] = wj4Var.c;
            this.h[length] = f;
            int[] iArr6 = this.g;
            if (i3 != -1) {
                iArr6[length] = iArr6[i3];
                iArr6[i3] = length;
            } else {
                iArr6[length] = this.i;
                this.i = length;
            }
            wj4Var.m++;
            wj4Var.a(this.b);
            this.a++;
            if (!this.k) {
                this.j++;
            }
            int i11 = this.j;
            int[] iArr7 = this.f;
            if (i11 >= iArr7.length) {
                this.k = true;
                this.j = iArr7.length - 1;
            }
        }
    }

    @Override // defpackage.qd$a
    public float h(int i) {
        int i2 = this.i;
        for (int i3 = 0; i2 != -1 && i3 < this.a; i3++) {
            if (i3 == i) {
                return this.h[i2];
            }
            i2 = this.g[i2];
        }
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // defpackage.qd$a
    public final float i(wj4 wj4Var, boolean z) {
        if (this.e == wj4Var) {
            this.e = null;
        }
        int i = this.i;
        if (i == -1) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.a) {
            if (this.f[i] == wj4Var.c) {
                int i4 = this.i;
                int[] iArr = this.g;
                if (i == i4) {
                    this.i = iArr[i];
                } else {
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    wj4Var.d(this.b);
                }
                wj4Var.m--;
                this.a--;
                this.f[i] = -1;
                if (this.k) {
                    this.j = i;
                }
                return this.h[i];
            }
            i2++;
            i3 = i;
            i = this.g[i];
        }
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // defpackage.qd$a
    public void j(float f) {
        int i = this.i;
        for (int i2 = 0; i != -1 && i2 < this.a; i2++) {
            float[] fArr = this.h;
            fArr[i] = fArr[i] / f;
            i = this.g[i];
        }
    }

    @Override // defpackage.qd$a
    public final void k(wj4 wj4Var, float f) {
        int[] iArr;
        if (f == BitmapDescriptorFactory.HUE_RED) {
            i(wj4Var, true);
            return;
        }
        int i = this.i;
        if (i == -1) {
            this.i = 0;
            this.h[0] = f;
            this.f[0] = wj4Var.c;
            this.g[0] = -1;
            wj4Var.m++;
            wj4Var.a(this.b);
            this.a++;
            if (this.k) {
                return;
            }
            int i2 = this.j + 1;
            this.j = i2;
            int[] iArr2 = this.f;
            if (i2 >= iArr2.length) {
                this.k = true;
                this.j = iArr2.length - 1;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.a; i4++) {
            int i5 = this.f[i];
            int i6 = wj4Var.c;
            if (i5 == i6) {
                this.h[i] = f;
                return;
            }
            if (i5 < i6) {
                i3 = i;
            }
            i = this.g[i];
        }
        int length = this.j;
        int i7 = length + 1;
        if (this.k) {
            int[] iArr3 = this.f;
            if (iArr3[length] != -1) {
                length = iArr3.length;
            }
        } else {
            length = i7;
        }
        int[] iArr4 = this.f;
        if (length < iArr4.length || this.a >= iArr4.length) {
            iArr = iArr4;
            break;
        }
        int i8 = 0;
        while (true) {
            iArr = this.f;
            if (i8 >= iArr.length) {
                iArr4 = iArr;
                iArr = iArr4;
                break;
            } else {
                if (iArr[i8] == -1) {
                    length = i8;
                    break;
                }
                i8++;
            }
        }
        if (length >= iArr.length) {
            length = iArr.length;
            int i9 = this.d * 2;
            this.d = i9;
            this.k = false;
            this.j = length - 1;
            this.h = Arrays.copyOf(this.h, i9);
            this.f = Arrays.copyOf(this.f, this.d);
            this.g = Arrays.copyOf(this.g, this.d);
        }
        this.f[length] = wj4Var.c;
        this.h[length] = f;
        int[] iArr5 = this.g;
        if (i3 != -1) {
            iArr5[length] = iArr5[i3];
            iArr5[i3] = length;
        } else {
            iArr5[length] = this.i;
            this.i = length;
        }
        wj4Var.m++;
        wj4Var.a(this.b);
        int i10 = this.a + 1;
        this.a = i10;
        if (!this.k) {
            this.j++;
        }
        int[] iArr6 = this.f;
        if (i10 >= iArr6.length) {
            this.k = true;
        }
        if (this.j >= iArr6.length) {
            this.k = true;
            this.j = iArr6.length - 1;
        }
    }

    public String toString() {
        int i = this.i;
        String string = "";
        for (int i2 = 0; i != -1 && i2 < this.a; i2++) {
            StringBuilder sb = new StringBuilder(string.concat(" -> ") + this.h[i] + " : ");
            sb.append(this.c.d[this.f[i]]);
            string = sb.toString();
            i = this.g[i];
        }
        return string;
    }
}
