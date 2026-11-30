package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class yx0 {
    public static final int[] a = {0, 4, 1, 5};
    public static final int[] b = {6, 2, 7, 3};
    public static final int[] c = {8, 1, 1, 1, 1, 1, 1, 3};
    public static final int[] d = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    public static void a(z74[] z74VarArr, z74[] z74VarArr2, int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            z74VarArr[iArr[i]] = z74VarArr2[i];
        }
    }

    public static so3 b(hq hqVar, Map map, boolean z) {
        mq mqVarA = hqVar.a();
        List listC = c(z, mqVarA);
        if (listC.isEmpty()) {
            mqVarA = mqVarA.b();
            mqVarA.k();
            listC = c(z, mqVarA);
        }
        return new so3(mqVarA, listC);
    }

    public static List c(boolean z, mq mqVar) {
        int iC;
        float fD;
        ArrayList arrayList = new ArrayList();
        int iMax = 0;
        int i = 0;
        loop0: while (true) {
            int i2 = i;
            while (iMax < mqVar.g()) {
                z74[] z74VarArrF = f(mqVar, iMax, i);
                if (z74VarArrF[0] != null || z74VarArrF[3] != null) {
                    arrayList.add(z74VarArrF);
                    if (!z) {
                        break loop0;
                    }
                    z74 z74Var = z74VarArrF[2];
                    if (z74Var != null) {
                        iC = (int) z74Var.c();
                        fD = z74VarArrF[2].d();
                    } else {
                        iC = (int) z74VarArrF[4].c();
                        fD = z74VarArrF[4].d();
                    }
                    iMax = (int) fD;
                    i = iC;
                    i2 = 1;
                } else {
                    if (i2 == 0) {
                        break;
                    }
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        z74[] z74VarArr = (z74[]) obj;
                        z74 z74Var2 = z74VarArr[1];
                        if (z74Var2 != null) {
                            iMax = (int) Math.max(iMax, z74Var2.d());
                        }
                        z74 z74Var3 = z74VarArr[3];
                        if (z74Var3 != null) {
                            iMax = Math.max(iMax, (int) z74Var3.d());
                        }
                    }
                    iMax += 5;
                    i = 0;
                }
            }
            break loop0;
        }
        return arrayList;
    }

    public static int[] d(mq mqVar, int i, int i2, int i3, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i4 = 0;
        while (mqVar.d(i, i2) && i > 0) {
            int i5 = i4 + 1;
            if (i4 >= 3) {
                break;
            }
            i--;
            i4 = i5;
        }
        int length = iArr.length;
        int i6 = i;
        int i7 = 0;
        boolean z = false;
        while (i < i3) {
            if (mqVar.d(i, i2) != z) {
                iArr2[i7] = iArr2[i7] + 1;
            } else {
                if (i7 != length - 1) {
                    i7++;
                } else {
                    if (g(iArr2, iArr) < 0.42f) {
                        return new int[]{i6, i};
                    }
                    i6 += iArr2[0] + iArr2[1];
                    int i8 = i7 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i8);
                    iArr2[i8] = 0;
                    iArr2[i7] = 0;
                    i7--;
                }
                iArr2[i7] = 1;
                z = !z;
            }
            i++;
        }
        if (i7 != length - 1 || g(iArr2, iArr) >= 0.42f) {
            return null;
        }
        return new int[]{i6, i - 1};
    }

    public static z74[] e(mq mqVar, int i, int i2, int i3, int i4, int[] iArr) {
        int i5;
        boolean z;
        int[] iArrD;
        z74[] z74VarArr = new z74[4];
        int[] iArr2 = iArr;
        int[] iArr3 = new int[iArr2.length];
        int i6 = i3;
        while (true) {
            if (i6 >= i) {
                i5 = i6;
                z = false;
                break;
            }
            int[] iArrD2 = d(mqVar, i4, i6, i2, iArr2, iArr3);
            if (iArrD2 != null) {
                int[] iArr4 = iArrD2;
                while (true) {
                    i5 = i6;
                    if (i5 <= 0 || (iArrD = d(mqVar, i4, (i6 = i5 - 1), i2, iArr, iArr3)) == null) {
                        break;
                    }
                    iArr4 = iArrD;
                }
                float f = i5;
                z74VarArr[0] = new z74(iArr4[0], f);
                z74VarArr[1] = new z74(iArr4[1], f);
                z = true;
                break;
            }
            i6 += 5;
            iArr2 = iArr;
        }
        int i7 = i5 + 1;
        if (z) {
            int[] iArr5 = {(int) z74VarArr[0].c(), (int) z74VarArr[1].c()};
            int i8 = i7;
            int i9 = 0;
            while (i8 < i) {
                int[] iArrD3 = d(mqVar, iArr5[0], i8, i2, iArr, iArr3);
                if (iArrD3 != null && Math.abs(iArr5[0] - iArrD3[0]) < 5 && Math.abs(iArr5[1] - iArrD3[1]) < 5) {
                    iArr5 = iArrD3;
                    i9 = 0;
                } else {
                    if (i9 > 25) {
                        break;
                    }
                    i9++;
                }
                i8++;
            }
            i7 = i8 - (i9 + 1);
            float f2 = i7;
            z74VarArr[2] = new z74(iArr5[0], f2);
            z74VarArr[3] = new z74(iArr5[1], f2);
        }
        if (i7 - i5 < 10) {
            Arrays.fill(z74VarArr, (Object) null);
        }
        return z74VarArr;
    }

    public static z74[] f(mq mqVar, int i, int i2) {
        int iG = mqVar.g();
        int iJ = mqVar.j();
        z74[] z74VarArr = new z74[8];
        int iD = i;
        int i3 = i2;
        a(z74VarArr, e(mqVar, iG, iJ, iD, i3, c), a);
        z74 z74Var = z74VarArr[4];
        if (z74Var != null) {
            int iC = (int) z74Var.c();
            iD = (int) z74VarArr[4].d();
            i3 = iC;
        }
        a(z74VarArr, e(mqVar, iG, iJ, iD, i3, d), b);
        return z74VarArr;
    }

    public static float g(int[] iArr, int[] iArr2) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f = i;
        float f2 = f / i2;
        float f3 = 0.8f * f2;
        float f4 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            float f5 = iArr2[i4] * f2;
            float f6 = i5;
            float f7 = f6 > f5 ? f6 - f5 : f5 - f6;
            if (f7 > f3) {
                return Float.POSITIVE_INFINITY;
            }
            f4 += f7;
        }
        return f4 / f;
    }
}
