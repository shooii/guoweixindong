package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class an0 {
    public final int a;
    public final byte[] b;

    public an0(int i, byte[] bArr) {
        this.a = i;
        this.b = bArr;
    }

    public static an0[] b(byte[] bArr, u85 u85Var) {
        u85$c u85_cD = u85Var.d();
        u85$b[] u85_bArrA = u85_cD.a();
        int iA = 0;
        for (u85$b u85_b : u85_bArrA) {
            iA += u85_b.a();
        }
        an0[] an0VarArr = new an0[iA];
        int i = 0;
        for (u85$b u85_b2 : u85_bArrA) {
            int i2 = 0;
            while (i2 < u85_b2.a()) {
                int iB = u85_b2.b();
                an0VarArr[i] = new an0(iB, new byte[u85_cD.b() + iB]);
                i2++;
                i++;
            }
        }
        int length = an0VarArr[0].b.length - u85_cD.b();
        int i3 = length - 1;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = 0;
            while (i6 < i) {
                an0VarArr[i6].b[i5] = bArr[i4];
                i6++;
                i4++;
            }
        }
        boolean z = u85Var.i() == 24;
        int i7 = z ? 8 : i;
        int i8 = 0;
        while (i8 < i7) {
            an0VarArr[i8].b[i3] = bArr[i4];
            i8++;
            i4++;
        }
        int length2 = an0VarArr[0].b.length;
        while (length < length2) {
            int i9 = 0;
            while (i9 < i) {
                int i10 = z ? (i9 + 8) % i : i9;
                an0VarArr[i10].b[(!z || i10 <= 7) ? length : length - 1] = bArr[i4];
                i9++;
                i4++;
            }
            length++;
        }
        if (i4 == bArr.length) {
            return an0VarArr;
        }
        ce4.a();
        return null;
    }

    public byte[] a() {
        return this.b;
    }

    public int c() {
        return this.a;
    }
}
