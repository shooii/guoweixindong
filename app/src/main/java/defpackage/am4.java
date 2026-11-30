package defpackage;

import android.graphics.PointF;
import android.text.Layout$Alignment;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class am4 implements eq4 {
    public static final Pattern g = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    public final boolean a;
    public final zl4 b;
    public Map d;
    public float e = -3.4028235E38f;
    public float f = -3.4028235E38f;
    public final op3 c = new op3();

    public am4(List list) {
        if (list == null || list.isEmpty()) {
            this.a = false;
            this.b = null;
            return;
        }
        this.a = true;
        String strG = f85.G((byte[]) list.get(0));
        fw3.d(strG.startsWith("Format:"));
        this.b = (zl4) fw3.n(zl4.a(strG));
        i(new op3((byte[]) list.get(1)), StandardCharsets.UTF_8);
    }

    public static int c(long j, List list, List list2) {
        int i;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i = 0;
                break;
            }
            if (((Long) list.get(size)).longValue() == j) {
                return size;
            }
            if (((Long) list.get(size)).longValue() < j) {
                i = size + 1;
                break;
            }
            size--;
        }
        list.add(i, Long.valueOf(j));
        list2.add(i, i == 0 ? new ArrayList() : new ArrayList((Collection) list2.get(i - 1)));
        return i;
    }

    public static float d(int i) {
        if (i == 0) {
            return 0.05f;
        }
        if (i != 1) {
            return i != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    public static vl0 e(String str, int i, bm4 bm4Var, bm4$b bm4_b, float f, float f2) {
        SpannableString spannableString = new SpannableString(str);
        vl0$b vl0_bT = new vl0$b().o(spannableString).t(i);
        if (bm4Var != null) {
            if (bm4Var.c != null) {
                spannableString.setSpan(new ForegroundColorSpan(bm4Var.c.intValue()), 0, spannableString.length(), 33);
            }
            if (bm4Var.j == 3 && bm4Var.d != null) {
                spannableString.setSpan(new BackgroundColorSpan(bm4Var.d.intValue()), 0, spannableString.length(), 33);
            }
            float f3 = bm4Var.e;
            if (f3 != -3.4028235E38f && f2 != -3.4028235E38f) {
                vl0_bT.q(f3 / f2, 1);
            }
            boolean z = bm4Var.f;
            if (z && bm4Var.g) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (bm4Var.g) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (bm4Var.h) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (bm4Var.i) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i2 = bm4_b.a;
        if (i2 == -1) {
            i2 = bm4Var != null ? bm4Var.b : -1;
        }
        vl0_bT.p(o(i2)).l(n(i2)).i(m(i2));
        PointF pointF = bm4_b.b;
        if (pointF == null || f2 == -3.4028235E38f || f == -3.4028235E38f) {
            vl0_bT.k(d(vl0_bT.d()));
            vl0_bT.h(d(vl0_bT.c()), 0);
        } else {
            vl0_bT.k(pointF.x / f);
            vl0_bT.h(bm4_b.b.y / f2, 0);
        }
        return vl0_bT.a();
    }

    public static Map k(op3 op3Var, Charset charset) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        bm4$a bm4_aA = null;
        while (true) {
            String strC = op3Var.C(charset);
            if (strC == null || (op3Var.a() != 0 && op3Var.n(charset) == 91)) {
                break;
            }
            if (strC.startsWith("Format:")) {
                bm4_aA = bm4$a.a(strC);
            } else if (strC.startsWith("Style:")) {
                if (bm4_aA == null) {
                    nn2.h("SsaParser", "Skipping 'Style:' line before 'Format:' line: ".concat(strC));
                } else {
                    bm4 bm4VarB = bm4.b(strC, bm4_aA);
                    if (bm4VarB != null) {
                        linkedHashMap.put(bm4VarB.a, bm4VarB);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static long l(String str) {
        Matcher matcher = g.matcher(str.trim());
        if (matcher.matches()) {
            return (Long.parseLong((String) f85.h(matcher.group(1))) * 3600000000L) + (Long.parseLong((String) f85.h(matcher.group(2))) * 60000000) + (Long.parseLong((String) f85.h(matcher.group(3))) * 1000000) + (Long.parseLong((String) f85.h(matcher.group(4))) * 10000);
        }
        return -9223372036854775807L;
    }

    public static int m(int i) {
        switch (i) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                nn2.h("SsaParser", "Unknown alignment: " + i);
                return Integer.MIN_VALUE;
            case 1:
            case 2:
            case 3:
                return 2;
            case 4:
            case 5:
            case 6:
                return 1;
            case 7:
            case 8:
            case 9:
                return 0;
        }
    }

    public static int n(int i) {
        switch (i) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                nn2.h("SsaParser", "Unknown alignment: " + i);
                return Integer.MIN_VALUE;
            case 1:
            case 4:
            case 7:
                return 0;
            case 2:
            case 5:
            case 8:
                return 1;
            case 3:
            case 6:
            case 9:
                return 2;
        }
    }

    public static Layout$Alignment o(int i) {
        switch (i) {
            case -1:
                return null;
            case 0:
            default:
                nn2.h("SsaParser", "Unknown alignment: " + i);
                return null;
            case 1:
            case 4:
            case 7:
                return Layout$Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout$Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case 9:
                return Layout$Alignment.ALIGN_OPPOSITE;
        }
    }

    @Override // defpackage.eq4
    public void a(byte[] bArr, int i, int i2, eq4$b eq4_b, wj0 wj0Var) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.c.d0(bArr, i + i2);
        this.c.f0(i);
        Charset charsetF = f(this.c);
        if (!this.a) {
            i(this.c, charsetF);
        }
        h(this.c, arrayList, arrayList2, charsetF);
        ArrayList arrayList3 = (eq4_b.a == -9223372036854775807L || !eq4_b.b) ? null : new ArrayList();
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            List list = (List) arrayList.get(i4);
            if (!list.isEmpty() || i4 == 0) {
                if (i4 == arrayList.size() - 1) {
                    mq5.a();
                    return;
                }
                long jLongValue = ((Long) arrayList2.get(i4)).longValue();
                long jLongValue2 = ((Long) arrayList2.get(i4 + 1)).longValue();
                dm0 dm0Var = new dm0(list, jLongValue, jLongValue2 - jLongValue);
                long j = eq4_b.a;
                if (j == -9223372036854775807L || jLongValue2 >= j) {
                    wj0Var.accept(dm0Var);
                } else if (arrayList3 != null) {
                    arrayList3.add(dm0Var);
                }
            }
        }
        if (arrayList3 != null) {
            int size = arrayList3.size();
            while (i3 < size) {
                Object obj = arrayList3.get(i3);
                i3++;
                wj0Var.accept((dm0) obj);
            }
        }
    }

    public final Charset f(op3 op3Var) {
        Charset charsetA0 = op3Var.a0();
        return charsetA0 != null ? charsetA0 : StandardCharsets.UTF_8;
    }

    public final void g(String str, zl4 zl4Var, List list, List list2) {
        int i;
        int i2;
        fw3.d(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(",", zl4Var.f);
        if (strArrSplit.length != zl4Var.f) {
            nn2.h("SsaParser", "Skipping dialogue line with fewer columns than format: ".concat(str));
            return;
        }
        int i3 = zl4Var.a;
        if (i3 != -1) {
            try {
                i = Integer.parseInt(strArrSplit[i3].trim());
            } catch (RuntimeException unused) {
                nn2.h("SsaParser", "Fail to parse layer: " + strArrSplit[zl4Var.a]);
                i = 0;
            }
        } else {
            i = 0;
        }
        int i4 = i;
        long jL = l(strArrSplit[zl4Var.b]);
        if (jL == -9223372036854775807L) {
            nn2.h("SsaParser", "Skipping invalid timing: ".concat(str));
            return;
        }
        long jL2 = l(strArrSplit[zl4Var.c]);
        if (jL2 == -9223372036854775807L || jL2 <= jL) {
            nn2.h("SsaParser", "Skipping invalid timing: ".concat(str));
            return;
        }
        Map map = this.d;
        bm4 bm4Var = (map == null || (i2 = zl4Var.d) == -1) ? null : (bm4) map.get(strArrSplit[i2].trim());
        String str2 = strArrSplit[zl4Var.e];
        vl0 vl0VarE = e(bm4$b.d(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), i4, bm4Var, bm4$b.b(str2), this.e, this.f);
        int iC = c(jL2, list2, list);
        for (int iC2 = c(jL, list2, list); iC2 < iC; iC2++) {
            ((List) list.get(iC2)).add(vl0VarE);
        }
    }

    public final void h(op3 op3Var, List list, List list2, Charset charset) {
        zl4 zl4VarA = this.a ? this.b : null;
        while (true) {
            String strC = op3Var.C(charset);
            if (strC == null) {
                return;
            }
            if (strC.startsWith("Format:")) {
                zl4VarA = zl4.a(strC);
            } else if (strC.startsWith("Dialogue:")) {
                if (zl4VarA == null) {
                    nn2.h("SsaParser", "Skipping dialogue line before complete format: ".concat(strC));
                } else {
                    g(strC, zl4VarA, list, list2);
                }
            }
        }
    }

    public final void i(op3 op3Var, Charset charset) {
        while (true) {
            String strC = op3Var.C(charset);
            if (strC == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strC)) {
                j(op3Var, charset);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strC)) {
                this.d = k(op3Var, charset);
            } else if ("[V4 Styles]".equalsIgnoreCase(strC)) {
                nn2.f("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strC)) {
                return;
            }
        }
    }

    public final void j(op3 op3Var, Charset charset) {
        while (true) {
            String strC = op3Var.C(charset);
            if (strC == null) {
                return;
            }
            if (op3Var.a() != 0 && op3Var.n(charset) == 91) {
                return;
            }
            String[] strArrSplit = strC.split(":");
            if (strArrSplit.length == 2) {
                String strF = de.f(strArrSplit[0].trim());
                strF.getClass();
                if (strF.equals("playresx")) {
                    this.e = Float.parseFloat(strArrSplit[1].trim());
                } else if (strF.equals("playresy")) {
                    try {
                        this.f = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }
}
