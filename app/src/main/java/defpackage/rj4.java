package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class rj4 {
    public static final int[] a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    public static boolean a(int i, boolean z) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        if (i == 1751476579 && z) {
            return true;
        }
        for (int i2 : a) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static qj4 b(od1 od1Var) {
        return c(od1Var, true, false);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0173  */
    /* JADX WARN: Code duplicated, block: B:103:0x0176 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:94:0x0167  */
    /* JADX WARN: Code duplicated, block: B:96:0x016a  */
    /* JADX WARN: Code duplicated, block: B:98:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0170  */
    /* JADX WARN: Multi-variable type inference failed */
    public static qj4 c(od1 od1Var, boolean z, boolean z2) {
        qj4 qj4Var;
        int i;
        long J;
        int i2;
        long j;
        int i3;
        int[] iArr;
        long jC = od1Var.c();
        long j2 = -1;
        int i4 = (jC > (-1L) ? 1 : (jC == (-1L) ? 0 : -1));
        long j3 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        if (i4 != 0 && jC <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j3 = jC;
        }
        int i5 = (int) j3;
        op3 op3Var = new op3(64);
        int i6 = 0;
        int i7 = 0;
        boolean z3 = false;
        while (true) {
            if (i7 < i5) {
                op3Var.b0(8);
                boolean z4 = true;
                if (od1Var.e(op3Var.f(), i6, 8, true)) {
                    long jS = op3Var.S();
                    int iZ = op3Var.z();
                    if (jS == 1) {
                        j2 = j2;
                        od1Var.o(op3Var.f(), 8, 8);
                        i2 = 16;
                        op3Var.e0(16);
                        J = op3Var.J();
                    } else {
                        j2 = j2;
                        if (jS == 0) {
                            long jC2 = od1Var.c();
                            if (jC2 != j2) {
                                jS = (jC2 - od1Var.j()) + 8;
                            }
                        }
                        J = jS;
                        i2 = 8;
                    }
                    long j4 = i2;
                    if (J < j4) {
                        qj4Var = null;
                        if (iZ != 1718773093 || i2 != 8) {
                            return new cf(iZ, J, i2);
                        }
                        J = j4;
                    } else {
                        qj4Var = null;
                    }
                    int i8 = i7 + i2;
                    if (iZ == 1836019574) {
                        i5 += (int) J;
                        if (i4 != 0 && i5 > jC) {
                            i5 = (int) jC;
                        }
                        i7 = i8;
                        i6 = 0;
                    } else {
                        if (iZ == 1953653099 || iZ == 1835297121 || iZ == 1835626086) {
                            j = jC;
                            i3 = 0;
                            i7 = i8;
                        } else if (iZ == 1836019558 || iZ == 1836475768) {
                            i = 1;
                        } else {
                            if (iZ == 1835295092) {
                                z3 = true;
                            }
                            if (iZ != 1937007212 || J <= 1000000) {
                                j = jC;
                                if ((((long) i8) + J) - j4 < i5) {
                                    int i9 = (int) (J - j4);
                                    i7 = i8 + i9;
                                    if (iZ != 1718909296) {
                                        i3 = 0;
                                        if (i9 != 0) {
                                            od1Var.k(i9);
                                        }
                                    } else {
                                        if (i9 < 8) {
                                            return new cf(iZ, i9, 8);
                                        }
                                        op3Var.b0(i9);
                                        i3 = 0;
                                        od1Var.o(op3Var.f(), 0, i9);
                                        int iZ2 = op3Var.z();
                                        if (a(iZ2, z2)) {
                                            z3 = true;
                                        }
                                        op3Var.g0(4);
                                        int iA = op3Var.a() / 4;
                                        if (!z3 && iA > 0) {
                                            iArr = new int[iA];
                                            int i10 = 0;
                                            while (true) {
                                                if (i10 >= iA) {
                                                    z4 = z3;
                                                    break;
                                                }
                                                int iZ3 = op3Var.z();
                                                iArr[i10] = iZ3;
                                                if (a(iZ3, z2)) {
                                                    break;
                                                }
                                                i10++;
                                            }
                                        } else {
                                            z4 = z3;
                                            iArr = qj4Var;
                                        }
                                        if (!z4) {
                                            return new n65(iZ2, iArr);
                                        }
                                        z3 = z4;
                                    }
                                }
                            }
                            i = 0;
                        }
                        i6 = i3;
                        jC = j;
                    }
                }
                if (!z3) {
                    return u43.a;
                }
                if (z != i) {
                    return i != 0 ? t82.b : t82.c;
                }
                return qj4Var;
            }
            qj4Var = null;
            i = i6;
            if (!z3) {
                return u43.a;
            }
            if (z != i) {
                if (i != 0) {
                }
            }
            return qj4Var;
        }
    }

    public static qj4 d(od1 od1Var, boolean z) {
        return c(od1Var, false, z);
    }
}
