package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class cp4 extends ap4 {
    public static /* synthetic */ ep3 C(char[] cArr, boolean z, CharSequence charSequence, int i) {
        return b0(cArr, z, charSequence, i);
    }

    public static final boolean D(CharSequence charSequence, char c, boolean z) {
        charSequence.getClass();
        return O(charSequence, c, 0, z, 2, null) >= 0;
    }

    public static final boolean E(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (charSequence2 instanceof String) {
            return P(charSequence, (String) charSequence2, 0, z, 2, null) >= 0;
        }
        return N(charSequence, charSequence2, 0, charSequence.length(), z, false, 16, null) >= 0;
    }

    public static /* synthetic */ boolean F(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return D(charSequence, c, z);
    }

    public static /* synthetic */ boolean G(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return E(charSequence, charSequence2, z);
    }

    public static final boolean H(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? ap4.o((String) charSequence, (String) charSequence2, false, 2, null) : c0(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z);
    }

    public static /* synthetic */ boolean I(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return H(charSequence, charSequence2, z);
    }

    public static final int J(CharSequence charSequence) {
        charSequence.getClass();
        return charSequence.length() - 1;
    }

    public static final int K(CharSequence charSequence, char c, int i, boolean z) {
        charSequence.getClass();
        return (z || !(charSequence instanceof String)) ? Q(charSequence, new char[]{c}, i, z) : ((String) charSequence).indexOf(c, i);
    }

    public static final int L(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? N(charSequence, str, i, charSequence.length(), z, false, 16, null) : ((String) charSequence).indexOf(str, i);
    }

    public static final int M(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        z92 ba2Var = !z2 ? new ba2(l34.b(i, 0), l34.c(i2, charSequence.length())) : l34.e(l34.c(i, J(charSequence)), l34.b(i2, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iA = ba2Var.a();
            int iC = ba2Var.c();
            int iD = ba2Var.d();
            if ((iD <= 0 || iA > iC) && (iD >= 0 || iC > iA)) {
                return -1;
            }
            int i3 = iA;
            while (true) {
                String str = (String) charSequence2;
                boolean z3 = z;
                if (ap4.r(str, 0, (String) charSequence, i3, str.length(), z3)) {
                    return i3;
                }
                if (i3 == iC) {
                    return -1;
                }
                i3 += iD;
                z = z3;
            }
        } else {
            boolean z4 = z;
            int iA2 = ba2Var.a();
            int iC2 = ba2Var.c();
            int iD2 = ba2Var.d();
            if ((iD2 <= 0 || iA2 > iC2) && (iD2 >= 0 || iC2 > iA2)) {
                return -1;
            }
            int i4 = iA2;
            while (true) {
                boolean z5 = z4;
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                z4 = z5;
                if (c0(charSequence4, 0, charSequence3, i4, charSequence2.length(), z5)) {
                    return i4;
                }
                if (i4 == iC2) {
                    return -1;
                }
                i4 += iD2;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    public static /* synthetic */ int N(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            z2 = false;
        }
        return M(charSequence, charSequence2, i, i2, z, z2);
    }

    public static /* synthetic */ int O(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return K(charSequence, c, i, z);
    }

    public static /* synthetic */ int P(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return L(charSequence, str, i, z);
    }

    public static final int Q(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        cArr.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(be.D(cArr), i);
        }
        int iB = l34.b(i, 0);
        int iJ = J(charSequence);
        if (iB > iJ) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iB);
            for (char c : cArr) {
                if (ca0.d(c, cCharAt, z)) {
                    return iB;
                }
            }
            if (iB == iJ) {
                return -1;
            }
            iB++;
        }
    }

    public static final boolean R(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!ba0.c(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static final int S(CharSequence charSequence, char c, int i, boolean z) {
        charSequence.getClass();
        return (z || !(charSequence instanceof String)) ? W(charSequence, new char[]{c}, i, z) : ((String) charSequence).lastIndexOf(c, i);
    }

    public static final int T(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? M(charSequence, str, i, 0, z, true) : ((String) charSequence).lastIndexOf(str, i);
    }

    public static /* synthetic */ int U(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = J(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return S(charSequence, c, i, z);
    }

    public static /* synthetic */ int V(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = J(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return T(charSequence, str, i, z);
    }

    public static final int W(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        cArr.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(be.D(cArr), i);
        }
        for (int iC = l34.c(i, J(charSequence)); -1 < iC; iC--) {
            char cCharAt = charSequence.charAt(iC);
            for (char c : cArr) {
                if (ca0.d(c, cCharAt, z)) {
                    return iC;
                }
            }
        }
        return -1;
    }

    public static final he4 X(CharSequence charSequence) {
        charSequence.getClass();
        return new cp4$a(charSequence);
    }

    public static final List Y(CharSequence charSequence) {
        charSequence.getClass();
        return qe4.n(X(charSequence));
    }

    public static final he4 Z(CharSequence charSequence, char[] cArr, int i, boolean z, int i2) {
        h0(i2);
        return new hx0(charSequence, i, i2, new bp4(cArr, z));
    }

    public static /* synthetic */ he4 a0(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return Z(charSequence, cArr, i, z, i2);
    }

    public static final ep3 b0(char[] cArr, boolean z, CharSequence charSequence, int i) {
        charSequence.getClass();
        int iQ = Q(charSequence, cArr, i, z);
        if (iQ < 0) {
            return null;
        }
        return q45.a(Integer.valueOf(iQ), 1);
    }

    public static final boolean c0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!ca0.d(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String d0(String str, CharSequence charSequence) {
        str.getClass();
        charSequence.getClass();
        return m0(str, charSequence, false, 2, null) ? str.substring(charSequence.length()) : str;
    }

    public static String e0(String str, CharSequence charSequence) {
        str.getClass();
        charSequence.getClass();
        return I(str, charSequence, false, 2, null) ? str.substring(0, str.length() - charSequence.length()) : str;
    }

    public static String f0(String str, CharSequence charSequence) {
        str.getClass();
        charSequence.getClass();
        return g0(str, charSequence, charSequence);
    }

    public static final String g0(String str, CharSequence charSequence, CharSequence charSequence2) {
        str.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        return (str.length() >= charSequence.length() + charSequence2.length() && m0(str, charSequence, false, 2, null) && I(str, charSequence2, false, 2, null)) ? str.substring(charSequence.length(), str.length() - charSequence2.length()) : str;
    }

    public static final void h0(int i) {
        if (i >= 0) {
            return;
        }
        s75.a("Limit must be non-negative, but was ", i);
    }

    public static final List i0(CharSequence charSequence, char[] cArr, boolean z, int i) {
        charSequence.getClass();
        cArr.getClass();
        if (cArr.length == 1) {
            return j0(charSequence, String.valueOf(cArr[0]), z, i);
        }
        Iterable iterableH = qe4.h(a0(charSequence, cArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(if0.u(iterableH, 10));
        Iterator it = iterableH.iterator();
        while (it.hasNext()) {
            arrayList.add(n0(charSequence, (ba2) it.next()));
        }
        return arrayList;
    }

    public static final List j0(CharSequence charSequence, String str, boolean z, int i) {
        h0(i);
        int length = 0;
        int iL = L(charSequence, str, 0, z);
        if (iL == -1 || i == 1) {
            return gf0.e(charSequence.toString());
        }
        boolean z2 = i > 0;
        ArrayList arrayList = new ArrayList(z2 ? l34.c(i, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iL).toString());
            length = str.length() + iL;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            iL = L(charSequence, str, length, z);
        } while (iL != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List k0(CharSequence charSequence, char[] cArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return i0(charSequence, cArr, z, i);
    }

    public static final boolean l0(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? ap4.B((String) charSequence, (String) charSequence2, false, 2, null) : c0(charSequence, 0, charSequence2, 0, charSequence2.length(), z);
    }

    public static /* synthetic */ boolean m0(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return l0(charSequence, charSequence2, z);
    }

    public static final String n0(CharSequence charSequence, ba2 ba2Var) {
        charSequence.getClass();
        ba2Var.getClass();
        return charSequence.subSequence(ba2Var.j().intValue(), ba2Var.i().intValue() + 1).toString();
    }

    public static final String o0(String str, char c, String str2) {
        str.getClass();
        str2.getClass();
        int iO = O(str, c, 0, false, 6, null);
        return iO == -1 ? str2 : str.substring(iO + 1, str.length());
    }

    public static final String p0(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        int iP = P(str, str2, 0, false, 6, null);
        return iP == -1 ? str3 : str.substring(iP + str2.length(), str.length());
    }

    public static /* synthetic */ String q0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return o0(str, c, str2);
    }

    public static /* synthetic */ String r0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return p0(str, str2, str3);
    }

    public static CharSequence s0(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zC = ba0.c(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }
}
