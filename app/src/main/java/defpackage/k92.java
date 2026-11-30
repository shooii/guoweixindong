package defpackage;

import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class k92 implements g92 {
    public static final Pattern i = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern j = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);
    public static final Pattern k = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern l = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);
    public static final Pattern m = Pattern.compile("`+");
    public static final Pattern n = Pattern.compile("^`+");
    public static final Pattern o = Pattern.compile("^<([a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*)>");
    public static final Pattern p = Pattern.compile("^<[a-zA-Z][a-zA-Z0-9.+-]{1,31}:[^<>\u0000- ]*>");
    public static final Pattern q = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern r = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern s = Pattern.compile("\\s+");
    public static final Pattern t = Pattern.compile(" *$");
    public final BitSet a;
    public final BitSet b;
    public final Map c;
    public final h92 d;
    public String e;
    public int f;
    public ix0 g;
    public tt h;

    public k92(h92 h92Var) {
        Map mapF = f(h92Var.b());
        this.c = mapF;
        BitSet bitSetE = e(mapF.keySet());
        this.b = bitSetE;
        this.a = g(bitSetE);
        this.d = h92Var;
    }

    public static void c(char c, jx0 jx0Var, Map map) {
        if (((jx0) map.put(Character.valueOf(c), jx0Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void d(Iterable iterable, Map map) {
        dm4 dm4Var;
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            jx0 jx0Var = (jx0) it.next();
            char cD = jx0Var.d();
            char cB = jx0Var.b();
            if (cD == cB) {
                jx0 jx0Var2 = (jx0) map.get(Character.valueOf(cD));
                if (jx0Var2 == null || jx0Var2.d() != jx0Var2.b()) {
                    c(cD, jx0Var, map);
                } else {
                    if (jx0Var2 instanceof dm4) {
                        dm4Var = (dm4) jx0Var2;
                    } else {
                        dm4 dm4Var2 = new dm4(cD);
                        dm4Var2.f(jx0Var2);
                        dm4Var = dm4Var2;
                    }
                    dm4Var.f(jx0Var);
                    map.put(Character.valueOf(cD), dm4Var);
                }
            } else {
                c(cD, jx0Var, map);
                c(cB, jx0Var, map);
            }
        }
    }

    public static BitSet e(Set set) {
        BitSet bitSet = new BitSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            bitSet.set(((Character) it.next()).charValue());
        }
        return bitSet;
    }

    public static Map f(List list) {
        HashMap map = new HashMap();
        d(Arrays.asList(new pe(), new v55()), map);
        d(list, map);
        return map;
    }

    public static BitSet g(BitSet bitSet) {
        BitSet bitSet2 = new BitSet();
        bitSet2.or(bitSet);
        bitSet2.set(10);
        bitSet2.set(96);
        bitSet2.set(91);
        bitSet2.set(93);
        bitSet2.set(92);
        bitSet2.set(33);
        bitSet2.set(60);
        bitSet2.set(38);
        return bitSet2;
    }

    public final b53 A() {
        int i2 = this.f;
        int length = this.e.length();
        while (true) {
            int i3 = this.f;
            if (i3 == length || this.a.get(this.e.charAt(i3))) {
                break;
            }
            this.f++;
        }
        int i4 = this.f;
        if (i2 != i4) {
            return M(this.e, i2, i4);
        }
        return null;
    }

    public final char B() {
        if (this.f < this.e.length()) {
            return this.e.charAt(this.f);
        }
        return (char) 0;
    }

    public final void C(ix0 ix0Var) {
        boolean z;
        HashMap map = new HashMap();
        ix0 ix0Var2 = this.g;
        while (ix0Var2 != null) {
            ix0 ix0Var3 = ix0Var2.e;
            if (ix0Var3 == ix0Var) {
                break;
            } else {
                ix0Var2 = ix0Var3;
            }
        }
        while (ix0Var2 != null) {
            char c = ix0Var2.b;
            jx0 jx0Var = (jx0) this.c.get(Character.valueOf(c));
            if (!ix0Var2.d || jx0Var == null) {
                ix0Var2 = ix0Var2.f;
            } else {
                char cD = jx0Var.d();
                ix0 ix0Var4 = ix0Var2.e;
                int iE = 0;
                boolean z2 = false;
                while (true) {
                    if (ix0Var4 == null || ix0Var4 == ix0Var || ix0Var4 == map.get(Character.valueOf(c))) {
                        z = z2;
                        z2 = false;
                        break;
                    }
                    if (ix0Var4.c && ix0Var4.b == cD) {
                        iE = jx0Var.e(ix0Var4, ix0Var2);
                        z2 = true;
                        if (iE > 0) {
                            z = true;
                            break;
                        }
                    }
                    ix0Var4 = ix0Var4.e;
                }
                if (z2) {
                    fx4 fx4Var = ix0Var4.a;
                    fx4 fx4Var2 = ix0Var2.a;
                    ix0Var4.g -= iE;
                    ix0Var2.g -= iE;
                    fx4Var.n(fx4Var.m().substring(0, fx4Var.m().length() - iE));
                    fx4Var2.n(fx4Var2.m().substring(0, fx4Var2.m().length() - iE));
                    G(ix0Var4, ix0Var2);
                    k(fx4Var, fx4Var2);
                    jx0Var.a(fx4Var, fx4Var2, iE);
                    if (ix0Var4.g == 0) {
                        E(ix0Var4);
                    }
                    if (ix0Var2.g == 0) {
                        ix0 ix0Var5 = ix0Var2.f;
                        E(ix0Var2);
                        ix0Var2 = ix0Var5;
                    }
                } else {
                    if (!z) {
                        map.put(Character.valueOf(c), ix0Var2.e);
                        if (!ix0Var2.c) {
                            F(ix0Var2);
                        }
                    }
                    ix0Var2 = ix0Var2.f;
                }
            }
        }
        while (true) {
            ix0 ix0Var6 = this.g;
            if (ix0Var6 == null || ix0Var6 == ix0Var) {
                return;
            } else {
                F(ix0Var6);
            }
        }
    }

    public final void D(ix0 ix0Var) {
        ix0 ix0Var2 = ix0Var.e;
        if (ix0Var2 != null) {
            ix0Var2.f = ix0Var.f;
        }
        ix0 ix0Var3 = ix0Var.f;
        if (ix0Var3 == null) {
            this.g = ix0Var2;
        } else {
            ix0Var3.e = ix0Var2;
        }
    }

    public final void E(ix0 ix0Var) {
        ix0Var.a.l();
        D(ix0Var);
    }

    public final void F(ix0 ix0Var) {
        D(ix0Var);
    }

    public final void G(ix0 ix0Var, ix0 ix0Var2) {
        ix0 ix0Var3 = ix0Var2.e;
        while (ix0Var3 != null && ix0Var3 != ix0Var) {
            ix0 ix0Var4 = ix0Var3.e;
            F(ix0Var3);
            ix0Var3 = ix0Var4;
        }
    }

    public final void H() {
        this.h = this.h.d;
    }

    public void I(String str) {
        this.e = str;
        this.f = 0;
        this.g = null;
        this.h = null;
    }

    public final k92$a J(jx0 jx0Var, char c) {
        boolean z;
        int i2 = this.f;
        boolean z2 = false;
        int i3 = 0;
        while (B() == c) {
            i3++;
            this.f++;
        }
        if (i3 < jx0Var.c()) {
            this.f = i2;
            return null;
        }
        String strSubstring = i2 == 0 ? "\n" : this.e.substring(i2 - 1, i2);
        char cB = B();
        String strValueOf = cB != 0 ? String.valueOf(cB) : "\n";
        Pattern pattern = i;
        boolean zMatches = pattern.matcher(strSubstring).matches();
        Pattern pattern2 = r;
        boolean zMatches2 = pattern2.matcher(strSubstring).matches();
        boolean zMatches3 = pattern.matcher(strValueOf).matches();
        boolean zMatches4 = pattern2.matcher(strValueOf).matches();
        boolean z3 = !zMatches4 && (!zMatches3 || zMatches2 || zMatches);
        boolean z4 = !zMatches2 && (!zMatches || zMatches4 || zMatches3);
        if (c == '_') {
            z = z3 && (!z4 || zMatches);
            if (z4 && (!z3 || zMatches3)) {
                z2 = true;
            }
        } else {
            boolean z5 = z3 && c == jx0Var.d();
            if (z4 && c == jx0Var.b()) {
                z2 = true;
            }
            z = z5;
        }
        this.f = i2;
        return new k92$a(i3, z, z2);
    }

    public final void K() {
        h(q);
    }

    public final fx4 L(String str) {
        return new fx4(str);
    }

    public final fx4 M(String str, int i2, int i3) {
        return new fx4(str.substring(i2, i3));
    }

    @Override // defpackage.g92
    public void a(String str, b53 b53Var) {
        I(str.trim());
        b53 b53VarU = null;
        while (true) {
            b53VarU = u(b53VarU);
            if (b53VarU == null) {
                C(null);
                i(b53Var);
                return;
            }
            b53Var.b(b53VarU);
        }
    }

    public final void b(tt ttVar) {
        tt ttVar2 = this.h;
        if (ttVar2 != null) {
            ttVar2.g = true;
        }
        this.h = ttVar;
    }

    public final String h(Pattern pattern) {
        if (this.f >= this.e.length()) {
            return null;
        }
        Matcher matcher = pattern.matcher(this.e);
        matcher.region(this.f, this.e.length());
        if (!matcher.find()) {
            return null;
        }
        this.f = matcher.end();
        return matcher.group();
    }

    public final void i(b53 b53Var) {
        if (b53Var.c() == b53Var.d()) {
            return;
        }
        l(b53Var.c(), b53Var.d());
    }

    public final void j(fx4 fx4Var, fx4 fx4Var2, int i2) {
        if (fx4Var == null || fx4Var2 == null || fx4Var == fx4Var2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(fx4Var.m());
        b53 b53VarE = fx4Var.e();
        b53 b53VarE2 = fx4Var2.e();
        while (b53VarE != b53VarE2) {
            sb.append(((fx4) b53VarE).m());
            b53 b53VarE3 = b53VarE.e();
            b53VarE.l();
            b53VarE = b53VarE3;
        }
        fx4Var.n(sb.toString());
    }

    public final void k(b53 b53Var, b53 b53Var2) {
        if (b53Var == b53Var2 || b53Var.e() == b53Var2) {
            return;
        }
        l(b53Var.e(), b53Var2.g());
    }

    public final void l(b53 b53Var, b53 b53Var2) {
        fx4 fx4Var = null;
        fx4 fx4Var2 = null;
        int length = 0;
        while (b53Var != null) {
            if (b53Var instanceof fx4) {
                fx4Var2 = (fx4) b53Var;
                if (fx4Var == null) {
                    fx4Var = fx4Var2;
                }
                length += fx4Var2.m().length();
            } else {
                j(fx4Var, fx4Var2, length);
                fx4Var = null;
                fx4Var2 = null;
                length = 0;
            }
            if (b53Var == b53Var2) {
                break;
            } else {
                b53Var = b53Var.e();
            }
        }
        j(fx4Var, fx4Var2, length);
    }

    public final b53 m() {
        String strH = h(o);
        if (strH != null) {
            String strSubstring = strH.substring(1, strH.length() - 1);
            cl2 cl2Var = new cl2("mailto:".concat(strSubstring), null);
            cl2Var.b(new fx4(strSubstring));
            return cl2Var;
        }
        String strH2 = h(p);
        if (strH2 == null) {
            return null;
        }
        String strSubstring2 = strH2.substring(1, strH2.length() - 1);
        cl2 cl2Var2 = new cl2(strSubstring2, null);
        cl2Var2.b(new fx4(strSubstring2));
        return cl2Var2;
    }

    public final b53 n() {
        this.f++;
        if (B() == '\n') {
            nz1 nz1Var = new nz1();
            this.f++;
            return nz1Var;
        }
        if (this.f < this.e.length()) {
            Pattern pattern = k;
            String str = this.e;
            int i2 = this.f;
            if (pattern.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.e;
                int i3 = this.f;
                fx4 fx4VarM = M(str2, i3, i3 + 1);
                this.f++;
                return fx4VarM;
            }
        }
        return L("\\");
    }

    public final b53 o() {
        String strH;
        String strH2 = h(n);
        if (strH2 == null) {
            return null;
        }
        int i2 = this.f;
        do {
            strH = h(m);
            if (strH == null) {
                this.f = i2;
                return L(strH2);
            }
        } while (!strH.equals(strH2));
        tc0 tc0Var = new tc0();
        String strReplace = this.e.substring(i2, this.f - strH2.length()).replace('\n', ' ');
        if (strReplace.length() >= 3 && strReplace.charAt(0) == ' ' && strReplace.charAt(strReplace.length() - 1) == ' ' && up3.e(strReplace)) {
            strReplace = strReplace.substring(1, strReplace.length() - 1);
        }
        tc0Var.n(strReplace);
        return tc0Var;
    }

    public final b53 p() {
        int i2 = this.f;
        this.f = i2 + 1;
        if (B() != '[') {
            return L("!");
        }
        this.f++;
        fx4 fx4VarL = L("![");
        b(tt.a(fx4VarL, i2 + 1, this.h, this.g));
        return fx4VarL;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    public final b53 q() {
        boolean z;
        String strM;
        String strO;
        boolean z2 = true;
        int i2 = this.f + 1;
        this.f = i2;
        tt ttVar = this.h;
        if (ttVar == null) {
            return L("]");
        }
        if (!ttVar.f) {
            H();
            return L("]");
        }
        String strSubstring = null;
        if (B() == '(') {
            this.f++;
            K();
            strM = v();
            if (strM != null) {
                K();
                Pattern pattern = s;
                String str = this.e;
                int i3 = this.f;
                if (pattern.matcher(str.substring(i3 - 1, i3)).matches()) {
                    strO = x();
                    K();
                } else {
                    strO = null;
                }
                if (B() == ')') {
                    this.f++;
                    z = true;
                } else {
                    this.f = i2;
                    z = false;
                }
            } else {
                z = false;
                strO = null;
            }
        } else {
            z = false;
            strM = null;
            strO = null;
        }
        if (z) {
            z2 = z;
        } else {
            int i4 = this.f;
            w();
            int i5 = this.f - i4;
            if (i5 > 2) {
                strSubstring = this.e.substring(i4, i5 + i4);
            } else if (!ttVar.g) {
                strSubstring = this.e.substring(ttVar.b, i2);
            }
            if (strSubstring != null) {
                dl2 dl2VarA = this.d.a(h91.c(strSubstring));
                if (dl2VarA != null) {
                    strM = dl2VarA.m();
                    strO = dl2VarA.o();
                } else {
                    z2 = z;
                }
            } else {
                z2 = z;
            }
        }
        if (!z2) {
            this.f = i2;
            H();
            return L("]");
        }
        b53 a62Var = ttVar.c ? new a62(strM, strO) : new cl2(strM, strO);
        b53 b53VarE = ttVar.a.e();
        while (b53VarE != null) {
            b53 b53VarE2 = b53VarE.e();
            a62Var.b(b53VarE);
            b53VarE = b53VarE2;
        }
        C(ttVar.e);
        i(a62Var);
        ttVar.a.l();
        H();
        if (!ttVar.c) {
            for (tt ttVar2 = this.h; ttVar2 != null; ttVar2 = ttVar2.d) {
                if (!ttVar2.c) {
                    ttVar2.f = false;
                }
            }
        }
        return a62Var;
    }

    public final b53 r(jx0 jx0Var, char c) {
        k92$a k92_aJ = J(jx0Var, c);
        if (k92_aJ == null) {
            return null;
        }
        int i2 = k92_aJ.a;
        int i3 = this.f;
        int i4 = i3 + i2;
        this.f = i4;
        fx4 fx4VarM = M(this.e, i3, i4);
        ix0 ix0Var = new ix0(fx4VarM, c, k92_aJ.c, k92_aJ.b, this.g);
        this.g = ix0Var;
        ix0Var.g = i2;
        ix0Var.h = i2;
        ix0 ix0Var2 = ix0Var.e;
        if (ix0Var2 != null) {
            ix0Var2.f = ix0Var;
        }
        return fx4VarM;
    }

    public final b53 s() {
        String strH = h(l);
        if (strH != null) {
            return L(z32.a(strH));
        }
        return null;
    }

    public final b53 t() {
        String strH = h(j);
        if (strH == null) {
            return null;
        }
        c42 c42Var = new c42();
        c42Var.m(strH);
        return c42Var;
    }

    public final b53 u(b53 b53Var) {
        b53 b53VarY;
        char cB = B();
        if (cB == 0) {
            return null;
        }
        if (cB == '\n') {
            b53VarY = y(b53Var);
        } else if (cB == '!') {
            b53VarY = p();
        } else if (cB == '&') {
            b53VarY = s();
        } else if (cB == '<') {
            b53VarY = m();
            if (b53VarY == null) {
                b53VarY = t();
            }
        } else if (cB != '`') {
            switch (cB) {
                case '[':
                    b53VarY = z();
                    break;
                case '\\':
                    b53VarY = n();
                    break;
                case ']':
                    b53VarY = q();
                    break;
                default:
                    b53VarY = !this.b.get(cB) ? A() : r((jx0) this.c.get(Character.valueOf(cB)), cB);
                    break;
            }
        } else {
            b53VarY = o();
        }
        if (b53VarY != null) {
            return b53VarY;
        }
        this.f++;
        return L(String.valueOf(cB));
    }

    public final String v() {
        int iA = hl2.a(this.e, this.f);
        if (iA == -1) {
            return null;
        }
        char cB = B();
        String str = this.e;
        String strSubstring = cB == '<' ? str.substring(this.f + 1, iA - 1) : str.substring(this.f, iA);
        this.f = iA;
        return h91.e(strSubstring);
    }

    public int w() {
        if (this.f < this.e.length() && this.e.charAt(this.f) == '[') {
            int i2 = this.f + 1;
            int iC = hl2.c(this.e, i2);
            int i3 = iC - i2;
            if (iC != -1 && i3 <= 999 && iC < this.e.length() && this.e.charAt(iC) == ']') {
                this.f = iC + 1;
                return i3 + 2;
            }
        }
        return 0;
    }

    public final String x() {
        int iD = hl2.d(this.e, this.f);
        if (iD == -1) {
            return null;
        }
        String strSubstring = this.e.substring(this.f + 1, iD - 1);
        this.f = iD;
        return h91.e(strSubstring);
    }

    public final b53 y(b53 b53Var) {
        this.f++;
        if (b53Var instanceof fx4) {
            fx4 fx4Var = (fx4) b53Var;
            if (fx4Var.m().endsWith(" ")) {
                String strM = fx4Var.m();
                Matcher matcher = t.matcher(strM);
                int iEnd = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (iEnd > 0) {
                    fx4Var.n(strM.substring(0, strM.length() - iEnd));
                }
                return iEnd >= 2 ? new nz1() : new uj4();
            }
        }
        return new uj4();
    }

    public final b53 z() {
        int i2 = this.f;
        this.f = i2 + 1;
        fx4 fx4VarL = L("[");
        b(tt.b(fx4VarL, i2, this.h, this.g));
        return fx4VarL;
    }
}
