package defpackage;

import com.google.common.collect.p;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class n3$b implements xc1$b {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final float f;
    public final float g;
    public final jc0 h;

    public n3$b(int i, int i2, int i3, int i4, int i5, float f, float f2, jc0 jc0Var) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = f;
        this.g = f2;
        this.h = jc0Var;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // defpackage.xc1$b
    public final xc1[] a(xc1$a[] xc1_aArr, xm xmVar, cv2$b cv2_b, iz4 iz4Var) {
        n3$b n3_b;
        xm xmVar2;
        xc1 xc1VarB;
        p pVarN = n3.n(xc1_aArr);
        xc1[] xc1VarArr = new xc1[xc1_aArr.length];
        int i = 0;
        while (i < xc1_aArr.length) {
            xc1$a xc1_a = xc1_aArr[i];
            if (xc1_a != null) {
                int[] iArr = xc1_a.b;
                if (iArr.length == 0) {
                    n3_b = this;
                    xmVar2 = xmVar;
                } else {
                    int length = iArr.length;
                    d25 d25Var = xc1_a.a;
                    if (length == 1) {
                        n3_b = this;
                        xc1VarB = new cq1(d25Var, iArr[0], xc1_a.c);
                        xmVar2 = xmVar;
                    } else {
                        n3_b = this;
                        xmVar2 = xmVar;
                        xc1VarB = n3_b.b(d25Var, iArr, xc1_a.c, xmVar2, (p) pVarN.get(i));
                    }
                    xc1VarArr[i] = xc1VarB;
                }
            } else {
                n3_b = this;
                xmVar2 = xmVar;
            }
            i++;
            this = n3_b;
            xmVar = xmVar2;
        }
        return xc1VarArr;
    }

    public n3 b(d25 d25Var, int[] iArr, int i, xm xmVar, p pVar) {
        return new n3(d25Var, iArr, i, xmVar, this.a, this.b, this.c, this.d, this.e, this.f, this.g, pVar, this.h);
    }

    public n3$b(int i, int i2, int i3, float f) {
        this(i, i2, i3, 1279, 719, f, 0.75f, jc0.a);
    }

    public n3$b() {
        this(10000, 25000, 25000, 0.7f);
    }
}
