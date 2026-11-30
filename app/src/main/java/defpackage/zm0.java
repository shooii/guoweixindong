package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class zm0 {
    public final int a;
    public final byte[] b;

    public zm0(int i, byte[] bArr) {
        this.a = i;
        this.b = bArr;
    }

    public static zm0[] b(byte[] bArr, v85 v85Var, b91 b91Var) {
        if (bArr.length != v85Var.h()) {
            ce4.a();
            return null;
        }
        v85$b v85_bF = v85Var.f(b91Var);
        v85$a[] v85_aArrA = v85_bF.a();
        int iA = 0;
        for (v85$a v85_a : v85_aArrA) {
            iA += v85_a.a();
        }
        zm0[] zm0VarArr = new zm0[iA];
        int i = 0;
        for (v85$a v85_a2 : v85_aArrA) {
            int i2 = 0;
            while (i2 < v85_a2.a()) {
                int iB = v85_a2.b();
                zm0VarArr[i] = new zm0(iB, new byte[v85_bF.b() + iB]);
                i2++;
                i++;
            }
        }
        int length = zm0VarArr[0].b.length;
        int i3 = iA - 1;
        while (i3 >= 0 && zm0VarArr[i3].b.length != length) {
            i3--;
        }
        int i4 = i3 + 1;
        int iB2 = length - v85_bF.b();
        int i5 = 0;
        for (int i6 = 0; i6 < iB2; i6++) {
            int i7 = 0;
            while (i7 < i) {
                zm0VarArr[i7].b[i6] = bArr[i5];
                i7++;
                i5++;
            }
        }
        int i8 = i4;
        while (i8 < i) {
            zm0VarArr[i8].b[iB2] = bArr[i5];
            i8++;
            i5++;
        }
        int length2 = zm0VarArr[0].b.length;
        while (iB2 < length2) {
            int i9 = 0;
            while (i9 < i) {
                zm0VarArr[i9].b[i9 < i4 ? iB2 : iB2 + 1] = bArr[i5];
                i9++;
                i5++;
            }
            iB2++;
        }
        return zm0VarArr;
    }

    public byte[] a() {
        return this.b;
    }

    public int c() {
        return this.a;
    }
}
