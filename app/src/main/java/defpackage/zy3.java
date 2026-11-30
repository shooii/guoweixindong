package defpackage;

import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class zy3 {
    public static yy3 a(byte[] bArr, int i) {
        ArrayList arrayListF;
        op3 op3Var = new op3(bArr);
        try {
            arrayListF = c(op3Var) ? f(op3Var) : e(op3Var);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayListF = null;
        }
        if (arrayListF == null) {
            return null;
        }
        int size = arrayListF.size();
        if (size == 1) {
            return new yy3((yy3$a) arrayListF.get(0), i);
        }
        if (size != 2) {
            return null;
        }
        return new yy3((yy3$a) arrayListF.get(0), (yy3$a) arrayListF.get(1), i);
    }

    public static int b(int i) {
        return (-(i & 1)) ^ (i >> 1);
    }

    public static boolean c(op3 op3Var) {
        op3Var.g0(4);
        int iZ = op3Var.z();
        op3Var.f0(0);
        return iZ == 1886547818;
    }

    public static yy3$a d(op3 op3Var) {
        int iZ = op3Var.z();
        yy3$a yy3_a = null;
        if (iZ > 10000) {
            return null;
        }
        float[] fArr = new float[iZ];
        for (int i = 0; i < iZ; i++) {
            fArr[i] = op3Var.y();
        }
        int iZ2 = op3Var.z();
        if (iZ2 > 32000) {
            return null;
        }
        double d = 2.0d;
        double dLog = Math.log(2.0d);
        int iCeil = (int) Math.ceil(Math.log(((double) iZ) * 2.0d) / dLog);
        np3 np3Var = new np3(op3Var.f());
        int i2 = 8;
        np3Var.p(op3Var.g() * 8);
        float[] fArr2 = new float[iZ2 * 5];
        int[] iArr = new int[5];
        int i3 = 0;
        int i4 = 0;
        while (i3 < iZ2) {
            yy3$a yy3_a2 = yy3_a;
            int i5 = 0;
            while (i5 < 5) {
                int iB = iArr[i5] + b(np3Var.h(iCeil));
                if (iB >= iZ || iB < 0) {
                    return yy3_a2;
                }
                fArr2[i4] = fArr[iB];
                iArr[i5] = iB;
                i5++;
                i4++;
            }
            i3++;
            yy3_a = yy3_a2;
        }
        yy3$a yy3_a3 = yy3_a;
        np3Var.p((np3Var.e() + 7) & (-8));
        int i6 = 32;
        int iH = np3Var.h(32);
        yy3$b[] yy3_bArr = new yy3$b[iH];
        int i7 = 0;
        while (i7 < iH) {
            int iH2 = np3Var.h(i2);
            int iH3 = np3Var.h(i2);
            int iH4 = np3Var.h(i6);
            if (iH4 > 128000) {
                return yy3_a3;
            }
            int i8 = iH;
            int iCeil2 = (int) Math.ceil(Math.log(((double) iZ2) * d) / dLog);
            float[] fArr3 = new float[iH4 * 3];
            float[] fArr4 = new float[iH4 * 2];
            int i9 = 0;
            int i10 = 0;
            while (i9 < iH4) {
                int iB2 = i10 + b(np3Var.h(iCeil2));
                if (iB2 < 0 || iB2 >= iZ2) {
                    return yy3_a3;
                }
                int i11 = i9 * 3;
                int i12 = iB2 * 5;
                fArr3[i11] = fArr2[i12];
                fArr3[i11 + 1] = fArr2[i12 + 1];
                fArr3[i11 + 2] = fArr2[i12 + 2];
                int i13 = i9 * 2;
                fArr4[i13] = fArr2[i12 + 3];
                fArr4[i13 + 1] = fArr2[i12 + 4];
                i9++;
                i10 = iB2;
            }
            yy3_bArr[i7] = new yy3$b(iH2, fArr3, fArr4, iH3);
            i7++;
            iH = i8;
            i6 = 32;
            d = 2.0d;
            i2 = 8;
        }
        return new yy3$a(yy3_bArr);
    }

    public static ArrayList e(op3 op3Var) {
        if (op3Var.Q() != 0) {
            return null;
        }
        op3Var.g0(7);
        int iZ = op3Var.z();
        if (iZ == 1684433976) {
            op3 op3Var2 = new op3();
            Inflater inflater = new Inflater(true);
            try {
                if (!f85.z0(op3Var, op3Var2, inflater)) {
                    inflater.end();
                    return null;
                }
                inflater.end();
                op3Var = op3Var2;
            } catch (Throwable th) {
                inflater.end();
                throw th;
            }
        } else if (iZ != 1918990112) {
            return null;
        }
        return g(op3Var);
    }

    public static ArrayList f(op3 op3Var) {
        int iZ;
        op3Var.g0(8);
        int iG = op3Var.g();
        int iJ = op3Var.j();
        while (iG < iJ && (iZ = op3Var.z() + iG) > iG && iZ <= iJ) {
            int iZ2 = op3Var.z();
            if (iZ2 == 2037673328 || iZ2 == 1836279920) {
                op3Var.e0(iZ);
                return e(op3Var);
            }
            op3Var.f0(iZ);
            iG = iZ;
        }
        return null;
    }

    public static ArrayList g(op3 op3Var) {
        ArrayList arrayList = new ArrayList();
        int iG = op3Var.g();
        int iJ = op3Var.j();
        while (iG < iJ) {
            int iZ = op3Var.z() + iG;
            if (iZ <= iG || iZ > iJ) {
                return null;
            }
            if (op3Var.z() == 1835365224) {
                yy3$a yy3_aD = d(op3Var);
                if (yy3_aD == null) {
                    return null;
                }
                arrayList.add(yy3_aD);
            }
            op3Var.f0(iZ);
            iG = iZ;
        }
        return arrayList;
    }
}
