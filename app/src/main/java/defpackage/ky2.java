package defpackage;

import com.bluetrum.utils.BluetoothUtils;
import com.google.common.collect.p;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ky2 {
    public static xf0 a(int i, op3 op3Var) {
        int iZ = op3Var.z();
        if (op3Var.z() == 1684108385) {
            op3Var.g0(8);
            String strL = op3Var.L(iZ - 16);
            return new xf0("und", strL, strL);
        }
        nn2.h("MetadataUtil", "Failed to parse comment attribute: " + f23.a(i));
        return null;
    }

    public static ab b(op3 op3Var) {
        String str;
        int iZ = op3Var.z();
        if (op3Var.z() != 1684108385) {
            nn2.h("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iP = st.p(op3Var.z());
        if (iP == 13) {
            str = "image/jpeg";
        } else {
            str = iP == 14 ? "image/png" : null;
        }
        if (str == null) {
            nn2.h("MetadataUtil", "Unrecognized cover art flags: " + iP);
            return null;
        }
        op3Var.g0(4);
        int i = iZ - 16;
        byte[] bArr = new byte[i];
        op3Var.u(bArr, 0, i);
        return new ab(str, null, 3, bArr);
    }

    public static wx2$a c(op3 op3Var) {
        int iG = op3Var.g() + op3Var.z();
        int iZ = op3Var.z();
        int i = (iZ >> 24) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
        try {
            if (i == 169 || i == 253) {
                int i2 = 16777215 & iZ;
                if (i2 == 6516084) {
                    xf0 xf0VarA = a(iZ, op3Var);
                    op3Var.f0(iG);
                    return xf0VarA;
                }
                if (i2 == 7233901 || i2 == 7631467) {
                    mx4 mx4VarJ = j(iZ, "TIT2", op3Var);
                    op3Var.f0(iG);
                    return mx4VarJ;
                }
                if (i2 == 6516589 || i2 == 7828084) {
                    mx4 mx4VarJ2 = j(iZ, "TCOM", op3Var);
                    op3Var.f0(iG);
                    return mx4VarJ2;
                }
                if (i2 == 6578553) {
                    mx4 mx4VarJ3 = j(iZ, "TDRC", op3Var);
                    op3Var.f0(iG);
                    return mx4VarJ3;
                }
                if (i2 == 4280916) {
                    mx4 mx4VarJ4 = j(iZ, "TPE1", op3Var);
                    op3Var.f0(iG);
                    return mx4VarJ4;
                }
                if (i2 == 7630703) {
                    mx4 mx4VarJ5 = j(iZ, "TSSE", op3Var);
                    op3Var.f0(iG);
                    return mx4VarJ5;
                }
                if (i2 == 6384738) {
                    mx4 mx4VarJ6 = j(iZ, "TALB", op3Var);
                    op3Var.f0(iG);
                    return mx4VarJ6;
                }
                if (i2 == 7108978) {
                    mx4 mx4VarJ7 = j(iZ, "USLT", op3Var);
                    op3Var.f0(iG);
                    return mx4VarJ7;
                }
                if (i2 == 6776174) {
                    mx4 mx4VarJ8 = j(iZ, "TCON", op3Var);
                    op3Var.f0(iG);
                    return mx4VarJ8;
                }
                if (i2 == 6779504) {
                    mx4 mx4VarJ9 = j(iZ, "TIT1", op3Var);
                    op3Var.f0(iG);
                    return mx4VarJ9;
                }
                if (i2 == 7173742) {
                    mx4 mx4VarJ10 = j(iZ, "MVNM", op3Var);
                    op3Var.f0(iG);
                    return mx4VarJ10;
                }
                if (i2 == 7173737) {
                    s52 s52VarF = f(iZ, "MVIN", op3Var, true, false);
                    op3Var.f0(iG);
                    return s52VarF;
                }
            } else {
                if (iZ == 1735291493) {
                    mx4 mx4VarI = i(op3Var);
                    op3Var.f0(iG);
                    return mx4VarI;
                }
                if (iZ == 1684632427) {
                    mx4 mx4VarD = d(iZ, "TPOS", op3Var);
                    op3Var.f0(iG);
                    return mx4VarD;
                }
                if (iZ == 1953655662) {
                    mx4 mx4VarD2 = d(iZ, "TRCK", op3Var);
                    op3Var.f0(iG);
                    return mx4VarD2;
                }
                if (iZ == 1953329263) {
                    s52 s52VarF2 = f(iZ, "TBPM", op3Var, true, false);
                    op3Var.f0(iG);
                    return s52VarF2;
                }
                if (iZ == 1668311404) {
                    s52 s52VarF3 = f(iZ, "TCMP", op3Var, true, true);
                    op3Var.f0(iG);
                    return s52VarF3;
                }
                if (iZ == 1668249202) {
                    ab abVarB = b(op3Var);
                    op3Var.f0(iG);
                    return abVarB;
                }
                if (iZ == 1631670868) {
                    mx4 mx4VarJ11 = j(iZ, "TPE2", op3Var);
                    op3Var.f0(iG);
                    return mx4VarJ11;
                }
                if (iZ == 1936682605) {
                    mx4 mx4VarJ12 = j(iZ, "TSOT", op3Var);
                    op3Var.f0(iG);
                    return mx4VarJ12;
                }
                if (iZ == 1936679276) {
                    mx4 mx4VarJ13 = j(iZ, "TSOA", op3Var);
                    op3Var.f0(iG);
                    return mx4VarJ13;
                }
                if (iZ == 1936679282) {
                    mx4 mx4VarJ14 = j(iZ, "TSOP", op3Var);
                    op3Var.f0(iG);
                    return mx4VarJ14;
                }
                if (iZ == 1936679265) {
                    mx4 mx4VarJ15 = j(iZ, "TSO2", op3Var);
                    op3Var.f0(iG);
                    return mx4VarJ15;
                }
                if (iZ == 1936679791) {
                    mx4 mx4VarJ16 = j(iZ, "TSOC", op3Var);
                    op3Var.f0(iG);
                    return mx4VarJ16;
                }
                if (iZ == 1920233063) {
                    s52 s52VarF4 = f(iZ, "ITUNESADVISORY", op3Var, false, false);
                    op3Var.f0(iG);
                    return s52VarF4;
                }
                if (iZ == 1885823344) {
                    s52 s52VarF5 = f(iZ, "ITUNESGAPLESS", op3Var, false, true);
                    op3Var.f0(iG);
                    return s52VarF5;
                }
                if (iZ == 1936683886) {
                    mx4 mx4VarJ17 = j(iZ, "TVSHOWSORT", op3Var);
                    op3Var.f0(iG);
                    return mx4VarJ17;
                }
                if (iZ == 1953919848) {
                    mx4 mx4VarJ18 = j(iZ, "TVSHOW", op3Var);
                    op3Var.f0(iG);
                    return mx4VarJ18;
                }
                if (iZ == 757935405) {
                    s52 s52VarG = g(op3Var, iG);
                    op3Var.f0(iG);
                    return s52VarG;
                }
            }
            nn2.b("MetadataUtil", "Skipped unknown metadata entry: " + f23.a(iZ));
            op3Var.f0(iG);
            return null;
        } catch (Throwable th) {
            op3Var.f0(iG);
            throw th;
        }
    }

    public static mx4 d(int i, String str, op3 op3Var) {
        int iZ = op3Var.z();
        if (op3Var.z() == 1684108385 && iZ >= 22) {
            op3Var.g0(10);
            int iY = op3Var.Y();
            if (iY > 0) {
                String str2 = "" + iY;
                int iY2 = op3Var.Y();
                if (iY2 > 0) {
                    str2 = str2 + "/" + iY2;
                }
                return new mx4(str, null, p.of(str2));
            }
        }
        nn2.h("MetadataUtil", "Failed to parse index/count attribute: " + f23.a(i));
        return null;
    }

    public static int e(op3 op3Var) {
        int iZ = op3Var.z();
        if (op3Var.z() == 1684108385) {
            op3Var.g0(8);
            int i = iZ - 16;
            if (i == 1) {
                return op3Var.Q();
            }
            if (i == 2) {
                return op3Var.Y();
            }
            if (i == 3) {
                return op3Var.T();
            }
            if (i == 4 && (op3Var.q() & 128) == 0) {
                return op3Var.U();
            }
        }
        nn2.h("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static s52 f(int i, String str, op3 op3Var, boolean z, boolean z2) {
        int iE = e(op3Var);
        if (z2) {
            iE = Math.min(1, iE);
        }
        if (iE >= 0) {
            return z ? new mx4(str, null, p.of(Integer.toString(iE))) : new xf0("und", str, Integer.toString(iE));
        }
        nn2.h("MetadataUtil", "Failed to parse uint8 attribute: " + f23.a(i));
        return null;
    }

    public static s52 g(op3 op3Var, int i) {
        String strL = null;
        String strL2 = null;
        int i2 = -1;
        int i3 = -1;
        while (op3Var.g() < i) {
            int iG = op3Var.g();
            int iZ = op3Var.z();
            int iZ2 = op3Var.z();
            op3Var.g0(4);
            if (iZ2 == 1835360622) {
                strL = op3Var.L(iZ - 12);
            } else if (iZ2 == 1851878757) {
                strL2 = op3Var.L(iZ - 12);
            } else {
                if (iZ2 == 1684108385) {
                    i2 = iG;
                    i3 = iZ;
                }
                op3Var.g0(iZ - 12);
            }
        }
        if (strL == null || strL2 == null || i2 == -1) {
            return null;
        }
        op3Var.f0(i2);
        op3Var.g0(16);
        return new ia2(strL, strL2, op3Var.L(i3 - 16));
    }

    public static ft2 h(op3 op3Var, int i, String str) {
        while (true) {
            int iG = op3Var.g();
            if (iG >= i) {
                return null;
            }
            int iZ = op3Var.z();
            if (op3Var.z() == 1684108385) {
                int iZ2 = op3Var.z();
                int iZ3 = op3Var.z();
                int i2 = iZ - 16;
                byte[] bArr = new byte[i2];
                op3Var.u(bArr, 0, i2);
                return new ft2(str, bArr, iZ3, iZ2);
            }
            op3Var.f0(iG + iZ);
        }
    }

    public static mx4 i(op3 op3Var) {
        String strA = v52.a(e(op3Var) - 1);
        if (strA != null) {
            return new mx4("TCON", null, p.of(strA));
        }
        nn2.h("MetadataUtil", "Failed to parse standard genre code");
        return null;
    }

    public static mx4 j(int i, String str, op3 op3Var) {
        int iZ = op3Var.z();
        if (op3Var.z() == 1684108385) {
            op3Var.g0(8);
            return new mx4(str, null, p.of(op3Var.L(iZ - 16)));
        }
        nn2.h("MetadataUtil", "Failed to parse text attribute: " + f23.a(i));
        return null;
    }

    public static void k(int i, ax1 ax1Var, zr1$b zr1_b) {
        if (i == 1 && ax1Var.c()) {
            zr1_b.d0(ax1Var.a).e0(ax1Var.b);
        }
    }

    public static void l(int i, wx2 wx2Var, zr1$b zr1_b, wx2 wx2Var2, wx2... wx2VarArr) {
        if (wx2Var2 == null) {
            wx2Var2 = new wx2(new wx2$a[0]);
        }
        if (wx2Var != null) {
            e65 it = wx2Var.f(ft2.class).iterator();
            while (it.hasNext()) {
                ft2 ft2Var = (ft2) it.next();
                if (!ft2Var.a.equals("com.android.capture.fps") || i == 2) {
                    wx2Var2 = wx2Var2.a(ft2Var);
                }
            }
        }
        for (wx2 wx2Var3 : wx2VarArr) {
            wx2Var2 = wx2Var2.b(wx2Var3);
        }
        if (wx2Var2.j() > 0) {
            zr1_b.r0(wx2Var2);
        }
    }
}
