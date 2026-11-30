package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class tx5 {
    public Object[] a = new Object[8];
    public int b = 0;
    public sx5 c;

    public final tx5 a(Object obj, Object obj2) {
        int i = this.b + 1;
        Object[] objArr = this.a;
        int length = objArr.length;
        int i2 = i + i;
        if (i2 > length) {
            this.a = Arrays.copyOf(objArr, cw5.a(length, i2));
        }
        ud7.a(obj, obj2);
        Object[] objArr2 = this.a;
        int i3 = this.b;
        int i4 = i3 + i3;
        objArr2[i4] = obj;
        objArr2[i4 + 1] = obj2;
        this.b = i3 + 1;
        return this;
    }

    public final zx5 b() {
        sx5 sx5Var = this.c;
        if (sx5Var != null) {
            throw sx5Var.a();
        }
        pz5 pz5VarZzg = pz5.zzg(this.b, this.a, this);
        sx5 sx5Var2 = this.c;
        if (sx5Var2 == null) {
            return pz5VarZzg;
        }
        throw sx5Var2.a();
    }
}
