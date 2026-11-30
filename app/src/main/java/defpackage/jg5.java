package defpackage;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.bluetrum.utils.BluetoothUtils;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class jg5 {
    public static final Pattern a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*+)?$");
    public static final Pattern b = Pattern.compile("(\\S+?):(\\S+)");
    public static final Map c;
    public static final Map d;

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA)));
        map.put("lime", Integer.valueOf(Color.rgb(0, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA)));
        map.put("red", Integer.valueOf(Color.rgb(BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, 0, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, 0, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        d = Collections.unmodifiableMap(map2);
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, Set set, int i, int i2) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Map map = c;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str)).intValue()), i, i2, 33);
            } else {
                Map map2 = d;
                if (map2.containsKey(str)) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str)).intValue()), i, i2, 33);
                }
            }
        }
    }

    public static void b(String str, SpannableStringBuilder spannableStringBuilder) {
        str.getClass();
        switch (str) {
            case "gt":
                spannableStringBuilder.append('>');
                break;
            case "lt":
                spannableStringBuilder.append('<');
                break;
            case "amp":
                spannableStringBuilder.append('&');
                break;
            case "nbsp":
                spannableStringBuilder.append(' ');
                break;
            default:
                nn2.h("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
                break;
        }
    }

    public static void c(SpannableStringBuilder spannableStringBuilder, String str, jg5$c jg5_c, List list, List list2) {
        int iJ = j(list2, str, jg5_c);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, jg5$b.b());
        int i = jg5_c.b;
        int length = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if ("rt".equals(jg5$b.c((jg5$b) arrayList.get(i2)).a)) {
                jg5$b jg5_b = (jg5$b) arrayList.get(i2);
                int iH = h(j(list2, str, jg5$b.c(jg5_b)), iJ, 1);
                int i3 = jg5$b.c(jg5_b).b - length;
                int iD = jg5$b.d(jg5_b) - length;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i3, iD);
                spannableStringBuilder.delete(i3, iD);
                spannableStringBuilder.setSpan(new i94(charSequenceSubSequence.toString(), iH), i, i3, 33);
                length += charSequenceSubSequence.length();
                i = i3;
            }
        }
    }

    public static void d(String str, jg5$c jg5_c, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i = jg5_c.b;
        int length = spannableStringBuilder.length();
        String str2 = jg5_c.a;
        str2.getClass();
        switch (str2) {
            case "":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i, length, 33);
                break;
            case "c":
                a(spannableStringBuilder, jg5_c.d, i, length);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
                break;
            case "v":
                f(spannableStringBuilder, jg5_c.c, i, length);
                break;
            case "ruby":
                c(spannableStringBuilder, str, jg5_c, list, list2);
                break;
            default:
                return;
        }
        List listI = i(list2, str, jg5_c);
        for (int i2 = 0; i2 < listI.size(); i2++) {
            e(spannableStringBuilder, ((jg5$d) listI.get(i2)).b, i, length);
        }
    }

    public static void e(SpannableStringBuilder spannableStringBuilder, hg5 hg5Var, int i, int i2) {
        if (hg5Var == null) {
            return;
        }
        if (hg5Var.i() != -1) {
            fk4.b(spannableStringBuilder, new StyleSpan(hg5Var.i()), i, i2, 33);
        }
        if (hg5Var.l()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (hg5Var.m()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (hg5Var.k()) {
            fk4.b(spannableStringBuilder, new ForegroundColorSpan(hg5Var.c()), i, i2, 33);
        }
        if (hg5Var.j()) {
            fk4.b(spannableStringBuilder, new BackgroundColorSpan(hg5Var.a()), i, i2, 33);
        }
        if (hg5Var.d() != null) {
            fk4.b(spannableStringBuilder, new TypefaceSpan(hg5Var.d()), i, i2, 33);
        }
        int iF = hg5Var.f();
        if (iF == 1) {
            fk4.b(spannableStringBuilder, new AbsoluteSizeSpan((int) hg5Var.e(), true), i, i2, 33);
        } else if (iF == 2) {
            fk4.b(spannableStringBuilder, new RelativeSizeSpan(hg5Var.e()), i, i2, 33);
        } else if (iF == 3) {
            fk4.b(spannableStringBuilder, new RelativeSizeSpan(hg5Var.e() / 100.0f), i, i2, 33);
        }
        if (hg5Var.b()) {
            spannableStringBuilder.setSpan(new w32(), i, i2, 33);
        }
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        spannableStringBuilder.setSpan(new xd5(str), i, i2, 33);
    }

    public static int g(String str, int i) {
        int iIndexOf = str.indexOf(62, i);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    public static int h(int i, int i2, int i3) {
        if (i != -1) {
            return i;
        }
        if (i2 != -1) {
            return i2;
        }
        if (i3 != -1) {
            return i3;
        }
        ce4.a();
        return 0;
    }

    public static List i(List list, String str, jg5$c jg5_c) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            hg5 hg5Var = (hg5) list.get(i);
            int iH = hg5Var.h(str, jg5_c.a, jg5_c.d, jg5_c.c);
            if (iH > 0) {
                arrayList.add(new jg5$d(iH, hg5Var));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static int j(List list, String str, jg5$c jg5_c) {
        List listI = i(list, str, jg5_c);
        for (int i = 0; i < listI.size(); i++) {
            hg5 hg5Var = ((jg5$d) listI.get(i)).b;
            if (hg5Var.g() != -1) {
                return hg5Var.g();
            }
        }
        return -1;
    }

    public static String k(String str) {
        String strTrim = str.trim();
        fw3.d(!strTrim.isEmpty());
        return f85.i1(strTrim, "[ \\.]")[0];
    }

    public static boolean l(String str) {
        str.getClass();
        switch (str) {
            case "b":
            case "c":
            case "i":
            case "u":
            case "v":
            case "rt":
            case "lang":
            case "ruby":
                return true;
            default:
                return false;
        }
    }

    public static vl0 m(CharSequence charSequence) {
        jg5$e jg5_e = new jg5$e();
        jg5_e.c = charSequence;
        return jg5_e.g().a();
    }

    public static ig5 n(op3 op3Var, List list) {
        String strB = op3Var.B();
        if (strB == null) {
            return null;
        }
        Pattern pattern = a;
        Matcher matcher = pattern.matcher(strB);
        if (matcher.matches()) {
            return o(null, matcher, op3Var, list);
        }
        String strB2 = op3Var.B();
        if (strB2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(strB2);
        if (matcher2.matches()) {
            return o(strB.trim(), matcher2, op3Var, list);
        }
        return null;
    }

    public static ig5 o(String str, Matcher matcher, op3 op3Var, List list) {
        jg5$e jg5_e = new jg5$e();
        try {
            jg5_e.a = mg5.c((String) fw3.n(matcher.group(1)));
            jg5_e.b = mg5.c((String) fw3.n(matcher.group(2)));
            q((String) fw3.n(matcher.group(3)), jg5_e);
            StringBuilder sb = new StringBuilder();
            String strB = op3Var.B();
            while (!TextUtils.isEmpty(strB)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strB.trim());
                strB = op3Var.B();
            }
            jg5_e.c = r(str, sb.toString(), list);
            return jg5_e.a();
        } catch (IllegalArgumentException unused) {
            nn2.h("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    public static vl0$b p(String str) {
        jg5$e jg5_e = new jg5$e();
        q(str, jg5_e);
        return jg5_e.g();
    }

    public static void q(String str, jg5$e jg5_e) {
        Matcher matcher = b.matcher(str);
        while (matcher.find()) {
            String str2 = (String) fw3.n(matcher.group(1));
            String str3 = (String) fw3.n(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    t(str3, jg5_e);
                } else if ("align".equals(str2)) {
                    jg5_e.d = w(str3);
                } else if ("position".equals(str2)) {
                    v(str3, jg5_e);
                } else if ("size".equals(str2)) {
                    jg5_e.j = mg5.b(str3);
                } else if ("vertical".equals(str2)) {
                    jg5_e.k = x(str3);
                } else {
                    nn2.h("WebvttCueParser", "Unknown cue setting " + str2 + ":" + str3);
                }
            } catch (NumberFormatException unused) {
                nn2.h("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    public static SpannedString r(String str, String str2, List list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < str2.length()) {
            char cCharAt = str2.charAt(i);
            if (cCharAt == '&') {
                i++;
                int iIndexOf = str2.indexOf(59, i);
                int iIndexOf2 = str2.indexOf(32, i);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    b(str2.substring(i, iIndexOf), spannableStringBuilder);
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i++;
            } else {
                int iG = i + 1;
                if (iG < str2.length()) {
                    boolean z = str2.charAt(iG) == '/';
                    iG = g(str2, iG);
                    int i2 = iG - 2;
                    boolean z2 = str2.charAt(i2) == '/';
                    int i3 = i + (z ? 2 : 1);
                    if (!z2) {
                        i2 = iG - 1;
                    }
                    String strSubstring = str2.substring(i3, i2);
                    if (!strSubstring.trim().isEmpty()) {
                        String strK = k(strSubstring);
                        if (l(strK)) {
                            if (z) {
                                while (!arrayDeque.isEmpty()) {
                                    jg5$c jg5_c = (jg5$c) arrayDeque.pop();
                                    d(str, jg5_c, arrayList, spannableStringBuilder, list);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new jg5$b(jg5_c, spannableStringBuilder.length(), null));
                                    }
                                    if (jg5_c.a.equals(strK)) {
                                        break;
                                    }
                                }
                            } else if (!z2) {
                                arrayDeque.push(jg5$c.a(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i = iG;
            }
        }
        while (!arrayDeque.isEmpty()) {
            d(str, (jg5$c) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        d(str, jg5$c.b(), Collections.EMPTY_LIST, spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    public static int s(String str) {
        str.getClass();
        switch (str) {
            case "center":
            case "middle":
                return 1;
            case "end":
                return 2;
            case "start":
                return 0;
            default:
                nn2.h("WebvttCueParser", "Invalid anchor value: ".concat(str));
                return Integer.MIN_VALUE;
        }
    }

    public static void t(String str, jg5$e jg5_e) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            jg5_e.g = s(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            jg5_e.e = mg5.b(str);
            jg5_e.f = 0;
        } else {
            jg5_e.e = Integer.parseInt(str);
            jg5_e.f = 1;
        }
    }

    public static int u(String str) {
        str.getClass();
        switch (str) {
            case "line-left":
            case "start":
                return 0;
            case "center":
            case "middle":
                return 1;
            case "line-right":
            case "end":
                return 2;
            default:
                nn2.h("WebvttCueParser", "Invalid anchor value: ".concat(str));
                return Integer.MIN_VALUE;
        }
    }

    public static void v(String str, jg5$e jg5_e) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            jg5_e.i = u(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        jg5_e.h = mg5.b(str);
    }

    public static int w(String str) {
        str.getClass();
        switch (str) {
            case "center":
            case "middle":
                return 2;
            case "end":
                return 3;
            case "left":
                return 4;
            case "right":
                return 5;
            case "start":
                return 1;
            default:
                nn2.h("WebvttCueParser", "Invalid alignment value: ".concat(str));
                return 2;
        }
    }

    public static int x(String str) {
        str.getClass();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        nn2.h("WebvttCueParser", "Invalid 'vertical' value: ".concat(str));
        return Integer.MIN_VALUE;
    }
}
