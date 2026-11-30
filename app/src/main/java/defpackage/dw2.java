package defpackage;

import com.google.common.collect.c0;
import com.google.common.collect.q;
import com.google.common.collect.z;
import com.huawei.hms.framework.common.ContainerUtils;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dw2 {
    public final String a;
    public final String b;
    public final q c;
    public String d;
    public int e;
    public dn3 f;
    public static final q g = q.of("charset", de.f(StandardCharsets.UTF_8.name()));
    public static final v90 h = v90.f().b(v90.l().p()).b(v90.k(' ')).b(v90.r("()<>@,;:\\\"/[]?="));
    public static final v90 i = v90.f().b(v90.r("\"\\\r"));
    public static final v90 j = v90.d(" \t\r\n");
    public static final Map k = z.n();
    public static final dw2 l = d("*", "*");
    public static final dw2 m = d("text", "*");
    public static final dw2 n = d("image", "*");
    public static final dw2 o = d("audio", "*");
    public static final dw2 p = d("video", "*");
    public static final dw2 q = d("application", "*");
    public static final dw2 r = d("font", "*");
    public static final dw2 s = e("text", "cache-manifest");
    public static final dw2 t = e("text", "css");
    public static final dw2 u = e("text", "csv");
    public static final dw2 v = e("text", "html");
    public static final dw2 w = e("text", "calendar");
    public static final dw2 x = e("text", "markdown");
    public static final dw2 y = e("text", "plain");
    public static final dw2 z = e("text", "javascript");
    public static final dw2 A = e("text", "tab-separated-values");
    public static final dw2 B = e("text", "vcard");
    public static final dw2 C = e("text", "vnd.wap.wml");
    public static final dw2 D = e("text", "xml");
    public static final dw2 E = e("text", "vtt");
    public static final dw2 F = d("image", "bmp");
    public static final dw2 G = d("image", "x-canon-crw");
    public static final dw2 H = d("image", "gif");
    public static final dw2 I = d("image", "vnd.microsoft.icon");
    public static final dw2 J = d("image", "jpeg");
    public static final dw2 K = d("image", "png");
    public static final dw2 L = d("image", "vnd.adobe.photoshop");
    public static final dw2 M = e("image", "svg+xml");
    public static final dw2 N = d("image", "tiff");
    public static final dw2 O = d("image", "webp");
    public static final dw2 P = d("image", "heif");
    public static final dw2 Q = d("image", "jp2");
    public static final dw2 R = d("audio", "mp4");
    public static final dw2 S = d("audio", "mpeg");
    public static final dw2 T = d("audio", "ogg");
    public static final dw2 U = d("audio", "webm");
    public static final dw2 V = d("audio", "l16");
    public static final dw2 W = d("audio", "l24");
    public static final dw2 X = d("audio", "basic");
    public static final dw2 Y = d("audio", "aac");
    public static final dw2 Z = d("audio", "vorbis");
    public static final dw2 a0 = d("audio", "x-ms-wma");
    public static final dw2 b0 = d("audio", "x-ms-wax");
    public static final dw2 c0 = d("audio", "vnd.rn-realaudio");
    public static final dw2 d0 = d("audio", "vnd.wave");
    public static final dw2 e0 = d("video", "mp4");
    public static final dw2 f0 = d("video", "mpeg");
    public static final dw2 g0 = d("video", "ogg");
    public static final dw2 h0 = d("video", "quicktime");
    public static final dw2 i0 = d("video", "webm");
    public static final dw2 j0 = d("video", "x-ms-wmv");
    public static final dw2 k0 = d("video", "x-flv");
    public static final dw2 l0 = d("video", "3gpp");
    public static final dw2 m0 = d("video", "3gpp2");
    public static final dw2 n0 = e("application", "xml");
    public static final dw2 o0 = e("application", "atom+xml");
    public static final dw2 p0 = d("application", "x-bzip2");
    public static final dw2 q0 = e("application", "dart");
    public static final dw2 r0 = d("application", "vnd.apple.pkpass");
    public static final dw2 s0 = d("application", "vnd.ms-fontobject");
    public static final dw2 t0 = d("application", "epub+zip");
    public static final dw2 u0 = d("application", "x-www-form-urlencoded");
    public static final dw2 v0 = d("application", "pkcs12");
    public static final dw2 w0 = d("application", "binary");
    public static final dw2 x0 = d("application", "geo+json");
    public static final dw2 y0 = d("application", "x-gzip");
    public static final dw2 z0 = d("application", "hal+json");
    public static final dw2 A0 = e("application", "javascript");
    public static final dw2 B0 = d("application", "jose");
    public static final dw2 C0 = d("application", "jose+json");
    public static final dw2 D0 = e("application", "json");
    public static final dw2 E0 = d("application", "jwt");
    public static final dw2 F0 = e("application", "manifest+json");
    public static final dw2 G0 = d("application", "vnd.google-earth.kml+xml");
    public static final dw2 H0 = d("application", "vnd.google-earth.kmz");
    public static final dw2 I0 = d("application", "mbox");
    public static final dw2 J0 = d("application", "x-apple-aspen-config");
    public static final dw2 K0 = d("application", "vnd.ms-excel");
    public static final dw2 L0 = d("application", "vnd.ms-outlook");
    public static final dw2 M0 = d("application", "vnd.ms-powerpoint");
    public static final dw2 N0 = d("application", "msword");
    public static final dw2 O0 = d("application", "dash+xml");
    public static final dw2 P0 = d("application", "wasm");
    public static final dw2 Q0 = d("application", "x-nacl");
    public static final dw2 R0 = d("application", "x-pnacl");
    public static final dw2 S0 = d("application", "octet-stream");
    public static final dw2 T0 = d("application", "ogg");
    public static final dw2 U0 = d("application", "vnd.openxmlformats-officedocument.wordprocessingml.document");
    public static final dw2 V0 = d("application", "vnd.openxmlformats-officedocument.presentationml.presentation");
    public static final dw2 W0 = d("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
    public static final dw2 X0 = d("application", "vnd.oasis.opendocument.graphics");
    public static final dw2 Y0 = d("application", "vnd.oasis.opendocument.presentation");
    public static final dw2 Z0 = d("application", "vnd.oasis.opendocument.spreadsheet");
    public static final dw2 a1 = d("application", "vnd.oasis.opendocument.text");
    public static final dw2 b1 = e("application", "opensearchdescription+xml");
    public static final dw2 c1 = d("application", "pdf");
    public static final dw2 d1 = d("application", "postscript");
    public static final dw2 e1 = d("application", "protobuf");
    public static final dw2 f1 = e("application", "rdf+xml");
    public static final dw2 g1 = e("application", "rtf");
    public static final dw2 h1 = d("application", "font-sfnt");
    public static final dw2 i1 = d("application", "x-shockwave-flash");
    public static final dw2 j1 = d("application", "vnd.sketchup.skp");
    public static final dw2 k1 = e("application", "soap+xml");
    public static final dw2 l1 = d("application", "x-tar");
    public static final dw2 m1 = d("application", "font-woff");
    public static final dw2 n1 = d("application", "font-woff2");
    public static final dw2 o1 = e("application", "xhtml+xml");
    public static final dw2 p1 = e("application", "xrd+xml");
    public static final dw2 q1 = d("application", "zip");
    public static final dw2 r1 = d("font", "collection");
    public static final dw2 s1 = d("font", "otf");
    public static final dw2 t1 = d("font", "sfnt");
    public static final dw2 u1 = d("font", "ttf");
    public static final dw2 v1 = d("font", "woff");
    public static final dw2 w1 = d("font", "woff2");
    public static final ah2$a x1 = ah2.h("; ").j(ContainerUtils.KEY_VALUE_DELIMITER);

    public dw2(String str, String str2, q qVar) {
        this.a = str;
        this.b = str2;
        this.c = qVar;
    }

    public static /* synthetic */ String a(String str) {
        return (!h.n(str) || str.isEmpty()) ? f(str) : str;
    }

    public static dw2 b(dw2 dw2Var) {
        k.put(dw2Var, dw2Var);
        return dw2Var;
    }

    public static dw2 d(String str, String str2) {
        dw2 dw2VarB = b(new dw2(str, str2, q.of()));
        dw2VarB.f = dn3.absent();
        return dw2VarB;
    }

    public static dw2 e(String str, String str2) {
        dw2 dw2VarB = b(new dw2(str, str2, g));
        dw2VarB.f = dn3.of(StandardCharsets.UTF_8);
        return dw2VarB;
    }

    public static String f(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 16);
        sb.append('\"');
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\r' || cCharAt == '\\' || cCharAt == '\"') {
                sb.append('\\');
            }
            sb.append(cCharAt);
        }
        sb.append('\"');
        return sb.toString();
    }

    public final String c() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('/');
        sb.append(this.b);
        if (!this.c.isEmpty()) {
            sb.append("; ");
            x1.b(sb, c0.e(this.c, new bw2()).entries());
        }
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dw2) {
            dw2 dw2Var = (dw2) obj;
            if (this.a.equals(dw2Var.a) && this.b.equals(dw2Var.b) && g().equals(dw2Var.g())) {
                return true;
            }
        }
        return false;
    }

    public final Map g() {
        return z.x(this.c.asMap(), new cw2());
    }

    public int hashCode() {
        int i2 = this.e;
        if (i2 != 0) {
            return i2;
        }
        int iB = ci3.b(this.a, this.b, g());
        this.e = iB;
        return iB;
    }

    public String toString() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        String strC = c();
        this.d = strC;
        return strC;
    }
}
