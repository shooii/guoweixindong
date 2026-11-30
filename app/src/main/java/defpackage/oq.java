package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class oq {
    public final mq a;
    public v85 b;
    public cs1 c;
    public boolean d;

    public oq(mq mqVar) throws as1 {
        int iG = mqVar.g();
        if (iG < 21 || (iG & 3) != 1) {
            throw as1.getFormatInstance();
        }
        this.a = mqVar;
    }

    public final int a(int i, int i2, int i3) {
        boolean z = this.d;
        mq mqVar = this.a;
        return z ? mqVar.d(i2, i) : mqVar.d(i, i2) ? (i3 << 1) | 1 : i3 << 1;
    }

    public void b() {
        int i = 0;
        while (i < this.a.j()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.a.g(); i3++) {
                if (this.a.d(i, i3) != this.a.d(i3, i)) {
                    this.a.c(i3, i);
                    this.a.c(i, i3);
                }
            }
            i = i2;
        }
    }

    public byte[] c() throws as1 {
        cs1 cs1VarD = d();
        v85 v85VarE = e();
        jn0 jn0Var = jn0.values()[cs1VarD.c()];
        int iG = this.a.g();
        jn0Var.unmaskBitMatrix(this.a, iG);
        mq mqVarA = v85VarE.a();
        byte[] bArr = new byte[v85VarE.h()];
        int i = iG - 1;
        boolean z = true;
        int i2 = i;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 > 0) {
            if (i2 == 6) {
                i2--;
            }
            for (int i6 = 0; i6 < iG; i6++) {
                int i7 = z ? i - i6 : i6;
                for (int i8 = 0; i8 < 2; i8++) {
                    int i9 = i2 - i8;
                    if (!mqVarA.d(i9, i7)) {
                        i4++;
                        i5 <<= 1;
                        if (this.a.d(i9, i7)) {
                            i5 |= 1;
                        }
                        if (i4 == 8) {
                            bArr[i3] = (byte) i5;
                            i3++;
                            i4 = 0;
                            i5 = 0;
                        }
                    }
                }
            }
            z = !z;
            i2 -= 2;
        }
        if (i3 == v85VarE.h()) {
            return bArr;
        }
        throw as1.getFormatInstance();
    }

    public cs1 d() throws as1 {
        cs1 cs1Var = this.c;
        if (cs1Var != null) {
            return cs1Var;
        }
        int iA = 0;
        int iA2 = 0;
        for (int i = 0; i < 6; i++) {
            iA2 = a(i, 8, iA2);
        }
        int iA3 = a(8, 7, a(8, 8, a(7, 8, iA2)));
        for (int i2 = 5; i2 >= 0; i2--) {
            iA3 = a(8, i2, iA3);
        }
        int iG = this.a.g();
        int i3 = iG - 7;
        for (int i4 = iG - 1; i4 >= i3; i4--) {
            iA = a(8, i4, iA);
        }
        for (int i5 = iG - 8; i5 < iG; i5++) {
            iA = a(i5, 8, iA);
        }
        cs1 cs1VarA = cs1.a(iA3, iA);
        this.c = cs1VarA;
        if (cs1VarA != null) {
            return cs1VarA;
        }
        throw as1.getFormatInstance();
    }

    public v85 e() throws as1 {
        v85 v85Var = this.b;
        if (v85Var != null) {
            return v85Var;
        }
        int iG = this.a.g();
        int i = (iG - 17) / 4;
        if (i <= 6) {
            return v85.i(i);
        }
        int i2 = iG - 11;
        int iA = 0;
        int iA2 = 0;
        for (int i3 = 5; i3 >= 0; i3--) {
            for (int i4 = iG - 9; i4 >= i2; i4--) {
                iA2 = a(i4, i3, iA2);
            }
        }
        v85 v85VarC = v85.c(iA2);
        if (v85VarC != null && v85VarC.e() == iG) {
            this.b = v85VarC;
            return v85VarC;
        }
        for (int i5 = 5; i5 >= 0; i5--) {
            for (int i6 = iG - 9; i6 >= i2; i6--) {
                iA = a(i5, i6, iA);
            }
        }
        v85 v85VarC2 = v85.c(iA);
        if (v85VarC2 == null || v85VarC2.e() != iG) {
            throw as1.getFormatInstance();
        }
        this.b = v85VarC2;
        return v85VarC2;
    }

    public void f() {
        if (this.c == null) {
            return;
        }
        jn0.values()[this.c.c()].unmaskBitMatrix(this.a, this.a.g());
    }

    public void g(boolean z) {
        this.b = null;
        this.c = null;
        this.d = z;
    }
}
