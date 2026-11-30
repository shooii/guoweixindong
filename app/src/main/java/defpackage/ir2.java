package defpackage;

import android.util.Pair;
import androidx.media3.exoplayer.q;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ir2 extends m25 {
    public ir2$a c;

    public static int n(q[] qVarArr, d25 d25Var, int[] iArr, boolean z) {
        int length = qVarArr.length;
        int i = 0;
        boolean z2 = true;
        for (int i2 = 0; i2 < qVarArr.length; i2++) {
            q qVar = qVarArr[i2];
            int iMax = 0;
            for (int i3 = 0; i3 < d25Var.a; i3++) {
                iMax = Math.max(iMax, q.R(qVar.a(d25Var.a(i3))));
            }
            boolean z3 = iArr[i2] == 0;
            if (iMax > i || (iMax == i && z && !z2 && z3)) {
                length = i2;
                z2 = z3;
                i = iMax;
            }
        }
        return length;
    }

    public static int[] o(q qVar, d25 d25Var) {
        int[] iArr = new int[d25Var.a];
        for (int i = 0; i < d25Var.a; i++) {
            iArr[i] = qVar.a(d25Var.a(i));
        }
        return iArr;
    }

    public static int[] p(q[] qVarArr) {
        int length = qVarArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = qVarArr[i].N();
        }
        return iArr;
    }

    @Override // defpackage.m25
    public final void i(Object obj) {
        this.c = (ir2$a) obj;
    }

    @Override // defpackage.m25
    public final n25 k(q[] qVarArr, e25 e25Var, cv2$b cv2_b, iz4 iz4Var) {
        int[] iArr = new int[qVarArr.length + 1];
        int length = qVarArr.length + 1;
        d25[][] d25VarArr = new d25[length][];
        int[][][] iArr2 = new int[qVarArr.length + 1][][];
        for (int i = 0; i < length; i++) {
            int i2 = e25Var.a;
            d25VarArr[i] = new d25[i2];
            iArr2[i] = new int[i2][];
        }
        int[] iArrP = p(qVarArr);
        for (int i3 = 0; i3 < e25Var.a; i3++) {
            d25 d25VarA = e25Var.a(i3);
            int iN = n(qVarArr, d25VarA, iArr, d25VarA.c == 5);
            int[] iArrO = iN == qVarArr.length ? new int[d25VarA.a] : o(qVarArr[iN], d25VarA);
            int i4 = iArr[iN];
            d25VarArr[iN][i4] = d25VarA;
            iArr2[iN][i4] = iArrO;
            iArr[iN] = i4 + 1;
        }
        e25[] e25VarArr = new e25[qVarArr.length];
        String[] strArr = new String[qVarArr.length];
        int[] iArr3 = new int[qVarArr.length];
        for (int i5 = 0; i5 < qVarArr.length; i5++) {
            int i6 = iArr[i5];
            e25VarArr[i5] = new e25((d25[]) f85.T0(d25VarArr[i5], i6));
            iArr2[i5] = (int[][]) f85.T0(iArr2[i5], i6);
            strArr[i5] = qVarArr[i5].getName();
            iArr3[i5] = qVarArr[i5].f();
        }
        ir2$a ir2_a = new ir2$a(strArr, iArr3, e25VarArr, iArrP, iArr2, new e25((d25[]) f85.T0(d25VarArr[qVarArr.length], iArr[qVarArr.length])));
        Pair pairQ = q(ir2_a, iArr2, iArrP, cv2_b, iz4Var);
        return new n25((k54[]) pairQ.first, (xc1[]) pairQ.second, l25.a(ir2_a, (i25[]) pairQ.second), ir2_a);
    }

    public abstract Pair q(ir2$a ir2_a, int[][][] iArr, int[] iArr2, cv2$b cv2_b, iz4 iz4Var);
}
