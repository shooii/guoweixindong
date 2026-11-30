package defpackage;

import com.google.common.collect.p;
import com.google.common.collect.p$a;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class zh5 {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static boolean a(String str) {
        if (str == null) {
            return false;
        }
        for (String str2 : a) {
            if (str.contains(str2 + "=\"1\"")) {
                return true;
            }
        }
        return false;
    }

    public static u13 b(String str) {
        try {
            return c(str);
        } catch (NumberFormatException | XmlPullParserException | rp3 unused) {
            nn2.h("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    public static u13 c(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!yh5.e(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw rp3.createForMalformedContainer("Couldn't find xmp metadata", null);
        }
        p pVarOf = p.of();
        long jF = -9223372036854775807L;
        do {
            xmlPullParserNewPullParser.next();
            if (yh5.e(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!e(xmlPullParserNewPullParser)) {
                    return null;
                }
                jF = f(xmlPullParserNewPullParser);
                pVarOf = d(xmlPullParserNewPullParser);
            } else if (yh5.e(xmlPullParserNewPullParser, "Container:Directory")) {
                pVarOf = g(xmlPullParserNewPullParser, "Container", "Item");
            } else if (yh5.e(xmlPullParserNewPullParser, "GContainer:Directory")) {
                pVarOf = g(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!yh5.c(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (pVarOf.isEmpty()) {
            return null;
        }
        return new u13(jF, pVarOf);
    }

    public static p d(XmlPullParser xmlPullParser) {
        for (String str : c) {
            String strA = yh5.a(xmlPullParser, str);
            if (strA != null) {
                return p.of(new u13$a("image/jpeg", "Primary", 0L, 0L), new u13$a("video/mp4", "MotionPhoto", Long.parseLong(strA), 0L));
            }
        }
        return p.of();
    }

    public static boolean e(XmlPullParser xmlPullParser) {
        for (String str : a) {
            String strA = yh5.a(xmlPullParser, str);
            if (strA != null) {
                return Integer.parseInt(strA) == 1;
            }
        }
        return false;
    }

    public static long f(XmlPullParser xmlPullParser) {
        for (String str : b) {
            String strA = yh5.a(xmlPullParser, str);
            if (strA != null) {
                long j = Long.parseLong(strA);
                if (j == -1) {
                    return -9223372036854775807L;
                }
                return j;
            }
        }
        return -9223372036854775807L;
    }

    public static p g(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        p$a p_aBuilder = p.builder();
        String str3 = str + ":Item";
        String str4 = str + ":Directory";
        do {
            xmlPullParser.next();
            if (yh5.e(xmlPullParser, str3)) {
                String strA = yh5.a(xmlPullParser, str2 + ":Mime");
                String strA2 = yh5.a(xmlPullParser, str2 + ":Semantic");
                String strA3 = yh5.a(xmlPullParser, str2 + ":Length");
                String strA4 = yh5.a(xmlPullParser, str2 + ":Padding");
                if (strA == null || strA2 == null) {
                    return p.of();
                }
                p_aBuilder.j(new u13$a(strA, strA2, strA3 != null ? Long.parseLong(strA3) : 0L, strA4 != null ? Long.parseLong(strA4) : 0L));
            }
        } while (!yh5.c(xmlPullParser, str4));
        return p_aBuilder.n();
    }
}
