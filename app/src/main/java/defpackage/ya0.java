package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ya0 {
    public final Function a;
    public int b;
    public final hu4 c = new hu4(this);
    public int d;
    public int e;
    public int f;
    public int g;
    public int[] h;
    public hm1 i;
    public hm1 j;
    public uy2 k;
    public uy2 l;

    public ya0(Function function) {
        this.a = function;
    }

    public String a(String str, String str2) {
        Class<? super Object> clsB = b(str);
        if (clsB == null) {
            me2.a("class not found ", str);
            return null;
        }
        Class<?> clsB2 = b(str2);
        if (clsB2 == null) {
            return "java/lang/Object";
        }
        if (clsB.isAssignableFrom(clsB2)) {
            return str;
        }
        if (clsB2.isAssignableFrom(clsB)) {
            return str2;
        }
        if (clsB.isInterface() || clsB2.isInterface()) {
            return "java/lang/Object";
        }
        do {
            clsB = clsB.getSuperclass();
        } while (!clsB.isAssignableFrom(clsB2));
        return clsB.getName().replace('.', '/');
    }

    public Class b(String str) {
        str.getClass();
        switch (str) {
            case "java/util/List":
                return List.class;
            case "java/util/ArrayList":
                return ArrayList.class;
            case "java/lang/Object":
                return Object.class;
            default:
                String strReplace = str.replace('/', '.');
                Function function = this.a;
                Class cls = function != null ? (Class) function.apply(strReplace) : null;
                return cls == null ? c55.y(strReplace) : cls;
        }
    }

    public byte[] c() {
        int iB = (this.g * 2) + 24;
        int i = 0;
        for (hm1 hm1Var = this.i; hm1Var != null; hm1Var = hm1Var.a) {
            i++;
            iB += 8;
        }
        int i2 = 0;
        for (uy2 uy2Var = this.k; uy2Var != null; uy2Var = uy2Var.a) {
            i2++;
            iB += uy2Var.b();
        }
        hu4 hu4Var = this.c;
        int i3 = iB + hu4Var.f.b;
        int i4 = hu4Var.e;
        if (i4 > 65535) {
            xa0.a("Class too large: ", this.c.b, ", constantPoolCount ", i4);
            return null;
        }
        bv bvVar = new bv(i3);
        bvVar.h(-889275714).h(this.b);
        bv bvVarJ = bvVar.j(i4);
        bv bvVar2 = this.c.f;
        bvVarJ.g(bvVar2.a, 0, bvVar2.b);
        bvVar.j(this.d).j(this.e).j(this.f);
        bvVar.j(this.g);
        for (int i5 = 0; i5 < this.g; i5++) {
            bvVar.j(this.h[i5]);
        }
        bvVar.j(i);
        for (hm1 hm1Var2 = this.i; hm1Var2 != null; hm1Var2 = hm1Var2.a) {
            hm1Var2.a(bvVar);
        }
        bvVar.j(i2);
        boolean z = false;
        for (uy2 uy2Var2 = this.k; uy2Var2 != null; uy2Var2 = uy2Var2.a) {
            z |= uy2Var2.r;
            uy2Var2.f(bvVar);
        }
        bvVar.j(0);
        if (!z) {
            return bvVar.a;
        }
        p71.a();
        return null;
    }

    public final void d(int i, int i2, String str, String str2, String[] strArr) {
        this.b = i;
        this.d = i2;
        this.e = this.c.l(i & 65535, str);
        this.f = str2 == null ? 0 : this.c.f(7, str2).a;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        int length = strArr.length;
        this.g = length;
        this.h = new int[length];
        for (int i3 = 0; i3 < this.g; i3++) {
            this.h[i3] = this.c.f(7, strArr[i3]).a;
        }
    }

    public final hm1 e(int i, String str, String str2) {
        hm1 hm1Var = new hm1(this.c, i, str, str2);
        if (this.i == null) {
            this.i = hm1Var;
        } else {
            this.j.a = hm1Var;
        }
        this.j = hm1Var;
        return hm1Var;
    }

    public final uy2 f(int i, String str, String str2, int i2) {
        uy2 uy2Var = new uy2(this.c, i, str, str2, i2);
        if (this.k == null) {
            this.k = uy2Var;
        } else {
            this.l.a = uy2Var;
        }
        this.l = uy2Var;
        return uy2Var;
    }
}
