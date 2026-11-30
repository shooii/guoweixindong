package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class kv3 extends q0 {
    public final int h;
    public final int i;
    public final int[] j;
    public final int[] k;
    public final iz4[] l;
    public final Object[] m;
    public final HashMap n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kv3(iz4[] iz4VarArr, Object[] objArr, kh4 kh4Var) {
        super(false, kh4Var);
        int i = 0;
        int length = iz4VarArr.length;
        this.l = iz4VarArr;
        this.j = new int[length];
        this.k = new int[length];
        this.m = objArr;
        this.n = new HashMap();
        int length2 = iz4VarArr.length;
        int iP = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length2) {
            iz4 iz4Var = iz4VarArr[i];
            this.l[i3] = iz4Var;
            this.k[i3] = iP;
            this.j[i3] = i2;
            iP += iz4Var.p();
            i2 += this.l[i3].i();
            this.n.put(objArr[i3], Integer.valueOf(i3));
            i++;
            i3++;
        }
        this.h = iP;
        this.i = i2;
    }

    public static iz4[] G(Collection collection) {
        iz4[] iz4VarArr = new iz4[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            iz4VarArr[i] = ((kv2) it.next()).a();
            i++;
        }
        return iz4VarArr;
    }

    public static Object[] H(Collection collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            objArr[i] = ((kv2) it.next()).getUid();
            i++;
        }
        return objArr;
    }

    @Override // defpackage.q0
    public int A(int i) {
        return this.k[i];
    }

    @Override // defpackage.q0
    public iz4 D(int i) {
        return this.l[i];
    }

    public kv3 E(kh4 kh4Var) {
        iz4[] iz4VarArr = new iz4[this.l.length];
        int i = 0;
        while (true) {
            iz4[] iz4VarArr2 = this.l;
            if (i >= iz4VarArr2.length) {
                return new kv3(iz4VarArr, this.m, kh4Var);
            }
            iz4VarArr[i] = new kv3$a(this, iz4VarArr2[i]);
            i++;
        }
    }

    public List F() {
        return Arrays.asList(this.l);
    }

    @Override // defpackage.iz4
    public int i() {
        return this.i;
    }

    @Override // defpackage.iz4
    public int p() {
        return this.h;
    }

    @Override // defpackage.q0
    public int s(Object obj) {
        Integer num = (Integer) this.n.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // defpackage.q0
    public int t(int i) {
        return f85.f(this.j, i + 1, false, false);
    }

    @Override // defpackage.q0
    public int u(int i) {
        return f85.f(this.k, i + 1, false, false);
    }

    @Override // defpackage.q0
    public Object x(int i) {
        return this.m[i];
    }

    @Override // defpackage.q0
    public int z(int i) {
        return this.j[i];
    }

    public kv3(Collection collection, kh4 kh4Var) {
        this(G(collection), H(collection), kh4Var);
    }
}
