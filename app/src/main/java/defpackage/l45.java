package defpackage;

import android.text.Layout$Alignment;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.bluetrum.devicemanager.cmd.Command;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class l45 implements eq4 {
    public static final Pattern b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern f = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern g = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    public static final Pattern h = Pattern.compile("^(\\d+) (\\d+)$");
    public static final l45$a i = new l45$a(30.0f, 1, 1);
    public final XmlPullParserFactory a;

    public l45() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.a = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e2) {
            uy4.a("Couldn't create XmlPullParserFactory instance", e2);
            throw null;
        }
    }

    public static o45 c(o45 o45Var) {
        return o45Var == null ? new o45() : o45Var;
    }

    public static boolean d(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals(JThirdPlatFormInterface.KEY_DATA) || str.equals("information");
    }

    public static Layout$Alignment e(String str) {
        String strF = de.f(str);
        strF.getClass();
        switch (strF) {
            case "center":
                return Layout$Alignment.ALIGN_CENTER;
            case "end":
            case "right":
                return Layout$Alignment.ALIGN_OPPOSITE;
            case "left":
            case "start":
                return Layout$Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    public static int f(XmlPullParser xmlPullParser, int i2) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return i2;
        }
        Matcher matcher = h.matcher(attributeValue);
        if (!matcher.matches()) {
            nn2.h("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return i2;
        }
        boolean z = true;
        try {
            int i3 = Integer.parseInt((String) fw3.n(matcher.group(1)));
            int i4 = Integer.parseInt((String) fw3.n(matcher.group(2)));
            if (i3 == 0 || i4 == 0) {
                z = false;
            }
            fw3.h(z, "Invalid cell resolution %s %s", i3, i4);
            return i4;
        } catch (NumberFormatException unused) {
            nn2.h("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return i2;
        }
    }

    public static void g(String str, o45 o45Var) throws yp4 {
        Matcher matcher;
        String[] strArrH1 = f85.h1(str, "\\s+");
        if (strArrH1.length == 1) {
            matcher = d.matcher(str);
        } else {
            if (strArrH1.length != 2) {
                throw new yp4("Invalid number of entries for fontSize: " + strArrH1.length + ".");
            }
            matcher = d.matcher(strArrH1[1]);
            nn2.h("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new yp4("Invalid expression for fontSize: '" + str + "'.");
        }
        String str2 = (String) fw3.n(matcher.group(3));
        str2.getClass();
        switch (str2) {
            case "%":
                o45Var.C(3);
                break;
            case "em":
                o45Var.C(2);
                break;
            case "px":
                o45Var.C(1);
                break;
            default:
                throw new yp4("Invalid unit for fontSize: '" + str2 + "'.");
        }
        o45Var.B(Float.parseFloat((String) fw3.n(matcher.group(1))));
    }

    public static l45$a h(XmlPullParser xmlPullParser) {
        float f2;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i2 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] strArrH1 = f85.h1(attributeValue2, " ");
            fw3.e(strArrH1.length == 2, "frameRateMultiplier doesn't have 2 parts");
            f2 = Integer.parseInt(strArrH1[0]) / Integer.parseInt(strArrH1[1]);
        } else {
            f2 = 1.0f;
        }
        l45$a l45_a = i;
        int i3 = l45_a.b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i3 = Integer.parseInt(attributeValue3);
        }
        int i4 = l45_a.c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i4 = Integer.parseInt(attributeValue4);
        }
        return new l45$a(i2 * f2, i3, i4);
    }

    public static Map i(XmlPullParser xmlPullParser, Map map, int i2, l45$b l45_b, Map map2, Map map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            if (yh5.e(xmlPullParser, "style")) {
                String strA = yh5.a(xmlPullParser, "style");
                o45 o45VarN = n(xmlPullParser, new o45());
                if (strA != null) {
                    for (String str : o(strA)) {
                        o45VarN.a((o45) map.get(str));
                    }
                }
                String strH = o45VarN.h();
                if (strH != null) {
                    map.put(strH, o45VarN);
                }
            } else if (yh5.e(xmlPullParser, "region")) {
                m45 m45VarL = l(xmlPullParser, i2, l45_b, map);
                if (m45VarL != null) {
                    map2.put(m45VarL.a, m45VarL);
                }
            } else if (yh5.e(xmlPullParser, "metadata")) {
                j(xmlPullParser, map3);
            }
        } while (!yh5.c(xmlPullParser, "head"));
        return map;
    }

    public static void j(XmlPullParser xmlPullParser, Map map) throws XmlPullParserException, IOException {
        String strA;
        do {
            xmlPullParser.next();
            if (yh5.e(xmlPullParser, "image") && (strA = yh5.a(xmlPullParser, "id")) != null) {
                map.put(strA, xmlPullParser.nextText());
            }
        } while (!yh5.c(xmlPullParser, "metadata"));
    }

    public static k45 k(XmlPullParser xmlPullParser, k45 k45Var, Map map, l45$a l45_a) throws yp4 {
        XmlPullParser xmlPullParser2 = xmlPullParser;
        int attributeCount = xmlPullParser2.getAttributeCount();
        String strSubstring = null;
        o45 o45VarN = n(xmlPullParser2, null);
        long jP = -9223372036854775807L;
        long jP2 = -9223372036854775807L;
        long jP3 = -9223372036854775807L;
        String[] strArr = null;
        String str = "";
        int i2 = 0;
        while (i2 < attributeCount) {
            String attributeName = xmlPullParser2.getAttributeName(i2);
            int i3 = attributeCount;
            String attributeValue = xmlPullParser2.getAttributeValue(i2);
            attributeName.getClass();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                    i2++;
                    xmlPullParser2 = xmlPullParser;
                    attributeCount = i3;
                    break;
                case "dur":
                    jP3 = p(attributeValue, l45_a);
                    break;
                case "end":
                    jP2 = p(attributeValue, l45_a);
                    break;
                case "begin":
                    jP = p(attributeValue, l45_a);
                    break;
                case "style":
                    String[] strArrO = o(attributeValue);
                    if (strArrO.length > 0) {
                        strArr = strArrO;
                        break;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        strSubstring = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
            i2++;
            xmlPullParser2 = xmlPullParser;
            attributeCount = i3;
        }
        if (k45Var != null) {
            long j = k45Var.d;
            if (j != -9223372036854775807L) {
                if (jP != -9223372036854775807L) {
                    jP += j;
                }
                if (jP2 != -9223372036854775807L) {
                    jP2 += j;
                }
            }
        }
        long j2 = jP;
        if (jP2 == -9223372036854775807L) {
            if (jP3 != -9223372036854775807L) {
                jP2 = j2 + jP3;
            } else if (k45Var != null) {
                long j3 = k45Var.e;
                if (j3 != -9223372036854775807L) {
                    jP2 = j3;
                }
            }
        }
        return k45.c(xmlPullParser.getName(), j2, jP2, o45VarN, strArr, str, strSubstring, k45Var);
    }

    /* JADX WARN: Code duplicated, block: B:69:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:90:0x0204  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static m45 l(XmlPullParser xmlPullParser, int i2, l45$b l45_b, Map map) {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        int i3;
        float f8;
        float f9;
        String strA;
        o45 o45Var;
        String strA2;
        o45 o45Var2;
        String strA3 = yh5.a(xmlPullParser, "id");
        if (strA3 == null) {
            return null;
        }
        String strA4 = yh5.a(xmlPullParser, "origin");
        if (strA4 == null && (strA2 = yh5.a(xmlPullParser, "style")) != null && (o45Var2 = (o45) map.get(strA2)) != null) {
            strA4 = o45Var2.j();
        }
        int i4 = 2;
        if (strA4 != null) {
            Matcher matcher = f.matcher(strA4);
            Matcher matcher2 = g.matcher(strA4);
            if (matcher.matches()) {
                try {
                    f3 = Float.parseFloat((String) fw3.n(matcher.group(1))) / 100.0f;
                    f2 = Float.parseFloat((String) fw3.n(matcher.group(2))) / 100.0f;
                } catch (NumberFormatException unused) {
                    nn2.h("TtmlParser", "Ignoring region with malformed origin: ".concat(strA4));
                    return null;
                }
            } else {
                if (!matcher2.matches()) {
                    nn2.h("TtmlParser", "Ignoring region with unsupported origin: ".concat(strA4));
                    return null;
                }
                if (l45_b == null) {
                    nn2.h("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strA4));
                    return null;
                }
                try {
                    int i5 = Integer.parseInt((String) fw3.n(matcher2.group(1)));
                    int i6 = Integer.parseInt((String) fw3.n(matcher2.group(2)));
                    float f10 = i5 / l45_b.a;
                    float f11 = i6 / l45_b.b;
                    f3 = f10;
                    f2 = f11;
                } catch (NumberFormatException unused2) {
                    nn2.h("TtmlParser", "Ignoring region with malformed origin: ".concat(strA4));
                    return null;
                }
            }
        } else {
            f2 = BitmapDescriptorFactory.HUE_RED;
            f3 = 0.0f;
        }
        String strA5 = yh5.a(xmlPullParser, "extent");
        if (strA5 == null && (strA = yh5.a(xmlPullParser, "style")) != null && (o45Var = (o45) map.get(strA)) != null) {
            strA5 = o45Var.c();
        }
        if (strA5 != null) {
            Matcher matcher3 = f.matcher(strA5);
            Matcher matcher4 = g.matcher(strA5);
            f4 = 1.0f;
            if (matcher3.matches()) {
                try {
                    f5 = Float.parseFloat((String) fw3.n(matcher3.group(1))) / 100.0f;
                    f9 = Float.parseFloat((String) fw3.n(matcher3.group(2))) / 100.0f;
                } catch (NumberFormatException unused3) {
                    nn2.h("TtmlParser", "Ignoring region with malformed extent: " + strA4);
                    return null;
                }
            } else {
                if (!matcher4.matches()) {
                    nn2.h("TtmlParser", "Ignoring region with unsupported extent: " + strA4);
                    return null;
                }
                if (l45_b == null) {
                    nn2.h("TtmlParser", "Ignoring region with missing tts:extent: " + strA4);
                    return null;
                }
                try {
                    int i7 = Integer.parseInt((String) fw3.n(matcher4.group(1)));
                    int i8 = Integer.parseInt((String) fw3.n(matcher4.group(2)));
                    float f12 = i7 / l45_b.a;
                    f9 = i8 / l45_b.b;
                    f5 = f12;
                } catch (NumberFormatException unused4) {
                    nn2.h("TtmlParser", "Ignoring region with malformed extent: " + strA4);
                    return null;
                }
            }
            f6 = f9;
        } else {
            f4 = 1.0f;
            f5 = 1.0f;
            f6 = 1.0f;
        }
        String strA6 = yh5.a(xmlPullParser, "displayAlign");
        int i9 = 0;
        if (strA6 != null) {
            String strF = de.f(strA6);
            strF.getClass();
            if (strF.equals("center")) {
                f8 = f2 + (f6 / 2.0f);
                i4 = 1;
            } else if (strF.equals("after")) {
                f8 = f2 + f6;
            } else {
                i2 = i2;
                i4 = 2;
                f7 = f2;
                i4 = 0;
            }
            f7 = f8;
        } else {
            i2 = i2;
            i4 = 2;
            f7 = f2;
            i4 = 0;
        }
        float f13 = f4 / i2;
        String strA7 = yh5.a(xmlPullParser, "writingMode");
        if (strA7 != null) {
            String strF2 = de.f(strA7);
            strF2.getClass();
            switch (strF2.hashCode()) {
                case 3694:
                    if (!strF2.equals("tb")) {
                        i9 = -1;
                    }
                    break;
                case 3553396:
                    i9 = !strF2.equals("tblr") ? -1 : 1;
                    break;
                case 3553576:
                    i9 = !strF2.equals("tbrl") ? -1 : i4;
                    break;
                default:
                    i9 = -1;
                    break;
            }
            switch (i9) {
                case 0:
                case 1:
                    i3 = i4;
                    break;
                case 2:
                    i3 = 1;
                    break;
                default:
                    i3 = Integer.MIN_VALUE;
                    break;
            }
        } else {
            i3 = Integer.MIN_VALUE;
        }
        return new m45(strA3, f3, f7, 0, i4, f5, f6, 1, f13, i3);
    }

    public static float m(String str) {
        Matcher matcher = e.matcher(str);
        if (!matcher.matches()) {
            nn2.h("TtmlParser", "Invalid value for shear: " + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) fw3.n(matcher.group(1)))));
        } catch (NumberFormatException e2) {
            nn2.i("TtmlParser", "Failed to parse shear: " + str, e2);
            return Float.MAX_VALUE;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static o45 n(XmlPullParser xmlPullParser, o45 o45Var) {
        byte b2;
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            String attributeValue = xmlPullParser.getAttributeValue(i2);
            String attributeName = xmlPullParser.getAttributeName(i2);
            attributeName.getClass();
            switch (attributeName.hashCode()) {
                case -1550943582:
                    b2 = attributeName.equals("fontStyle") ? (byte) 0 : (byte) -1;
                    break;
                case -1289044182:
                    b2 = attributeName.equals("extent") ? (byte) 1 : (byte) -1;
                    break;
                case -1224696685:
                    b2 = attributeName.equals("fontFamily") ? (byte) 2 : (byte) -1;
                    break;
                case -1065511464:
                    b2 = attributeName.equals("textAlign") ? (byte) 3 : (byte) -1;
                    break;
                case -1008619738:
                    b2 = attributeName.equals("origin") ? (byte) 4 : (byte) -1;
                    break;
                case -879295043:
                    b2 = attributeName.equals("textDecoration") ? (byte) 5 : (byte) -1;
                    break;
                case -734428249:
                    b2 = attributeName.equals("fontWeight") ? (byte) 6 : (byte) -1;
                    break;
                case 3355:
                    b2 = attributeName.equals("id") ? (byte) 7 : (byte) -1;
                    break;
                case 3511770:
                    b2 = attributeName.equals("ruby") ? (byte) 8 : (byte) -1;
                    break;
                case 94842723:
                    b2 = attributeName.equals("color") ? (byte) 9 : (byte) -1;
                    break;
                case 109403361:
                    b2 = attributeName.equals("shear") ? (byte) 10 : (byte) -1;
                    break;
                case 110138194:
                    b2 = attributeName.equals("textCombine") ? Command.INFO_AUTO_ANSWER : (byte) -1;
                    break;
                case 365601008:
                    b2 = attributeName.equals("fontSize") ? (byte) 12 : (byte) -1;
                    break;
                case 921125321:
                    b2 = attributeName.equals("textEmphasis") ? Command.INFO_IS_TWS : (byte) -1;
                    break;
                case 1115953443:
                    b2 = attributeName.equals("rubyPosition") ? (byte) 14 : (byte) -1;
                    break;
                case 1287124693:
                    b2 = attributeName.equals("backgroundColor") ? (byte) 15 : (byte) -1;
                    break;
                case 1754920356:
                    b2 = attributeName.equals("multiRowAlign") ? Command.INFO_FW_CHECKSUM : (byte) -1;
                    break;
                default:
                    b2 = -1;
                    break;
            }
            switch (b2) {
                case 0:
                    o45Var = c(o45Var).E("italic".equalsIgnoreCase(attributeValue));
                    break;
                case 1:
                    o45Var = c(o45Var).y(attributeValue);
                    break;
                case 2:
                    o45Var = c(o45Var).A(attributeValue);
                    break;
                case 3:
                    o45Var = c(o45Var).L(e(attributeValue));
                    break;
                case 4:
                    o45Var = c(o45Var).H(attributeValue);
                    break;
                case 5:
                    String strF = de.f(attributeValue);
                    strF.getClass();
                    switch (strF) {
                        case "nounderline":
                            o45Var = c(o45Var).O(false);
                            break;
                        case "underline":
                            o45Var = c(o45Var).O(true);
                            break;
                        case "nolinethrough":
                            o45Var = c(o45Var).F(false);
                            break;
                        case "linethrough":
                            o45Var = c(o45Var).F(true);
                            break;
                    }
                    break;
                case 6:
                    o45Var = c(o45Var).x("bold".equalsIgnoreCase(attributeValue));
                    break;
                case 7:
                    if ("style".equals(xmlPullParser.getName())) {
                        o45Var = c(o45Var).D(attributeValue);
                    }
                    break;
                case 8:
                    String strF2 = de.f(attributeValue);
                    strF2.getClass();
                    switch (strF2) {
                        case "baseContainer":
                        case "base":
                            o45Var = c(o45Var).J(2);
                            break;
                        case "container":
                            o45Var = c(o45Var).J(1);
                            break;
                        case "delimiter":
                            o45Var = c(o45Var).J(4);
                            break;
                        case "textContainer":
                        case "text":
                            o45Var = c(o45Var).J(3);
                            break;
                    }
                    break;
                case 9:
                    o45Var = c(o45Var);
                    try {
                        o45Var.z(sf0.c(attributeValue));
                    } catch (IllegalArgumentException unused) {
                        nn2.h("TtmlParser", "Failed parsing color value: " + attributeValue);
                    }
                    break;
                case 10:
                    o45Var = c(o45Var).K(m(attributeValue));
                    break;
                case 11:
                    String strF3 = de.f(attributeValue);
                    strF3.getClass();
                    if (strF3.equals("all")) {
                        o45Var = c(o45Var).M(true);
                    } else if (strF3.equals("none")) {
                        o45Var = c(o45Var).M(false);
                    }
                    break;
                case 12:
                    try {
                        o45Var = c(o45Var);
                        g(attributeValue, o45Var);
                    } catch (yp4 unused2) {
                        nn2.h("TtmlParser", "Failed parsing fontSize value: " + attributeValue);
                    }
                    break;
                case 13:
                    o45Var = c(o45Var).N(kx4.a(attributeValue));
                    break;
                case 14:
                    String strF4 = de.f(attributeValue);
                    strF4.getClass();
                    if (strF4.equals("before")) {
                        o45Var = c(o45Var).I(1);
                    } else if (strF4.equals("after")) {
                        o45Var = c(o45Var).I(2);
                    }
                    break;
                case 15:
                    o45Var = c(o45Var);
                    try {
                        o45Var.w(sf0.c(attributeValue));
                    } catch (IllegalArgumentException unused3) {
                        nn2.h("TtmlParser", "Failed parsing background value: " + attributeValue);
                    }
                    break;
                case 16:
                    o45Var = c(o45Var).G(e(attributeValue));
                    break;
            }
        }
        return o45Var;
    }

    public static String[] o(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : f85.h1(strTrim, "\\s+");
    }

    public static long p(String str, l45$a l45_a) throws yp4 {
        double d2;
        double d3;
        Matcher matcher = b.matcher(str);
        if (matcher.matches()) {
            double d4 = (Long.parseLong((String) fw3.n(matcher.group(1))) * 3600) + (Long.parseLong((String) fw3.n(matcher.group(2))) * 60) + Long.parseLong((String) fw3.n(matcher.group(3)));
            String strGroup = matcher.group(4);
            double d5 = d4 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d);
            String strGroup2 = matcher.group(5);
            double d6 = d5 + (strGroup2 != null ? Long.parseLong(strGroup2) / l45_a.a : 0.0d);
            String strGroup3 = matcher.group(6);
            return (long) ((d6 + (strGroup3 != null ? (Long.parseLong(strGroup3) / ((double) l45_a.b)) / ((double) l45_a.a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = c.matcher(str);
        if (!matcher2.matches()) {
            throw new yp4("Malformed time expression: " + str);
        }
        double d7 = Double.parseDouble((String) fw3.n(matcher2.group(1)));
        String str2 = (String) fw3.n(matcher2.group(2));
        str2.getClass();
        switch (str2) {
            case "f":
                d2 = l45_a.a;
                d7 /= d2;
                return (long) (d7 * 1000000.0d);
            case "h":
                d3 = 3600.0d;
                break;
            case "m":
                d3 = 60.0d;
                break;
            case "t":
                d2 = l45_a.c;
                d7 /= d2;
                return (long) (d7 * 1000000.0d);
            case "ms":
                d2 = 1000.0d;
                d7 /= d2;
                return (long) (d7 * 1000000.0d);
            default:
                return (long) (d7 * 1000000.0d);
        }
        d7 *= d3;
        return (long) (d7 * 1000000.0d);
    }

    public static l45$b q(XmlPullParser xmlPullParser) {
        String strA = yh5.a(xmlPullParser, "extent");
        if (strA == null) {
            return null;
        }
        Matcher matcher = g.matcher(strA);
        if (!matcher.matches()) {
            nn2.h("TtmlParser", "Ignoring non-pixel tts extent: ".concat(strA));
            return null;
        }
        try {
            return new l45$b(Integer.parseInt((String) fw3.n(matcher.group(1))), Integer.parseInt((String) fw3.n(matcher.group(2))));
        } catch (NumberFormatException unused) {
            nn2.h("TtmlParser", "Ignoring malformed tts extent: ".concat(strA));
            return null;
        }
    }

    @Override // defpackage.eq4
    public void a(byte[] bArr, int i2, int i3, eq4$b eq4_b, wj0 wj0Var) {
        yj2.c(b(bArr, i2, i3), eq4_b, wj0Var);
    }

    @Override // defpackage.eq4
    public wp4 b(byte[] bArr, int i2, int i3) {
        wp4 wp4Var;
        wp4 wp4Var2 = null;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.a.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new m45(""));
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i2, i3), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            int eventType = xmlPullParserNewPullParser.getEventType();
            l45$a l45_aH = i;
            p45 p45Var = null;
            l45$b l45_bQ = null;
            int i4 = 0;
            int iF = 15;
            while (eventType != 1) {
                k45 k45Var = (k45) arrayDeque.peek();
                if (i4 == 0) {
                    wp4Var = wp4Var2;
                    try {
                        String name = xmlPullParserNewPullParser.getName();
                        if (eventType == 2) {
                            if ("tt".equals(name)) {
                                l45_aH = h(xmlPullParserNewPullParser);
                                iF = f(xmlPullParserNewPullParser, 15);
                                l45_bQ = q(xmlPullParserNewPullParser);
                            }
                            l45$b l45_b = l45_bQ;
                            l45$a l45_a = l45_aH;
                            int i5 = iF;
                            if (d(name)) {
                                if ("head".equals(name)) {
                                    i(xmlPullParserNewPullParser, map, i5, l45_b, map2, map3);
                                } else {
                                    try {
                                        k45 k45VarK = k(xmlPullParserNewPullParser, k45Var, map2, l45_a);
                                        arrayDeque.push(k45VarK);
                                        if (k45Var != null) {
                                            k45Var.a(k45VarK);
                                        }
                                    } catch (yp4 e2) {
                                        nn2.i("TtmlParser", "Suppressing parser error", e2);
                                        i4++;
                                    }
                                }
                                iF = i5;
                                l45_aH = l45_a;
                                l45_bQ = l45_b;
                            } else {
                                nn2.f("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                            }
                            i4++;
                            iF = i5;
                            l45_aH = l45_a;
                            l45_bQ = l45_b;
                        } else if (eventType == 4) {
                            ((k45) fw3.n(k45Var)).a(k45.d(xmlPullParserNewPullParser.getText()));
                        } else if (eventType == 3) {
                            if (xmlPullParserNewPullParser.getName().equals("tt")) {
                                p45Var = new p45((k45) fw3.n((k45) arrayDeque.peek()), map, map2, map3);
                            }
                            arrayDeque.pop();
                        }
                    } catch (IOException e3) {
                        e = e3;
                        wk0.a("Unexpected error when reading input.", e);
                        return wp4Var;
                    } catch (XmlPullParserException e4) {
                        e = e4;
                        wk0.a("Unable to decode source", e);
                        return wp4Var;
                    }
                } else {
                    wp4Var = wp4Var2;
                    if (eventType == 2) {
                        i4++;
                    } else if (eventType == 3) {
                        i4--;
                    }
                }
                xmlPullParserNewPullParser.next();
                eventType = xmlPullParserNewPullParser.getEventType();
                wp4Var2 = wp4Var;
            }
            wp4Var = wp4Var2;
            return (wp4) fw3.n(p45Var);
        } catch (IOException e5) {
            e = e5;
            wp4Var = wp4Var2;
        } catch (XmlPullParserException e6) {
            e = e6;
            wp4Var = wp4Var2;
        }
    }
}
