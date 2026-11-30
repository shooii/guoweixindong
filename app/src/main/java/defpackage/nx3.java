package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class nx3 extends qd {
    public int g;
    public wj4[] h;
    public wj4[] i;
    public int j;
    public nx3$b k;
    public iv l;

    public nx3(iv ivVar) {
        super(ivVar);
        this.g = 128;
        this.h = new wj4[128];
        this.i = new wj4[128];
        this.j = 0;
        this.k = new nx3$b(this, this);
        this.l = ivVar;
    }

    public static /* synthetic */ void E(nx3 nx3Var, wj4 wj4Var) {
        nx3Var.G(wj4Var);
    }

    @Override // defpackage.qd
    public void B(al2 al2Var, qd qdVar, boolean z) {
        wj4 wj4Var = qdVar.a;
        if (wj4Var == null) {
            return;
        }
        qd$a qd_a = qdVar.e;
        int iF = qd_a.f();
        for (int i = 0; i < iF; i++) {
            wj4 wj4VarB = qd_a.b(i);
            float fH = qd_a.h(i);
            this.k.b(wj4VarB);
            if (this.k.a(wj4Var, fH)) {
                F(wj4VarB);
            }
            this.b += qdVar.b * fH;
        }
        G(wj4Var);
    }

    public final void F(wj4 wj4Var) {
        int i;
        wj4[] wj4VarArr;
        int i2 = this.j + 1;
        wj4[] wj4VarArr2 = this.h;
        if (i2 > wj4VarArr2.length) {
            wj4[] wj4VarArr3 = (wj4[]) Arrays.copyOf(wj4VarArr2, wj4VarArr2.length * 2);
            this.h = wj4VarArr3;
            this.i = (wj4[]) Arrays.copyOf(wj4VarArr3, wj4VarArr3.length * 2);
        }
        wj4[] wj4VarArr4 = this.h;
        int i3 = this.j;
        wj4VarArr4[i3] = wj4Var;
        int i4 = i3 + 1;
        this.j = i4;
        if (i4 > 1 && wj4VarArr4[i3].c > wj4Var.c) {
            int i5 = 0;
            while (true) {
                i = this.j;
                wj4VarArr = this.i;
                if (i5 >= i) {
                    break;
                }
                wj4VarArr[i5] = this.h[i5];
                i5++;
            }
            Arrays.sort(wj4VarArr, 0, i, new nx3$a(this));
            for (int i6 = 0; i6 < this.j; i6++) {
                this.h[i6] = this.i[i6];
            }
        }
        wj4Var.a = true;
        wj4Var.a(this);
    }

    public final void G(wj4 wj4Var) {
        int i = 0;
        while (i < this.j) {
            if (this.h[i] == wj4Var) {
                while (true) {
                    int i2 = this.j;
                    if (i >= i2 - 1) {
                        this.j = i2 - 1;
                        wj4Var.a = false;
                        return;
                    } else {
                        wj4[] wj4VarArr = this.h;
                        int i3 = i + 1;
                        wj4VarArr[i] = wj4VarArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.qd, defpackage.al2$a
    public void a(wj4 wj4Var) {
        this.k.b(wj4Var);
        this.k.e();
        wj4Var.i[wj4Var.e] = 1.0f;
        F(wj4Var);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    @Override // defpackage.qd, defpackage.al2$a
    public wj4 b(al2 al2Var, boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.j; i2++) {
            wj4 wj4Var = this.h[i2];
            if (!zArr[wj4Var.c]) {
                this.k.b(wj4Var);
                nx3$b nx3_b = this.k;
                if (i == -1) {
                    if (nx3_b.c()) {
                        i = i2;
                    }
                } else if (nx3_b.d(this.h[i])) {
                    i = i2;
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.h[i];
    }

    @Override // defpackage.qd, defpackage.al2$a
    public void clear() {
        this.j = 0;
        this.b = BitmapDescriptorFactory.HUE_RED;
    }

    @Override // defpackage.qd, defpackage.al2$a
    public boolean isEmpty() {
        return this.j == 0;
    }

    @Override // defpackage.qd
    public String toString() {
        String str = " goal -> (" + this.b + ") : ";
        for (int i = 0; i < this.j; i++) {
            this.k.b(this.h[i]);
            str = str + this.k + " ";
        }
        return str;
    }
}
