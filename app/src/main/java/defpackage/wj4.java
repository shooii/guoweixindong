package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wj4 implements Comparable {
    public static int r = 1;
    public boolean a;
    public String b;
    public float f;
    public wj4$a j;
    public int c = -1;
    public int d = -1;
    public int e = 0;
    public boolean g = false;
    public float[] h = new float[9];
    public float[] i = new float[9];
    public qd[] k = new qd[16];
    public int l = 0;
    public int m = 0;
    public boolean n = false;
    public int o = -1;
    public float p = BitmapDescriptorFactory.HUE_RED;
    public HashSet q = null;

    public wj4(wj4$a wj4_a, String str) {
        this.j = wj4_a;
    }

    public static void c() {
        r++;
    }

    public final void a(qd qdVar) {
        int i = 0;
        while (true) {
            int i2 = this.l;
            qd[] qdVarArr = this.k;
            if (i >= i2) {
                if (i2 >= qdVarArr.length) {
                    qdVarArr = (qd[]) Arrays.copyOf(qdVarArr, qdVarArr.length * 2);
                    this.k = qdVarArr;
                }
                int i3 = this.l;
                qdVarArr[i3] = qdVar;
                this.l = i3 + 1;
                return;
            }
            if (qdVarArr[i] == qdVar) {
                return;
            } else {
                i++;
            }
        }
    }

    public int b(wj4 wj4Var) {
        return this.c - wj4Var.c;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return b((wj4) obj);
    }

    public final void d(qd qdVar) {
        int i = this.l;
        int i2 = 0;
        while (i2 < i) {
            if (this.k[i2] == qdVar) {
                while (i2 < i - 1) {
                    qd[] qdVarArr = this.k;
                    int i3 = i2 + 1;
                    qdVarArr[i2] = qdVarArr[i3];
                    i2 = i3;
                }
                this.l--;
                return;
            }
            i2++;
        }
    }

    public void e() {
        this.b = null;
        this.j = wj4$a.UNKNOWN;
        this.e = 0;
        this.c = -1;
        this.d = -1;
        this.f = BitmapDescriptorFactory.HUE_RED;
        this.g = false;
        this.n = false;
        this.o = -1;
        this.p = BitmapDescriptorFactory.HUE_RED;
        int i = this.l;
        for (int i2 = 0; i2 < i; i2++) {
            this.k[i2] = null;
        }
        this.l = 0;
        this.m = 0;
        this.a = false;
        Arrays.fill(this.i, BitmapDescriptorFactory.HUE_RED);
    }

    public void f(al2 al2Var, float f) {
        this.f = f;
        this.g = true;
        this.n = false;
        this.o = -1;
        this.p = BitmapDescriptorFactory.HUE_RED;
        int i = this.l;
        this.d = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.k[i2].A(al2Var, this, false);
        }
        this.l = 0;
    }

    public void g(wj4$a wj4_a, String str) {
        this.j = wj4_a;
    }

    public final void h(al2 al2Var, qd qdVar) {
        int i = this.l;
        for (int i2 = 0; i2 < i; i2++) {
            this.k[i2].B(al2Var, qdVar, false);
        }
        this.l = 0;
    }

    public String toString() {
        if (this.b != null) {
            return "" + this.b;
        }
        return "" + this.c;
    }
}
