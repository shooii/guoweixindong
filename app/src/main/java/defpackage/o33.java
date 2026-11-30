package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import com.google.common.collect.p;
import com.google.common.collect.p$a;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class o33 {
    public static final byte[] a = {0, 0, 0, 1};
    public static final float[] b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final Object c = new Object();
    public static int[] d = new int[10];

    /* JADX WARN: Multi-variable type inference failed */
    public static o33$k A(pp3 pp3Var, o33$b o33_b) {
        int[] iArr;
        int i;
        int i2;
        o33$j o33_jY;
        int i3;
        int i4;
        int i5;
        int[] iArr2;
        p pVar;
        int i6;
        boolean[][] zArr;
        int[] iArr3;
        int i7;
        pp3Var.m(4);
        boolean zE = pp3Var.e();
        boolean zE2 = pp3Var.e();
        int iF = pp3Var.f(6);
        int i8 = iF + 1;
        int iF2 = pp3Var.f(3);
        pp3Var.m(17);
        o33$c o33_cR = r(pp3Var, true, iF2, null);
        boolean z = false;
        for (int i9 = pp3Var.e() ? 0 : iF2; i9 <= iF2; i9++) {
            pp3Var.i();
            pp3Var.i();
            pp3Var.i();
        }
        int iF3 = pp3Var.f(6);
        int i10 = pp3Var.i() + 1;
        o33$d o33_d = new o33$d(p.of(o33_cR), new int[1]);
        Object[] objArr = i8 >= 2 && i10 >= 2;
        Object[] objArr2 = zE && zE2;
        int i11 = iF3 + 1;
        Object[] objArr3 = i11 >= i8;
        if (objArr != true || objArr2 != true || objArr3 != true) {
            return new o33$k(o33_b, null, o33_d, null, null);
        }
        Class cls = Integer.TYPE;
        int[][] iArr4 = (int[][]) Array.newInstance((Class<?>) cls, i10, i11);
        int i12 = 1;
        int[] iArr5 = new int[i10];
        int[] iArr6 = new int[i10];
        iArr4[0][0] = 0;
        iArr5[0] = 1;
        iArr6[0] = 0;
        for (int i13 = 1; i13 < i10; i13++) {
            int i14 = 0;
            for (int i15 = 0; i15 <= iF3; i15++) {
                if (pp3Var.e()) {
                    iArr4[i13][i14] = i15;
                    iArr6[i13] = i15;
                    i14++;
                }
                iArr5[i13] = i14;
            }
        }
        if (pp3Var.e()) {
            pp3Var.m(64);
            if (pp3Var.e()) {
                pp3Var.i();
            }
            int i16 = pp3Var.i();
            int i17 = 0;
            while (i17 < i16) {
                pp3Var.i();
                if (i17 == 0 || pp3Var.e()) {
                    z = true;
                }
                G(pp3Var, z, iF2);
                i17++;
                z = false;
            }
        }
        if (!pp3Var.e()) {
            return new o33$k(o33_b, null, o33_d, null, null);
        }
        pp3Var.b();
        o33$c o33_cR2 = r(pp3Var, false, iF2, o33_cR);
        boolean zE3 = pp3Var.e();
        int i18 = 6;
        boolean[] zArr2 = new boolean[16];
        int i19 = 0;
        for (int i20 = 0; i20 < 16; i20++) {
            boolean zE4 = pp3Var.e();
            zArr2[i20] = zE4;
            if (zE4) {
                i19++;
            }
        }
        if (i19 == 0 || !zArr2[1]) {
            return new o33$k(o33_b, null, o33_d, null, null);
        }
        int[] iArr7 = new int[i19];
        for (int i21 = 0; i21 < i19 - (zE3 ? 1 : 0); i21++) {
            iArr7[i21] = pp3Var.f(3);
        }
        int[] iArr8 = new int[i19 + 1];
        if (zE3) {
            int i22 = 1;
            while (i22 < i19) {
                int[] iArr9 = iArr8;
                for (int i23 = 0; i23 < i22; i23++) {
                    iArr9[i22] = iArr9[i22] + iArr7[i23] + 1;
                }
                i22++;
                iArr8 = iArr9;
            }
            iArr = iArr8;
            iArr[i19] = 6;
        } else {
            iArr = iArr8;
        }
        int[][] iArr10 = (int[][]) Array.newInstance((Class<?>) cls, i8, i19);
        int[] iArr11 = new int[i8];
        iArr11[0] = 0;
        boolean zE5 = pp3Var.e();
        int i24 = 1;
        while (i24 < i8) {
            if (zE5) {
                i7 = i24;
                iArr11[i7] = pp3Var.f(i18);
            } else {
                i7 = i24;
                iArr11[i7] = i7;
            }
            if (zE3) {
                int i25 = 0;
                while (i25 < i19) {
                    int i26 = i25 + 1;
                    iArr10[i7][i25] = (iArr11[i7] & ((1 << iArr[i26]) - 1)) >> iArr[i25];
                    i25 = i26;
                }
            } else {
                int i27 = 0;
                while (i27 < i19) {
                    int i28 = i27;
                    iArr10[i7][i28] = pp3Var.f(iArr7[i27] + 1);
                    i27 = i28 + 1;
                }
            }
            i24 = i7 + 1;
            i18 = 6;
        }
        int[] iArr12 = new int[i11];
        int i29 = 1;
        int i30 = 0;
        while (i30 < i8) {
            iArr12[iArr11[i30]] = -1;
            int[] iArr13 = iArr12;
            int i31 = 0;
            int i32 = 0;
            while (i31 < 16) {
                if (zArr2[i31]) {
                    if (i31 == i12) {
                        iArr13[iArr11[i30]] = iArr10[i30][i32];
                    }
                    i32++;
                }
                i31++;
                i12 = 1;
            }
            if (i30 > 0) {
                int i33 = 0;
                while (true) {
                    if (i33 >= i30) {
                        i29++;
                        break;
                    }
                    int i34 = i33;
                    if (iArr13[iArr11[i30]] == iArr13[iArr11[i33]]) {
                        break;
                    }
                    i33 = i34 + 1;
                }
            }
            i30++;
            iArr12 = iArr13;
            i12 = 1;
        }
        int[] iArr14 = iArr12;
        int iF4 = pp3Var.f(4);
        if (i29 < 2 || iF4 == 0) {
            return new o33$k(o33_b, null, o33_d, null, null);
        }
        int[] iArr15 = new int[i29];
        for (int i35 = 0; i35 < i29; i35++) {
            iArr15[i35] = pp3Var.f(iF4);
        }
        int[] iArr16 = new int[i11];
        int i36 = 0;
        while (i36 < i8) {
            int[] iArr17 = iArr16;
            iArr17[Math.min(iArr11[i36], iF3)] = i36;
            i36++;
            iArr16 = iArr17;
        }
        int[] iArr18 = iArr16;
        p$a p_aBuilder = p.builder();
        int i37 = 0;
        while (i37 <= iF3) {
            int i38 = i29;
            int[] iArr19 = iArr6;
            int iMin = Math.min(iArr14[i37], i38 - 1);
            p_aBuilder.j(new o33$a(iArr18[i37], iMin >= 0 ? iArr15[iMin] : -1));
            i37++;
            i29 = i38;
            iArr6 = iArr19;
            iArr15 = iArr15;
        }
        int[] iArr20 = iArr6;
        p pVarN = p_aBuilder.n();
        if (((o33$a) pVarN.get(0)).b == -1) {
            return new o33$k(o33_b, null, o33_d, null, null);
        }
        int i39 = 1;
        while (true) {
            if (i39 > iF3) {
                i = -1;
                i2 = -1;
                break;
            }
            i = -1;
            if (((o33$a) pVarN.get(i39)).b != -1) {
                i2 = i39;
                break;
            }
            i39++;
        }
        if (i2 == i) {
            return new o33$k(o33_b, null, o33_d, null, null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr3 = (boolean[][]) Array.newInstance((Class<?>) cls2, i8, i8);
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i8, i8);
        int i40 = 1;
        while (i40 < i8) {
            boolean[][] zArr5 = zArr4;
            for (int i41 = 0; i41 < i40; i41++) {
                boolean[] zArr6 = zArr3[i40];
                boolean[] zArr7 = zArr5[i40];
                boolean zE6 = pp3Var.e();
                zArr7[i41] = zE6;
                zArr6[i41] = zE6;
            }
            i40++;
            zArr4 = zArr5;
        }
        boolean[][] zArr8 = zArr4;
        for (int i42 = 1; i42 < i8; i42++) {
            int i43 = 0;
            while (i43 < iF) {
                int[] iArr21 = iArr11;
                for (int i44 = 0; i44 < i42; i44++) {
                    boolean[] zArr9 = zArr8[i42];
                    if (zArr9[i44] && zArr8[i44][i43]) {
                        zArr9[i43] = true;
                        break;
                    }
                }
                i43++;
                iArr11 = iArr21;
            }
        }
        int[] iArr22 = iArr11;
        int[] iArr23 = new int[i11];
        for (int i45 = 0; i45 < i8; i45++) {
            int i46 = 0;
            for (int i47 = 0; i47 < i45; i47++) {
                i46 += zArr3[i45][i47] ? 1 : 0;
            }
            iArr23[iArr22[i45]] = i46;
        }
        int i48 = 0;
        for (int i49 = 0; i49 < i8; i49++) {
            if (iArr23[iArr22[i49]] == 0) {
                i48++;
            }
        }
        if (i48 > 1) {
            return new o33$k(o33_b, null, o33_d, null, null);
        }
        int[] iArr24 = new int[i8];
        int[] iArr25 = new int[i10];
        if (pp3Var.e()) {
            int i50 = 0;
            while (i50 < i8) {
                int i51 = i50;
                iArr24[i51] = pp3Var.f(3);
                i50 = i51 + 1;
            }
        } else {
            Arrays.fill(iArr24, 0, i8, iF2);
        }
        int i52 = 0;
        while (i52 < i10) {
            int i53 = i52;
            boolean[][] zArr10 = zArr3;
            int[] iArr26 = iArr24;
            int iMax = 0;
            for (int i54 = 0; i54 < iArr5[i53]; i54++) {
                iMax = Math.max(iMax, iArr26[((o33$a) pVarN.get(iArr4[i53][i54])).a]);
            }
            iArr25[i53] = iMax + 1;
            i52 = i53 + 1;
            iArr24 = iArr26;
            zArr3 = zArr10;
        }
        boolean[][] zArr11 = zArr3;
        if (pp3Var.e()) {
            int i55 = 0;
            while (i55 < iF) {
                int i56 = i55 + 1;
                int i57 = i56;
                while (i57 < i8) {
                    if (zArr11[i57][i55]) {
                        pp3Var.m(3);
                    }
                    i57++;
                    i55 = i55;
                }
                i55 = i56;
            }
        }
        pp3Var.l();
        int i58 = pp3Var.i() + 1;
        p$a p_aBuilder2 = p.builder();
        p_aBuilder2.j(o33_cR);
        if (i58 > 1) {
            p_aBuilder2.j(o33_cR2);
            for (int i59 = 2; i59 < i58; i59++) {
                o33_cR2 = r(pp3Var, pp3Var.e(), iF2, o33_cR2);
                p_aBuilder2.j(o33_cR2);
            }
        }
        p pVarN2 = p_aBuilder2.n();
        int i60 = pp3Var.i() + i10;
        if (i60 > i10) {
            return new o33$k(o33_b, null, o33_d, null, null);
        }
        int iF5 = pp3Var.f(2);
        boolean[][] zArr12 = (boolean[][]) Array.newInstance((Class<?>) cls2, i60, i11);
        int[] iArr27 = new int[i60];
        int i61 = 0;
        int[] iArr28 = new int[i60];
        int i62 = 0;
        while (i62 < i10) {
            iArr27[i62] = i61;
            iArr28[i62] = iArr20[i62];
            if (iF5 == 0) {
                i6 = i62;
                zArr = zArr12;
                pVar = pVarN2;
                iArr3 = iArr27;
                Arrays.fill(zArr12[i6], i61, iArr5[i6], true);
                iArr3[i6] = iArr5[i6];
            } else {
                pVar = pVarN2;
                i6 = i62;
                zArr = zArr12;
                iArr3 = iArr27;
                if (iF5 == 1) {
                    int i63 = iArr20[i6];
                    for (int i64 = 0; i64 < iArr5[i6]; i64++) {
                        zArr[i6][i64] = iArr4[i6][i64] == i63;
                    }
                    iArr3[i6] = 1;
                } else {
                    i61 = 0;
                    zArr[0][0] = true;
                    iArr3[0] = 1;
                }
                i62 = i6 + 1;
                zArr12 = zArr;
                iArr27 = iArr3;
                pVarN2 = pVar;
            }
            i61 = 0;
            i62 = i6 + 1;
            zArr12 = zArr;
            iArr27 = iArr3;
            pVarN2 = pVar;
        }
        p pVar2 = pVarN2;
        boolean[][] zArr13 = zArr12;
        int[] iArr29 = iArr27;
        int[] iArr30 = new int[i11];
        int i65 = 2;
        int[] iArr31 = new int[2];
        iArr31[1] = i11;
        iArr31[i61] = i60;
        boolean[][] zArr14 = (boolean[][]) Array.newInstance((Class<?>) cls2, iArr31);
        int i66 = 1;
        int i67 = 0;
        while (i66 < i60) {
            if (iF5 == i65) {
                for (int i68 = 0; i68 < iArr5[i66]; i68++) {
                    zArr13[i66][i68] = pp3Var.e();
                    int i69 = iArr29[i66];
                    boolean z2 = zArr13[i66][i68];
                    iArr29[i66] = i69 + (z2 ? 1 : 0);
                    if (z2) {
                        iArr28[i66] = iArr4[i66][i68];
                    }
                }
            }
            if (i67 == 0) {
                i3 = 0;
                if (iArr4[i66][0] == 0 && zArr13[i66][0]) {
                    for (int i70 = 1; i70 < iArr5[i66]; i70++) {
                        if (iArr4[i66][i70] == i2 && zArr13[i66][i2]) {
                            i67 = i66;
                        }
                    }
                }
            } else {
                i3 = 0;
            }
            int i71 = i3;
            while (i71 < iArr5[i66]) {
                if (i58 > 1) {
                    zArr14[i66][i71] = zArr13[i66][i71];
                    i5 = i2;
                    iArr2 = iArr30;
                    i4 = i58;
                    int iD = b31.d(i58, RoundingMode.CEILING);
                    if (!zArr14[i66][i71]) {
                        int i72 = ((o33$a) pVarN.get(iArr4[i66][i71])).a;
                        int i73 = i3;
                        while (i73 < i71) {
                            int i74 = i72;
                            if (zArr8[i74][((o33$a) pVarN.get(iArr4[i66][i73])).a]) {
                                zArr14[i66][i71] = true;
                                break;
                            }
                            i73++;
                            i72 = i74;
                        }
                    }
                    if (zArr14[i66][i71]) {
                        if (i67 <= 0 || i66 != i67) {
                            pp3Var.m(iD);
                        } else {
                            iArr2[i71] = pp3Var.f(iD);
                        }
                    }
                } else {
                    i4 = i58;
                    i5 = i2;
                    iArr2 = iArr30;
                }
                i71++;
                i2 = i5;
                iArr30 = iArr2;
                i58 = i4;
            }
            int i75 = i58;
            int i76 = i2;
            int[] iArr32 = iArr30;
            if (iArr29[i66] == 1 && iArr23[iArr28[i66]] > 0) {
                pp3Var.l();
            }
            i66++;
            i2 = i76;
            iArr30 = iArr32;
            i58 = i75;
            i65 = 2;
        }
        int[] iArr33 = iArr30;
        if (i67 == 0) {
            return new o33$k(o33_b, null, o33_d, null, null);
        }
        o33$f o33_fT = t(pp3Var, i8);
        pp3Var.m(2);
        for (int i77 = 1; i77 < i8; i77++) {
            if (iArr23[iArr22[i77]] == 0) {
                pp3Var.l();
            }
        }
        F(pp3Var, i60, iArr25, iArr5, zArr14);
        L(pp3Var, i8, zArr11);
        if (pp3Var.e()) {
            pp3Var.b();
            o33_jY = y(pp3Var, i8, i10, iArr25);
        } else {
            o33_jY = null;
        }
        return new o33$k(o33_b, pVarN, new o33$d(pVar2, iArr33), o33_fT, o33_jY);
    }

    public static o33$l B(byte[] bArr, int i, int i2) {
        return C(bArr, i + 1, i2);
    }

    public static o33$l C(byte[] bArr, int i, int i2) {
        pp3 pp3Var = new pp3(bArr, i, i2);
        int i3 = pp3Var.i();
        int i4 = pp3Var.i();
        pp3Var.l();
        return new o33$l(i3, i4, pp3Var.e());
    }

    public static o33$m D(byte[] bArr, int i, int i2) {
        return E(bArr, i + 1, i2);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:116:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:119:0x0200  */
    /* JADX WARN: Code duplicated, block: B:122:0x0209  */
    /* JADX WARN: Code duplicated, block: B:125:0x0210  */
    /* JADX WARN: Code duplicated, block: B:128:0x021c  */
    public static o33$m E(byte[] bArr, int i, int i2) {
        int i3;
        boolean zE;
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        int i8;
        float f;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean zE2;
        boolean zE3;
        int i15;
        int i16;
        pp3 pp3Var = new pp3(bArr, i, i2);
        int iF = pp3Var.f(8);
        int iF2 = pp3Var.f(8);
        int iF3 = pp3Var.f(8);
        int i17 = pp3Var.i();
        if (iF == 100 || iF == 110 || iF == 122 || iF == 244 || iF == 44 || iF == 83 || iF == 86 || iF == 118 || iF == 128 || iF == 138) {
            i3 = pp3Var.i();
            zE = i3 == 3 ? pp3Var.e() : false;
            i4 = pp3Var.i();
            int i18 = pp3Var.i();
            pp3Var.l();
            if (pp3Var.e()) {
                int i19 = i3 != 3 ? 8 : 12;
                i5 = 16;
                int i20 = 0;
                while (i20 < i19) {
                    if (pp3Var.e()) {
                        K(pp3Var, i20 < 6 ? 16 : 64);
                    }
                    i20++;
                }
            } else {
                i5 = 16;
            }
            i6 = i18;
        } else {
            i3 = 1;
            i5 = 16;
            i6 = 0;
            zE = false;
            i4 = 0;
        }
        int i21 = pp3Var.i() + 4;
        int i22 = pp3Var.i();
        if (i22 == 0) {
            i7 = pp3Var.i() + 4;
            iF = iF;
            i22 = i22;
            z = false;
        } else {
            if (i22 == 1) {
                boolean zE4 = pp3Var.e();
                pp3Var.h();
                pp3Var.h();
                long jI = pp3Var.i();
                for (int i23 = 0; i23 < jI; i23++) {
                    pp3Var.i();
                }
                z = zE4;
            } else {
                z = false;
            }
            i7 = 0;
        }
        int i24 = pp3Var.i();
        pp3Var.l();
        int i25 = pp3Var.i() + 1;
        int i26 = pp3Var.i() + 1;
        boolean zE5 = pp3Var.e();
        int i27 = (2 - (zE5 ? 1 : 0)) * i26;
        if (!zE5) {
            pp3Var.l();
        }
        pp3Var.l();
        int i28 = i25 * 16;
        int i29 = i27 * 16;
        if (pp3Var.e()) {
            int i30 = pp3Var.i();
            int i31 = pp3Var.i();
            int i32 = pp3Var.i();
            int i33 = pp3Var.i();
            if (i3 == 0) {
                i16 = 2 - (zE5 ? 1 : 0);
                i15 = 1;
            } else {
                i15 = i3 == 3 ? 1 : 2;
                i16 = (i3 == 1 ? 2 : 1) * (2 - (zE5 ? 1 : 0));
            }
            i28 -= (i30 + i31) * i15;
            i29 -= (i32 + i33) * i16;
        }
        int i34 = i28;
        int i35 = iF;
        int i36 = ((i35 == 44 || i35 == 86 || i35 == 100 || i35 == 110 || i35 == 122 || i35 == 244) && (iF2 & 16) != 0) ? 0 : i5;
        float f2 = 1.0f;
        if (pp3Var.e()) {
            if (pp3Var.e()) {
                int iF4 = pp3Var.f(8);
                if (iF4 == 255) {
                    int i37 = i5;
                    int iF5 = pp3Var.f(i37);
                    int iF6 = pp3Var.f(i37);
                    if (iF5 != 0 && iF6 != 0) {
                        f2 = iF5 / iF6;
                    }
                } else {
                    float[] fArr = b;
                    if (iF4 < fArr.length) {
                        f2 = fArr[iF4];
                    } else {
                        nn2.h("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iF4);
                    }
                }
            }
            if (pp3Var.e()) {
                pp3Var.l();
            }
            if (pp3Var.e()) {
                pp3Var.m(3);
                i13 = pp3Var.e() ? 1 : 2;
                if (pp3Var.e()) {
                    int iF7 = pp3Var.f(8);
                    int iF8 = pp3Var.f(8);
                    pp3Var.m(8);
                    int iJ = rf0.j(iF7);
                    int iK = rf0.k(iF8);
                    i14 = iJ;
                    i12 = iK;
                } else {
                    i12 = -1;
                }
                if (pp3Var.e()) {
                    pp3Var.i();
                    pp3Var.i();
                }
                if (pp3Var.e()) {
                    pp3Var.m(65);
                }
                zE2 = pp3Var.e();
                if (zE2) {
                    J(pp3Var);
                }
                zE3 = pp3Var.e();
                if (zE3) {
                    J(pp3Var);
                }
                if (zE2 || zE3) {
                    pp3Var.l();
                }
                pp3Var.l();
                if (pp3Var.e()) {
                    pp3Var.l();
                    pp3Var.i();
                    pp3Var.i();
                    pp3Var.i();
                    pp3Var.i();
                    i36 = pp3Var.i();
                    pp3Var.i();
                }
                i11 = i12;
                i10 = i13;
                i8 = i36;
                f = f2;
                i9 = i14;
            } else {
                i12 = -1;
                i13 = -1;
            }
            i14 = -1;
            if (pp3Var.e()) {
                pp3Var.i();
                pp3Var.i();
            }
            if (pp3Var.e()) {
                pp3Var.m(65);
            }
            zE2 = pp3Var.e();
            if (zE2) {
                J(pp3Var);
            }
            zE3 = pp3Var.e();
            if (zE3) {
                J(pp3Var);
            }
            if (zE2) {
                pp3Var.l();
            } else {
                pp3Var.l();
            }
            pp3Var.l();
            if (pp3Var.e()) {
                pp3Var.l();
                pp3Var.i();
                pp3Var.i();
                pp3Var.i();
                pp3Var.i();
                i36 = pp3Var.i();
                pp3Var.i();
            }
            i11 = i12;
            i10 = i13;
            i8 = i36;
            f = f2;
            i9 = i14;
        } else {
            i8 = i36;
            f = 1.0f;
            i9 = -1;
            i10 = -1;
            i11 = -1;
        }
        return new o33$m(i35, iF2, iF3, i17, i24, i34, i29, f, i4, i6, zE, zE5, i21, i22, i7, z, i9, i10, i11, i8);
    }

    public static void F(pp3 pp3Var, int i, int[] iArr, int[] iArr2, boolean[][] zArr) {
        for (int i2 = 1; i2 < i; i2++) {
            boolean zE = pp3Var.e();
            int i3 = 0;
            while (i3 < iArr[i2]) {
                if ((i3 <= 0 || !zE) ? i3 == 0 : pp3Var.e()) {
                    for (int i4 = 0; i4 < iArr2[i2]; i4++) {
                        if (zArr[i2][i4]) {
                            pp3Var.i();
                        }
                    }
                    pp3Var.i();
                    pp3Var.i();
                }
                i3++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [int] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static void G(pp3 pp3Var, boolean z, int i) {
        ?? r9;
        ?? r1;
        boolean zE;
        boolean zE2;
        if (z) {
            boolean zE3 = pp3Var.e();
            boolean zE4 = pp3Var.e();
            if (zE3 || zE4) {
                zE = pp3Var.e();
                if (zE) {
                    pp3Var.m(19);
                }
                pp3Var.m(8);
                if (zE) {
                    pp3Var.m(4);
                }
                pp3Var.m(15);
                r1 = zE4;
                r9 = zE3;
            } else {
                zE = false;
                r1 = zE4;
                r9 = zE3;
            }
        } else {
            r9 = 0;
            r1 = 0;
            zE = false;
        }
        for (int i2 = 0; i2 <= i; i2++) {
            boolean zE5 = pp3Var.e();
            if (!zE5) {
                zE5 = pp3Var.e();
            }
            if (zE5) {
                pp3Var.i();
                zE2 = false;
            } else {
                zE2 = pp3Var.e();
            }
            int i3 = !zE2 ? pp3Var.i() : 0;
            int i4 = r9 + r1;
            for (int i5 = 0; i5 < i4; i5++) {
                for (int i6 = 0; i6 <= i3; i6++) {
                    pp3Var.i();
                    pp3Var.i();
                    if (zE) {
                        pp3Var.i();
                        pp3Var.i();
                    }
                    pp3Var.l();
                }
            }
        }
    }

    public static void H(pp3 pp3Var) {
        for (int i = 0; i < 4; i++) {
            int i2 = 0;
            while (i2 < 6) {
                int i3 = 1;
                if (pp3Var.e()) {
                    int iMin = Math.min(64, 1 << ((i << 1) + 4));
                    if (i > 1) {
                        pp3Var.h();
                    }
                    for (int i4 = 0; i4 < iMin; i4++) {
                        pp3Var.h();
                    }
                } else {
                    pp3Var.i();
                }
                if (i == 3) {
                    i3 = 3;
                }
                i2 += i3;
            }
        }
    }

    public static void I(pp3 pp3Var) {
        int i = pp3Var.i();
        int[] iArr = new int[0];
        int[] iArrCopyOf = new int[0];
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < i; i4++) {
            if (i4 == 0 || !pp3Var.e()) {
                int i5 = pp3Var.i();
                int i6 = pp3Var.i();
                int[] iArr2 = new int[i5];
                int i7 = 0;
                while (i7 < i5) {
                    iArr2[i7] = (i7 > 0 ? iArr2[i7 - 1] : 0) - (pp3Var.i() + 1);
                    pp3Var.l();
                    i7++;
                }
                int[] iArr3 = new int[i6];
                int i8 = 0;
                while (i8 < i6) {
                    iArr3[i8] = (i8 > 0 ? iArr3[i8 - 1] : 0) + pp3Var.i() + 1;
                    pp3Var.l();
                    i8++;
                }
                i2 = i5;
                iArr = iArr2;
                i3 = i6;
                iArrCopyOf = iArr3;
            } else {
                int i9 = i2 + i3;
                int i10 = (1 - ((pp3Var.e() ? 1 : 0) * 2)) * (pp3Var.i() + 1);
                int i11 = i9 + 1;
                boolean[] zArr = new boolean[i11];
                for (int i12 = 0; i12 <= i9; i12++) {
                    if (pp3Var.e()) {
                        zArr[i12] = true;
                    } else {
                        zArr[i12] = pp3Var.e();
                    }
                }
                int[] iArr4 = new int[i11];
                int[] iArr5 = new int[i11];
                int i13 = 0;
                for (int i14 = i3 - 1; i14 >= 0; i14--) {
                    int i15 = iArrCopyOf[i14] + i10;
                    if (i15 < 0 && zArr[i2 + i14]) {
                        iArr4[i13] = i15;
                        i13++;
                    }
                }
                if (i10 < 0 && zArr[i9]) {
                    iArr4[i13] = i10;
                    i13++;
                }
                for (int i16 = 0; i16 < i2; i16++) {
                    int i17 = iArr[i16] + i10;
                    if (i17 < 0 && zArr[i16]) {
                        iArr4[i13] = i17;
                        i13++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i13);
                int i18 = 0;
                for (int i19 = i2 - 1; i19 >= 0; i19--) {
                    int i20 = iArr[i19] + i10;
                    if (i20 > 0 && zArr[i19]) {
                        iArr5[i18] = i20;
                        i18++;
                    }
                }
                if (i10 > 0 && zArr[i9]) {
                    iArr5[i18] = i10;
                    i18++;
                }
                for (int i21 = 0; i21 < i3; i21++) {
                    int i22 = iArrCopyOf[i21] + i10;
                    if (i22 > 0 && zArr[i2 + i21]) {
                        iArr5[i18] = i22;
                        i18++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr5, i18);
                iArr = iArrCopyOf2;
                i2 = i13;
                i3 = i18;
            }
        }
    }

    public static void J(pp3 pp3Var) {
        int i = pp3Var.i() + 1;
        pp3Var.m(8);
        for (int i2 = 0; i2 < i; i2++) {
            pp3Var.i();
            pp3Var.i();
            pp3Var.l();
        }
        pp3Var.m(20);
    }

    public static void K(pp3 pp3Var, int i) {
        int iH = 8;
        int i2 = 8;
        for (int i3 = 0; i3 < i; i3++) {
            if (iH != 0) {
                iH = ((pp3Var.h() + i2) + 256) % 256;
            }
            if (iH != 0) {
                i2 = iH;
            }
        }
    }

    public static void L(pp3 pp3Var, int i, boolean[][] zArr) {
        int i2 = pp3Var.i() + 2;
        if (pp3Var.e()) {
            pp3Var.m(i2);
        } else {
            for (int i3 = 1; i3 < i; i3++) {
                for (int i4 = 0; i4 < i3; i4++) {
                    if (zArr[i3][i4]) {
                        pp3Var.m(i2);
                    }
                }
            }
        }
        int i5 = pp3Var.i();
        for (int i6 = 1; i6 <= i5; i6++) {
            pp3Var.m(8);
        }
    }

    public static int M(byte[] bArr, int i) {
        int i2;
        synchronized (c) {
            int iG = 0;
            int i3 = 0;
            while (iG < i) {
                try {
                    iG = g(bArr, iG, i);
                    if (iG < i) {
                        int[] iArrCopyOf = d;
                        if (iArrCopyOf.length <= i3) {
                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
                            d = iArrCopyOf;
                        }
                        iArrCopyOf[i3] = iG;
                        iG += 3;
                        i3++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i2 = i - i3;
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < i3; i6++) {
                int i7 = d[i6] - i5;
                System.arraycopy(bArr, i5, bArr, i4, i7);
                int i8 = i4 + i7;
                int i9 = i8 + 1;
                bArr[i8] = 0;
                i4 = i8 + 2;
                bArr[i9] = 0;
                i5 += i7 + 3;
            }
            System.arraycopy(bArr, i5, bArr, i4, i2 - i4);
        }
        return i2;
    }

    public static int a(int i, int i2, int i3, int i4) {
        return i - ((i2 == 1 ? 2 : 1) * (i3 + i4));
    }

    public static int b(int i, int i2, int i3, int i4) {
        int i5 = 2;
        if (i2 != 1 && i2 != 2) {
            i5 = 1;
        }
        return i - (i5 * (i3 + i4));
    }

    public static void c(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static String d(pp3 pp3Var) {
        pp3Var.m(4);
        int iF = pp3Var.f(3);
        pp3Var.l();
        o33$c o33_cR = r(pp3Var, true, iF, null);
        return zc0.i(o33_cR.a, o33_cR.b, o33_cR.c, o33_cR.d, o33_cR.e, o33_cR.f);
    }

    public static int e(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        fw3.s(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            c(zArr);
            return i - 3;
        }
        if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            c(zArr);
            return i - 2;
        }
        if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
            c(zArr);
            return i - 1;
        }
        int i4 = i2 - 1;
        int i5 = i + 2;
        while (i5 < i4) {
            byte b2 = bArr[i5];
            if ((b2 & Command.INFO_DEVICE_CAPABILITIES) == 0) {
                int i6 = i5 - 2;
                if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && b2 == 1) {
                    c(zArr);
                    return i6;
                }
                i5 -= 2;
            }
            i5 += 3;
        }
        zArr[0] = i3 <= 2 ? !(i3 != 2 ? !(zArr[1] && bArr[i4] == 1) : !(zArr[2] && bArr[i2 + (-2)] == 0 && bArr[i4] == 1)) : bArr[i2 + (-3)] == 0 && bArr[i2 + (-2)] == 0 && bArr[i4] == 1;
        zArr[1] = i3 <= 1 ? zArr[2] && bArr[i4] == 0 : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
        zArr[2] = bArr[i4] == 0;
        return i2;
    }

    public static p f(byte[] bArr) {
        boolean[] zArr = new boolean[3];
        p$a p_aBuilder = p.builder();
        int i = 0;
        while (i < bArr.length) {
            int iE = e(bArr, i, bArr.length, zArr);
            if (iE != bArr.length) {
                p_aBuilder.j(Integer.valueOf(iE));
            }
            i = iE + 3;
        }
        return p_aBuilder.n();
    }

    public static int g(byte[] bArr, int i, int i2) {
        while (i < i2 - 2) {
            if (bArr[i] == 0 && bArr[i + 1] == 0 && bArr[i + 2] == 3) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static String h(List list) {
        for (int i = 0; i < list.size(); i++) {
            byte[] bArr = (byte[]) list.get(i);
            int length = bArr.length;
            if (length > 3) {
                p pVarF = f(bArr);
                for (int i2 = 0; i2 < pVarF.size(); i2++) {
                    if (((Integer) pVarF.get(i2)).intValue() + 3 < length) {
                        pp3 pp3Var = new pp3(bArr, ((Integer) pVarF.get(i2)).intValue() + 3, length);
                        o33$b o33_bQ = q(pp3Var);
                        if (o33_bQ.a == 33 && o33_bQ.b == 0) {
                            return d(pp3Var);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static int i(byte[] bArr, int i) {
        return (bArr[i + 3] & 126) >> 1;
    }

    public static String j(zr1 zr1Var) {
        String str;
        if (Objects.equals(zr1Var.o, "video/dolby-vision") && (str = zr1Var.k) != null) {
            if (str.startsWith("dva1") || zr1Var.k.startsWith("dvav")) {
                return "video/avc";
            }
            if (zr1Var.k.startsWith("dvh1") || zr1Var.k.startsWith("dvhe")) {
                return "video/hevc";
            }
        }
        return zr1Var.o;
    }

    public static int k(byte[] bArr, int i) {
        return bArr[i + 3] & Command.INFO_BASS_ENGINE_VALUE;
    }

    public static boolean l(byte[] bArr, int i, int i2, zr1 zr1Var) {
        if (Objects.equals(zr1Var.o, "video/avc")) {
            return m(bArr[i]);
        }
        if (Objects.equals(zr1Var.o, "video/hevc")) {
            return n(bArr, i, i2, zr1Var);
        }
        return true;
    }

    public static boolean m(byte b2) {
        if (((b2 & 96) >> 5) != 0) {
            return true;
        }
        int i = b2 & Command.INFO_BASS_ENGINE_VALUE;
        return (i == 1 || i == 9 || i == 14) ? false : true;
    }

    public static boolean n(byte[] bArr, int i, int i2, zr1 zr1Var) {
        o33$b o33_bQ = q(new pp3(bArr, i, i2 + i));
        int i3 = o33_bQ.a;
        if (i3 == 35) {
            return false;
        }
        return (i3 <= 14 && i3 % 2 == 0 && o33_bQ.c == zr1Var.F - 1) ? false : true;
    }

    public static boolean o(zr1 zr1Var, byte b2) {
        String strJ = j(zr1Var);
        return (Objects.equals(strJ, "video/avc") && (b2 & Command.INFO_BASS_ENGINE_VALUE) == 6) || (Objects.equals(strJ, "video/hevc") && ((b2 & 126) >> 1) == 39);
    }

    public static int p(zr1 zr1Var) {
        String strJ = j(zr1Var);
        if (Objects.equals(strJ, "video/avc")) {
            return 1;
        }
        return Objects.equals(strJ, "video/hevc") ? 2 : 0;
    }

    public static o33$b q(pp3 pp3Var) {
        pp3Var.l();
        return new o33$b(pp3Var.f(6), pp3Var.f(6), pp3Var.f(3) - 1);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e A[SYNTHETIC] */
    public static o33$c r(pp3 pp3Var, boolean z, int i, o33$c o33_c) {
        int[] iArr;
        int i2;
        boolean z2;
        int i3;
        int i4;
        boolean zE;
        int iF;
        int i5;
        int i6;
        int[] iArr2 = new int[6];
        if (!z) {
            if (o33_c != null) {
                int i7 = o33_c.a;
                zE = o33_c.b;
                iF = o33_c.c;
                i5 = o33_c.d;
                iArr2 = o33_c.e;
                i2 = i7;
            } else {
                iArr = iArr2;
                i2 = 0;
                z2 = false;
                i3 = 0;
                i4 = 0;
            }
            int iF2 = pp3Var.f(8);
            i6 = 0;
            for (int i8 = 0; i8 < i; i8++) {
                if (pp3Var.e()) {
                    i6 += 88;
                }
                if (pp3Var.e()) {
                    i6 += 8;
                }
            }
            pp3Var.m(i6);
            if (i > 0) {
                pp3Var.m((8 - i) * 2);
            }
            return new o33$c(i2, z2, i3, i4, iArr, iF2);
        }
        int iF3 = pp3Var.f(2);
        zE = pp3Var.e();
        iF = pp3Var.f(5);
        i5 = 0;
        for (int i9 = 0; i9 < 32; i9++) {
            if (pp3Var.e()) {
                i5 |= 1 << i9;
            }
        }
        for (int i10 = 0; i10 < 6; i10++) {
            iArr2[i10] = pp3Var.f(8);
        }
        i2 = iF3;
        iArr = iArr2;
        z2 = zE;
        i3 = iF;
        i4 = i5;
        int iF4 = pp3Var.f(8);
        i6 = 0;
        while (i8 < i) {
            if (pp3Var.e()) {
                i6 += 88;
            }
            if (pp3Var.e()) {
                i6 += 8;
            }
        }
        pp3Var.m(i6);
        if (i > 0) {
            pp3Var.m((8 - i) * 2);
        }
        return new o33$c(i2, z2, i3, i4, iArr, iF4);
    }

    public static o33$e s(pp3 pp3Var) {
        int i;
        int i2;
        int iF;
        int iF2 = pp3Var.f(16);
        int iF3 = pp3Var.f(16);
        if (pp3Var.e()) {
            int iF4 = pp3Var.f(2);
            if (iF4 == 3) {
                pp3Var.l();
            }
            int iF5 = pp3Var.f(4);
            iF = pp3Var.f(4);
            i2 = iF5;
            i = iF4;
        } else {
            i = 0;
            i2 = 0;
            iF = 0;
        }
        if (pp3Var.e()) {
            int i3 = pp3Var.i();
            int i4 = pp3Var.i();
            int i5 = pp3Var.i();
            int i6 = pp3Var.i();
            iF2 = b(iF2, i, i3, i4);
            iF3 = a(iF3, i, i5, i6);
        }
        return new o33$e(i, i2, iF, iF2, iF3);
    }

    public static o33$f t(pp3 pp3Var, int i) {
        int i2 = pp3Var.i();
        int i3 = i2 + 1;
        p$a p_aBuilderWithExpectedSize = p.builderWithExpectedSize(i3);
        int[] iArr = new int[i];
        for (int i4 = 0; i4 < i3; i4++) {
            p_aBuilderWithExpectedSize.j(s(pp3Var));
        }
        int i5 = 1;
        if (i3 <= 1 || !pp3Var.e()) {
            while (i5 < i) {
                iArr[i5] = Math.min(i5, i2);
                i5++;
            }
        } else {
            int iD = b31.d(i3, RoundingMode.CEILING);
            while (i5 < i) {
                iArr[i5] = pp3Var.f(iD);
                i5++;
            }
        }
        return new o33$f(p_aBuilderWithExpectedSize.n(), iArr);
    }

    public static o33$g u(byte[] bArr, int i, int i2) {
        byte b2;
        int i3 = i + 2;
        int i4 = i2 - 1;
        while (true) {
            b2 = bArr[i4];
            if (b2 != 0 || i4 <= i3) {
                break;
            }
            i4--;
        }
        if (b2 != 0 && i4 > i3) {
            pp3 pp3Var = new pp3(bArr, i3, i4 + 1);
            while (pp3Var.c(16)) {
                int iF = pp3Var.f(8);
                int i5 = 0;
                while (iF == 255) {
                    i5 += BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
                    iF = pp3Var.f(8);
                }
                int i6 = i5 + iF;
                int iF2 = pp3Var.f(8);
                int i7 = 0;
                while (iF2 == 255) {
                    i7 += BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
                    iF2 = pp3Var.f(8);
                }
                int i8 = i7 + iF2;
                if (i8 == 0 || !pp3Var.c(i8)) {
                    break;
                }
                if (i6 == 176) {
                    int i9 = pp3Var.i();
                    boolean zE = pp3Var.e();
                    int i10 = zE ? pp3Var.i() : 0;
                    int i11 = pp3Var.i();
                    int i12 = -1;
                    int i13 = -1;
                    int iF3 = -1;
                    int iF4 = -1;
                    int i14 = -1;
                    int iF5 = -1;
                    for (int i15 = 0; i15 <= i11; i15++) {
                        i12 = pp3Var.i();
                        i13 = pp3Var.i();
                        iF3 = pp3Var.f(6);
                        if (iF3 == 63) {
                            return null;
                        }
                        iF4 = pp3Var.f(iF3 == 0 ? Math.max(0, i9 - 30) : Math.max(0, (iF3 + i9) - 31));
                        if (zE) {
                            int iF6 = pp3Var.f(6);
                            if (iF6 == 63) {
                                return null;
                            }
                            i14 = iF6;
                            iF5 = pp3Var.f(iF6 == 0 ? Math.max(0, i10 - 30) : Math.max(0, (iF6 + i10) - 31));
                        }
                        if (pp3Var.e()) {
                            pp3Var.m(10);
                        }
                    }
                    return new o33$g(i9, i10, i11 + 1, i12, i13, iF3, iF4, i14, iF5);
                }
                pp3Var.m(i8 * 8);
            }
        }
        return null;
    }

    public static o33$h v(byte[] bArr, int i, int i2, o33$k o33_k) {
        return w(bArr, i + 2, i2, q(new pp3(bArr, i, i2)), o33_k);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d5  */
    public static o33$h w(byte[] bArr, int i, int i2, o33$b o33_b, o33$k o33_k) {
        int i3;
        int iA;
        int iB;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int iMax;
        float f;
        int i10;
        int i11;
        int i12;
        int i13;
        o33$j o33_j;
        int i14;
        int iJ;
        int iK;
        o33$f o33_f;
        pp3 pp3Var = new pp3(bArr, i, i2);
        pp3Var.m(4);
        int iF = pp3Var.f(3);
        boolean z = o33_b.b != 0 && iF == 7;
        int i15 = (o33_k == null || o33_k.b.isEmpty()) ? 0 : ((o33$a) o33_k.b.get(Math.min(o33_b.b, o33_k.b.size() - 1))).a;
        o33$c o33_cR = null;
        if (!z) {
            pp3Var.l();
            o33_cR = r(pp3Var, true, iF, null);
        } else if (o33_k != null) {
            o33$d o33_d = o33_k.c;
            int i16 = o33_d.b[i15];
            if (o33_d.a.size() > i16) {
                o33_cR = (o33$c) o33_k.c.a.get(i16);
            }
        }
        int i17 = pp3Var.i();
        if (z) {
            int iF2 = pp3Var.e() ? pp3Var.f(8) : -1;
            if (o33_k == null || (o33_f = o33_k.d) == null) {
                i6 = 0;
                i5 = 0;
                i8 = 0;
                i9 = 0;
                i4 = 0;
                i3 = 0;
                i7 = 0;
            } else {
                if (iF2 == -1) {
                    iF2 = o33_f.b[i15];
                }
                if (iF2 == -1 || o33_f.a.size() <= iF2) {
                    i6 = 0;
                    i5 = 0;
                    i8 = 0;
                    i9 = 0;
                    i4 = 0;
                    i3 = 0;
                    i7 = 0;
                } else {
                    o33$e o33_e = (o33$e) o33_k.d.a.get(iF2);
                    i3 = o33_e.a;
                    i7 = o33_e.d;
                    i5 = o33_e.e;
                    i8 = o33_e.b;
                    i4 = o33_e.c;
                    i6 = i5;
                    i9 = i7;
                }
            }
        } else {
            i3 = pp3Var.i();
            if (i3 == 3) {
                pp3Var.l();
            }
            int i18 = pp3Var.i();
            int i19 = pp3Var.i();
            if (pp3Var.e()) {
                int i20 = pp3Var.i();
                int i21 = pp3Var.i();
                int i22 = pp3Var.i();
                int i23 = pp3Var.i();
                iB = b(i18, i3, i20, i21);
                iA = a(i19, i3, i22, i23);
            } else {
                iA = i19;
                iB = i18;
            }
            int i24 = pp3Var.i();
            i4 = pp3Var.i();
            i5 = iA;
            i6 = i19;
            i7 = iB;
            i8 = i24;
            i9 = i18;
        }
        int i25 = pp3Var.i();
        if (z) {
            iMax = -1;
        } else {
            int i26 = pp3Var.e() ? 0 : iF;
            iMax = -1;
            while (i26 <= iF) {
                pp3Var.i();
                iMax = Math.max(pp3Var.i(), iMax);
                pp3Var.i();
                i26++;
                i6 = i6;
            }
        }
        int i27 = i6;
        pp3Var.i();
        pp3Var.i();
        pp3Var.i();
        pp3Var.i();
        pp3Var.i();
        pp3Var.i();
        if (pp3Var.e()) {
            if (z ? pp3Var.e() : false) {
                pp3Var.m(6);
            } else if (pp3Var.e()) {
                H(pp3Var);
            }
        }
        int i28 = 2;
        pp3Var.m(2);
        if (pp3Var.e()) {
            pp3Var.m(8);
            pp3Var.i();
            pp3Var.i();
            pp3Var.l();
        }
        I(pp3Var);
        if (pp3Var.e()) {
            int i29 = pp3Var.i();
            int i30 = 0;
            while (i30 < i29) {
                pp3Var.m(i25 + 5);
                i30++;
                i28 = 2;
            }
        }
        pp3Var.m(i28);
        if (pp3Var.e()) {
            if (pp3Var.e()) {
                int iF3 = pp3Var.f(8);
                if (iF3 == 255) {
                    int iF4 = pp3Var.f(16);
                    int iF5 = pp3Var.f(16);
                    if (iF4 == 0 || iF5 == 0) {
                        f = 1.0f;
                    } else {
                        f = iF4 / iF5;
                    }
                } else {
                    float[] fArr = b;
                    if (iF3 < fArr.length) {
                        f = fArr[iF3];
                    } else {
                        nn2.h("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iF3);
                        f = 1.0f;
                    }
                }
            } else {
                f = 1.0f;
            }
            if (pp3Var.e()) {
                pp3Var.l();
            }
            if (pp3Var.e()) {
                pp3Var.m(3);
                i13 = pp3Var.e() ? 1 : 2;
                if (pp3Var.e()) {
                    int iF6 = pp3Var.f(8);
                    int iF7 = pp3Var.f(8);
                    pp3Var.m(8);
                    iJ = rf0.j(iF6);
                    iK = rf0.k(iF7);
                } else {
                    iJ = -1;
                    iK = -1;
                }
            } else if (o33_k == null || (o33_j = o33_k.e) == null || o33_j.a.size() <= (i14 = o33_j.b[i15])) {
                i13 = -1;
                iJ = -1;
                iK = -1;
            } else {
                o33$i o33_i = (o33$i) o33_k.e.a.get(i14);
                iJ = o33_i.a;
                int i31 = o33_i.b;
                iK = o33_i.c;
                i13 = i31;
            }
            if (pp3Var.e()) {
                pp3Var.i();
                pp3Var.i();
            }
            pp3Var.l();
            if (pp3Var.e()) {
                i5 *= 2;
            }
            i12 = iK;
            i11 = i13;
            i10 = iJ;
        } else {
            f = 1.0f;
            i10 = -1;
            i11 = -1;
            i12 = -1;
        }
        return new o33$h(o33_b, iF, o33_cR, i3, i8, i4, i17, i7, i5, i9, i27, f, iMax, i10, i11, i12);
    }

    public static o33$i x(pp3 pp3Var) {
        pp3Var.m(3);
        int i = pp3Var.e() ? 1 : 2;
        int iJ = rf0.j(pp3Var.f(8));
        int iK = rf0.k(pp3Var.f(8));
        pp3Var.m(8);
        return new o33$i(iJ, i, iK);
    }

    public static o33$j y(pp3 pp3Var, int i, int i2, int[] iArr) {
        if (!pp3Var.e() ? pp3Var.e() : true) {
            pp3Var.l();
        }
        boolean zE = pp3Var.e();
        boolean zE2 = pp3Var.e();
        if (zE || zE2) {
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < iArr[i3]; i4++) {
                    boolean zE3 = zE ? pp3Var.e() : false;
                    boolean zE4 = zE2 ? pp3Var.e() : false;
                    if (zE3) {
                        pp3Var.m(32);
                    }
                    if (zE4) {
                        pp3Var.m(18);
                    }
                }
            }
        }
        boolean zE5 = pp3Var.e();
        int iF = zE5 ? pp3Var.f(4) + 1 : i;
        p$a p_aBuilderWithExpectedSize = p.builderWithExpectedSize(iF);
        int[] iArr2 = new int[i];
        for (int i5 = 0; i5 < iF; i5++) {
            p_aBuilderWithExpectedSize.j(x(pp3Var));
        }
        if (zE5 && iF > 1) {
            for (int i6 = 0; i6 < i; i6++) {
                iArr2[i6] = pp3Var.f(4);
            }
        }
        return new o33$j(p_aBuilderWithExpectedSize.n(), iArr2);
    }

    public static o33$k z(byte[] bArr, int i, int i2) {
        pp3 pp3Var = new pp3(bArr, i, i2);
        return A(pp3Var, q(pp3Var));
    }
}
