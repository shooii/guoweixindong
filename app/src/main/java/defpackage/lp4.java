package defpackage;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.google.common.collect.p;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lp4 implements eq4 {
    public static final Pattern d = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");
    public static final Pattern e = Pattern.compile("\\{\\\\.*?\\}");
    public final StringBuilder a = new StringBuilder();
    public final ArrayList b = new ArrayList();
    public final op3 c = new op3();

    private Charset d(op3 op3Var) {
        Charset charsetA0 = op3Var.a0();
        return charsetA0 != null ? charsetA0 : StandardCharsets.UTF_8;
    }

    public static float e(int i) {
        if (i == 0) {
            return 0.08f;
        }
        if (i == 1) {
            return 0.5f;
        }
        if (i == 2) {
            return 0.92f;
        }
        ce4.a();
        return BitmapDescriptorFactory.HUE_RED;
    }

    public static long f(Matcher matcher, int i) {
        String strGroup = matcher.group(i + 1);
        long j = (strGroup != null ? Long.parseLong(strGroup) * JConstants.HOUR : 0L) + (Long.parseLong((String) fw3.n(matcher.group(i + 2))) * JConstants.MIN) + (Long.parseLong((String) fw3.n(matcher.group(i + 3))) * 1000);
        String strGroup2 = matcher.group(i + 4);
        if (strGroup2 != null) {
            j += Long.parseLong(strGroup2);
        }
        return j * 1000;
    }

    @Override // defpackage.eq4
    public void a(byte[] bArr, int i, int i2, eq4$b eq4_b, wj0 wj0Var) {
        int i3;
        StringBuilder sb;
        String str;
        this.c.d0(bArr, i + i2);
        this.c.f0(i);
        Charset charsetD = d(this.c);
        long j = -9223372036854775807L;
        ArrayList arrayList = (eq4_b.a == -9223372036854775807L || !eq4_b.b) ? null : new ArrayList();
        while (true) {
            String strC = this.c.C(charsetD);
            i3 = 0;
            if (strC == null) {
                break;
            }
            if (!strC.isEmpty()) {
                try {
                    Integer.parseInt(strC);
                    String strC2 = this.c.C(charsetD);
                    if (strC2 == null) {
                        nn2.h("SubripParser", "Unexpected end");
                        break;
                    }
                    Matcher matcher = d.matcher(strC2);
                    if (matcher.matches()) {
                        long jF = f(matcher, 1);
                        long jF2 = f(matcher, 6);
                        this.a.setLength(0);
                        this.b.clear();
                        String strC3 = this.c.C(charsetD);
                        while (true) {
                            boolean zIsEmpty = TextUtils.isEmpty(strC3);
                            sb = this.a;
                            if (zIsEmpty) {
                                break;
                            }
                            if (sb.length() > 0) {
                                this.a.append("<br>");
                            }
                            this.a.append(g(strC3, this.b));
                            strC3 = this.c.C(charsetD);
                        }
                        Spanned spannedFromHtml = Html.fromHtml(sb.toString());
                        while (true) {
                            if (i3 >= this.b.size()) {
                                str = null;
                                break;
                            }
                            str = (String) this.b.get(i3);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                        long j2 = j;
                        long j3 = eq4_b.a;
                        if (j3 == j2 || jF2 >= j3) {
                            wj0Var.accept(new dm0(p.of(c(spannedFromHtml, str)), jF, jF2 - jF));
                        } else if (arrayList != null) {
                            arrayList.add(new dm0(p.of(c(spannedFromHtml, str)), jF, jF2 - jF));
                        }
                        j = j2;
                    } else {
                        nn2.h("SubripParser", "Skipping invalid timing: ".concat(strC2));
                    }
                } catch (NumberFormatException unused) {
                    nn2.h("SubripParser", "Skipping invalid index: ".concat(strC));
                }
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                wj0Var.accept((dm0) obj);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b6  */
    public final vl0 c(Spanned spanned, String str) {
        vl0$b vl0_bO = new vl0$b().o(spanned);
        if (str == null) {
            return vl0_bO.a();
        }
        switch (str.hashCode()) {
            case -685620710:
                if (!str.equals("{\\an1}")) {
                    vl0_bO.l(1);
                } else {
                    vl0_bO.l(0);
                }
                break;
            case -685620679:
                str.equals("{\\an2}");
                vl0_bO.l(1);
                break;
            case -685620648:
                if (!str.equals("{\\an3}")) {
                    vl0_bO.l(1);
                } else {
                    vl0_bO.l(2);
                }
                break;
            case -685620617:
                if (!str.equals("{\\an4}")) {
                    vl0_bO.l(1);
                } else {
                    vl0_bO.l(0);
                }
                break;
            case -685620586:
                str.equals("{\\an5}");
                vl0_bO.l(1);
                break;
            case -685620555:
                if (!str.equals("{\\an6}")) {
                    vl0_bO.l(1);
                } else {
                    vl0_bO.l(2);
                }
                break;
            case -685620524:
                if (!str.equals("{\\an7}")) {
                    vl0_bO.l(1);
                } else {
                    vl0_bO.l(0);
                }
                break;
            case -685620493:
                str.equals("{\\an8}");
                vl0_bO.l(1);
                break;
            case -685620462:
                if (!str.equals("{\\an9}")) {
                    vl0_bO.l(1);
                } else {
                    vl0_bO.l(2);
                }
                break;
            default:
                vl0_bO.l(1);
                break;
        }
        switch (str.hashCode()) {
            case -685620710:
                if (!str.equals("{\\an1}")) {
                    vl0_bO.i(1);
                } else {
                    vl0_bO.i(2);
                }
                break;
            case -685620679:
                if (!str.equals("{\\an2}")) {
                    vl0_bO.i(1);
                } else {
                    vl0_bO.i(2);
                }
                break;
            case -685620648:
                if (!str.equals("{\\an3}")) {
                    vl0_bO.i(1);
                } else {
                    vl0_bO.i(2);
                }
                break;
            case -685620617:
                str.equals("{\\an4}");
                vl0_bO.i(1);
                break;
            case -685620586:
                str.equals("{\\an5}");
                vl0_bO.i(1);
                break;
            case -685620555:
                str.equals("{\\an6}");
                vl0_bO.i(1);
                break;
            case -685620524:
                if (!str.equals("{\\an7}")) {
                    vl0_bO.i(1);
                } else {
                    vl0_bO.i(0);
                }
                break;
            case -685620493:
                if (!str.equals("{\\an8}")) {
                    vl0_bO.i(1);
                } else {
                    vl0_bO.i(0);
                }
                break;
            case -685620462:
                if (!str.equals("{\\an9}")) {
                    vl0_bO.i(1);
                } else {
                    vl0_bO.i(0);
                }
                break;
            default:
                vl0_bO.i(1);
                break;
        }
        return vl0_bO.k(e(vl0_bO.d())).h(e(vl0_bO.c()), 0).a();
    }

    public final String g(String str, ArrayList arrayList) {
        String strTrim = str.trim();
        StringBuilder sb = new StringBuilder(strTrim);
        Matcher matcher = e.matcher(strTrim);
        int i = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i;
            int length = strGroup.length();
            sb.replace(iStart, iStart + length, "");
            i += length;
        }
        return sb.toString();
    }
}
