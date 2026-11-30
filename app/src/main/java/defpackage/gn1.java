package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gn1 extends gm1 {
    public final byte[][] A;
    public final char[][] B;
    public final Class C;
    public final Enum[] D;
    public final long[] E;
    public final long[] F;
    public final byte[][] y;
    public final char[][] z;

    public gn1(String str, int i, long j, String str2, String str3, Type type, Class cls, Field field, Method method) {
        super(str, i, j, str2, str3, type, cls, field, method);
        this.C = cls;
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        this.D = enumArr;
        this.E = new long[enumArr.length];
        this.F = new long[enumArr.length];
        int i2 = 0;
        while (true) {
            Enum[] enumArr2 = this.D;
            if (i2 >= enumArr2.length) {
                this.y = new byte[enumArr2.length][];
                this.z = new char[enumArr2.length][];
                this.A = new byte[enumArr2.length][];
                this.B = new char[enumArr2.length][];
                return;
            }
            this.E[i2] = wq1.a(enumArr2[i2].name());
            i2++;
        }
    }

    public final byte[] A(int i) {
        byte[] bytes = this.D[i].name().getBytes(StandardCharsets.UTF_8);
        byte[] bArr = this.n;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + bytes.length + 2);
        byte[] bArr2 = this.n;
        bArrCopyOf[bArr2.length] = 34;
        int length = bArr2.length + 1;
        int length2 = bytes.length;
        int i2 = 0;
        while (i2 < length2) {
            bArrCopyOf[length] = bytes[i2];
            i2++;
            length++;
        }
        bArrCopyOf[bArrCopyOf.length - 1] = 34;
        return bArrCopyOf;
    }

    public final char[] B(int i) {
        String strName = this.D[i].name();
        char[] cArr = this.o;
        char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length + strName.length() + 2);
        cArrCopyOf[this.o.length] = '\"';
        strName.getChars(0, strName.length(), cArrCopyOf, this.o.length + 1);
        cArrCopyOf[cArrCopyOf.length - 1] = '\"';
        return cArrCopyOf;
    }

    public final void C(ig2 ig2Var, Enum r12) {
        long jU = ig2Var.U(this.d);
        if ((ig2$b.WriteEnumUsingToString.mask & jU) == 0) {
            if (ig2Var.d) {
                D(ig2Var, r12);
                return;
            }
            boolean z = false;
            boolean z2 = (ig2$b.UnquoteFieldName.mask & jU) != 0;
            boolean z3 = ig2Var.b;
            if (!z3 && ig2Var.c) {
                z = true;
            }
            int iOrdinal = r12.ordinal();
            if ((jU & ig2$b.WriteEnumUsingOrdinal.mask) != 0) {
                if (!z2) {
                    if (z3) {
                        byte[][] bArr = this.A;
                        byte[] bArrY = bArr[iOrdinal];
                        if (bArrY == null) {
                            bArrY = y(iOrdinal);
                            bArr[iOrdinal] = bArrY;
                        }
                        ig2Var.D1(bArrY);
                        return;
                    }
                    if (z) {
                        char[][] cArr = this.B;
                        char[] cArrZ = cArr[iOrdinal];
                        if (cArrZ == null) {
                            cArrZ = z(iOrdinal);
                            cArr[iOrdinal] = cArrZ;
                        }
                        ig2Var.F1(cArrZ);
                        return;
                    }
                }
                u(ig2Var);
                ig2Var.m1(iOrdinal);
                return;
            }
            if (!z2) {
                if (z3) {
                    byte[][] bArr2 = this.y;
                    byte[] bArrA = bArr2[iOrdinal];
                    if (bArrA == null) {
                        bArrA = A(iOrdinal);
                        bArr2[iOrdinal] = bArrA;
                    }
                    ig2Var.D1(bArrA);
                    return;
                }
                if (z) {
                    char[][] cArr2 = this.z;
                    char[] cArrB = cArr2[iOrdinal];
                    if (cArrB == null) {
                        cArrB = B(iOrdinal);
                        cArr2[iOrdinal] = cArrB;
                    }
                    ig2Var.F1(cArrB);
                    return;
                }
            }
        }
        u(ig2Var);
        ig2Var.S1(r12.toString());
    }

    public final void D(ig2 ig2Var, Enum r11) {
        if (r11 == null) {
            return;
        }
        long jU = ig2Var.U(this.d);
        long j = ig2$b.WriteEnumUsingToString.mask;
        boolean z = ((ig2$b.WriteEnumsUsingName.mask | j) & jU) == 0;
        boolean z2 = (jU & j) != 0;
        int iOrdinal = r11.ordinal();
        if (z2) {
            E(ig2Var, r11, null);
        } else if (z) {
            ig2Var.E1(this.p, this.m);
            ig2Var.m1(iOrdinal);
        } else {
            u(ig2Var);
            ig2Var.S1(r11.name());
        }
    }

    public final void E(ig2 ig2Var, Enum r4, iu4 iu4Var) {
        ig2Var.E1(this.p, this.m);
        ig2Var.S1(r4.toString());
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        Enum r7 = (Enum) a(obj);
        if (r7 != null) {
            if (ig2Var.d) {
                D(ig2Var, r7);
            } else {
                C(ig2Var, r7);
            }
            return true;
        }
        if (((this.d | ig2Var.T()) & ig2$b.WriteNulls.mask) == 0) {
            return false;
        }
        u(ig2Var);
        ig2Var.G1();
        return true;
    }

    @Override // defpackage.gm1
    public final void x(ig2 ig2Var, Object obj) {
        ig2Var.e1((Enum) a(obj));
    }

    public final byte[] y(int i) {
        int iL = h52.l(i);
        byte[] bArr = this.n;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + iL);
        byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length);
        h52.f(i, bArrCopyOf2.length, bArrCopyOf2);
        return bArrCopyOf2;
    }

    public final char[] z(int i) {
        int iL = h52.l(i);
        char[] cArr = this.o;
        char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length + iL);
        char[] cArrCopyOf2 = Arrays.copyOf(cArrCopyOf, cArrCopyOf.length);
        h52.g(i, cArrCopyOf2.length, cArrCopyOf2);
        return cArrCopyOf2;
    }
}
