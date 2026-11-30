package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class s02 extends vi0 implements q02 {
    public vi0[] L0 = new vi0[4];
    public int M0 = 0;

    @Override // defpackage.q02
    public void b(vi0 vi0Var) {
        if (vi0Var == this || vi0Var == null) {
            return;
        }
        int i = this.M0 + 1;
        vi0[] vi0VarArr = this.L0;
        if (i > vi0VarArr.length) {
            vi0VarArr = (vi0[]) Arrays.copyOf(vi0VarArr, vi0VarArr.length * 2);
            this.L0 = vi0VarArr;
        }
        int i2 = this.M0;
        vi0VarArr[i2] = vi0Var;
        this.M0 = i2 + 1;
    }

    @Override // defpackage.q02
    public void c() {
        this.M0 = 0;
        Arrays.fill(this.L0, (Object) null);
    }

    public void n1(ArrayList arrayList, int i, tg5 tg5Var) {
        for (int i2 = 0; i2 < this.M0; i2++) {
            tg5Var.a(this.L0[i2]);
        }
        for (int i3 = 0; i3 < this.M0; i3++) {
            yy1.a(this.L0[i3], i, arrayList, tg5Var);
        }
    }

    public int o1(int i) {
        int i2;
        int i3;
        for (int i4 = 0; i4 < this.M0; i4++) {
            vi0 vi0Var = this.L0[i4];
            if (i == 0 && (i3 = vi0Var.I0) != -1) {
                return i3;
            }
            if (i == 1 && (i2 = vi0Var.J0) != -1) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.q02
    public void a(wi0 wi0Var) {
    }
}
