package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gg5 {
    public static final Pattern c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    public final op3 a = new op3();
    public final StringBuilder b = new StringBuilder();

    public static boolean b(op3 op3Var) {
        int iG = op3Var.g();
        int iJ = op3Var.j();
        byte[] bArrF = op3Var.f();
        if (iG + 2 > iJ) {
            return false;
        }
        int i = iG + 1;
        if (bArrF[iG] != 47) {
            return false;
        }
        int i2 = iG + 2;
        if (bArrF[i] != 42) {
            return false;
        }
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= iJ) {
                op3Var.g0(iJ - op3Var.g());
                return true;
            }
            if (((char) bArrF[i2]) == '*' && ((char) bArrF[i3]) == '/') {
                i2 += 2;
                iJ = i2;
            } else {
                i2 = i3;
            }
        }
    }

    public static boolean c(op3 op3Var) {
        char cK = k(op3Var, op3Var.g());
        if (cK != '\t' && cK != '\n' && cK != '\f' && cK != '\r' && cK != ' ') {
            return false;
        }
        op3Var.g0(1);
        return true;
    }

    public static void e(String str, hg5 hg5Var) {
        Matcher matcher = d.matcher(de.f(str));
        if (!matcher.matches()) {
            nn2.h("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) fw3.n(matcher.group(2));
        str2.getClass();
        switch (str2) {
            case "%":
                hg5Var.t(3);
                break;
            case "em":
                hg5Var.t(2);
                break;
            case "px":
                hg5Var.t(1);
                break;
            default:
                mq5.a();
                return;
        }
        hg5Var.s(Float.parseFloat((String) fw3.n(matcher.group(1))));
    }

    public static String f(op3 op3Var, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int iG = op3Var.g();
        int iJ = op3Var.j();
        while (iG < iJ && !z) {
            char c2 = (char) op3Var.f()[iG];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                iG++;
                sb.append(c2);
            }
        }
        op3Var.g0(iG - op3Var.g());
        return sb.toString();
    }

    public static String g(op3 op3Var, StringBuilder sb) {
        n(op3Var);
        if (op3Var.a() == 0) {
            return null;
        }
        String strF = f(op3Var, sb);
        if (!strF.isEmpty()) {
            return strF;
        }
        return "" + ((char) op3Var.Q());
    }

    public static String h(op3 op3Var, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int iG = op3Var.g();
            String strG = g(op3Var, sb);
            if (strG == null) {
                return null;
            }
            if ("}".equals(strG) || ";".equals(strG)) {
                op3Var.f0(iG);
                z = true;
            } else {
                sb2.append(strG);
            }
        }
        return sb2.toString();
    }

    public static String i(op3 op3Var, StringBuilder sb) {
        n(op3Var);
        if (op3Var.a() < 5 || !"::cue".equals(op3Var.N(5))) {
            return null;
        }
        int iG = op3Var.g();
        String strG = g(op3Var, sb);
        if (strG == null) {
            return null;
        }
        if ("{".equals(strG)) {
            op3Var.f0(iG);
            return "";
        }
        String strL = "(".equals(strG) ? l(op3Var) : null;
        if (")".equals(g(op3Var, sb))) {
            return strL;
        }
        return null;
    }

    public static void j(op3 op3Var, hg5 hg5Var, StringBuilder sb) {
        n(op3Var);
        String strF = f(op3Var, sb);
        if (!strF.isEmpty() && ":".equals(g(op3Var, sb))) {
            n(op3Var);
            String strH = h(op3Var, sb);
            if (strH == null || strH.isEmpty()) {
                return;
            }
            int iG = op3Var.g();
            String strG = g(op3Var, sb);
            if (!";".equals(strG)) {
                if (!"}".equals(strG)) {
                    return;
                } else {
                    op3Var.f0(iG);
                }
            }
            if ("color".equals(strF)) {
                hg5Var.q(sf0.b(strH));
                return;
            }
            if ("background-color".equals(strF)) {
                hg5Var.n(sf0.b(strH));
                return;
            }
            boolean z = true;
            if ("ruby-position".equals(strF)) {
                if ("over".equals(strH)) {
                    hg5Var.v(1);
                    return;
                } else {
                    if ("under".equals(strH)) {
                        hg5Var.v(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strF)) {
                if (!"all".equals(strH) && !strH.startsWith("digits")) {
                    z = false;
                }
                hg5Var.p(z);
                return;
            }
            if ("text-decoration".equals(strF)) {
                if ("underline".equals(strH)) {
                    hg5Var.A(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(strF)) {
                hg5Var.r(strH);
                return;
            }
            if ("font-weight".equals(strF)) {
                if ("bold".equals(strH)) {
                    hg5Var.o(true);
                }
            } else if ("font-style".equals(strF)) {
                if ("italic".equals(strH)) {
                    hg5Var.u(true);
                }
            } else if ("font-size".equals(strF)) {
                e(strH, hg5Var);
            }
        }
    }

    public static char k(op3 op3Var, int i) {
        return (char) op3Var.f()[i];
    }

    public static String l(op3 op3Var) {
        int iG = op3Var.g();
        int iJ = op3Var.j();
        boolean z = false;
        while (iG < iJ && !z) {
            int i = iG + 1;
            z = ((char) op3Var.f()[iG]) == ')';
            iG = i;
        }
        return op3Var.N((iG - 1) - op3Var.g()).trim();
    }

    public static void m(op3 op3Var) {
        while (!TextUtils.isEmpty(op3Var.B())) {
        }
    }

    public static void n(op3 op3Var) {
        while (true) {
            for (boolean z = true; op3Var.a() > 0 && z; z = false) {
                if (!c(op3Var) && !b(op3Var)) {
                }
            }
            return;
        }
    }

    public final void a(hg5 hg5Var, String str) {
        if (str.isEmpty()) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = c.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                hg5Var.z((String) fw3.n(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrH1 = f85.h1(str, "\\.");
        String str2 = strArrH1[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            hg5Var.y(str2.substring(0, iIndexOf2));
            hg5Var.x(str2.substring(iIndexOf2 + 1));
        } else {
            hg5Var.y(str2);
        }
        if (strArrH1.length > 1) {
            hg5Var.w((String[]) f85.U0(strArrH1, 1, strArrH1.length));
        }
    }

    public List d(op3 op3Var) {
        this.b.setLength(0);
        int iG = op3Var.g();
        m(op3Var);
        this.a.d0(op3Var.f(), op3Var.g());
        this.a.f0(iG);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strI = i(this.a, this.b);
            if (strI == null || !"{".equals(g(this.a, this.b))) {
                break;
            }
            hg5 hg5Var = new hg5();
            a(hg5Var, strI);
            String str = null;
            boolean z = false;
            while (!z) {
                int iG2 = this.a.g();
                String strG = g(this.a, this.b);
                boolean z2 = strG == null || "}".equals(strG);
                if (!z2) {
                    this.a.f0(iG2);
                    j(this.a, hg5Var, this.b);
                }
                str = strG;
                z = z2;
            }
            if ("}".equals(str)) {
                arrayList.add(hg5Var);
            }
        }
        return arrayList;
    }
}
