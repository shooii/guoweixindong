package defpackage;

import android.text.TextUtils;
import com.bluetrum.devicemanager.cmd.Command;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class vz2 {
    public static final ArrayList a = new ArrayList();
    public static final Pattern b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    public static boolean a(String str, String str2) {
        vz2$a vz2_aG;
        int iA;
        if (str == null) {
            return false;
        }
        switch (str) {
            case "audio/eac3-joc":
            case "audio/mpeg-L1":
            case "audio/mpeg-L2":
            case "audio/ac3":
            case "audio/raw":
            case "audio/eac3":
            case "audio/flac":
            case "audio/mpeg":
            case "audio/g711-alaw":
            case "audio/g711-mlaw":
                return true;
            case "audio/mp4a-latm":
                return (str2 == null || (vz2_aG = g(str2)) == null || (iA = vz2_aG.a()) == 0 || iA == 16) ? false : true;
            default:
                return false;
        }
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : f85.j1(str)) {
            String strE = e(str2);
            if (strE != null && l(strE)) {
                return strE;
            }
        }
        return null;
    }

    public static String c(String str) {
        ArrayList arrayList = a;
        if (arrayList.size() <= 0) {
            return null;
        }
        ch5.a(arrayList.get(0));
        throw null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int d(String str, String str2) {
        vz2$a vz2_aG;
        str.getClass();
        byte b2 = -1;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals("audio/eac3-joc")) {
                    b2 = 0;
                }
                break;
            case -1365340241:
                if (str.equals("audio/vnd.dts.hd;profile=lbr")) {
                    b2 = 1;
                }
                break;
            case -1095064472:
                if (str.equals("audio/vnd.dts")) {
                    b2 = 2;
                }
                break;
            case -53558318:
                if (str.equals("audio/mp4a-latm")) {
                    b2 = 3;
                }
                break;
            case 187078296:
                if (str.equals("audio/ac3")) {
                    b2 = 4;
                }
                break;
            case 187078297:
                if (str.equals("audio/ac4")) {
                    b2 = 5;
                }
                break;
            case 550520934:
                if (str.equals("audio/vnd.dts.uhd;profile=p2")) {
                    b2 = 6;
                }
                break;
            case 1504578661:
                if (str.equals("audio/eac3")) {
                    b2 = 7;
                }
                break;
            case 1504831518:
                if (str.equals("audio/mpeg")) {
                    b2 = 8;
                }
                break;
            case 1504891608:
                if (str.equals("audio/opus")) {
                    b2 = 9;
                }
                break;
            case 1505942594:
                if (str.equals("audio/vnd.dts.hd")) {
                    b2 = 10;
                }
                break;
            case 1556697186:
                if (str.equals("audio/true-hd")) {
                    b2 = Command.INFO_AUTO_ANSWER;
                }
                break;
        }
        switch (b2) {
            case 0:
                return 18;
            case 1:
                return 8;
            case 2:
                return 7;
            case 3:
                if (str2 == null || (vz2_aG = g(str2)) == null) {
                    return 0;
                }
                return vz2_aG.a();
            case 4:
                return 5;
            case 5:
                return 17;
            case 6:
                return 30;
            case 7:
                return 6;
            case 8:
                return 9;
            case 9:
                return 20;
            case 10:
                return 8;
            case 11:
                return 14;
            default:
                return 0;
        }
    }

    public static String e(String str) {
        vz2$a vz2_aG;
        String strF = null;
        if (str == null) {
            return null;
        }
        String strF2 = de.f(str.trim());
        if (strF2.startsWith("avc1") || strF2.startsWith("avc3")) {
            return "video/avc";
        }
        if (strF2.startsWith("hev1") || strF2.startsWith("hvc1")) {
            return "video/hevc";
        }
        if (strF2.startsWith("dvav") || strF2.startsWith("dva1") || strF2.startsWith("dvhe") || strF2.startsWith("dvh1")) {
            return "video/dolby-vision";
        }
        if (strF2.startsWith("av01")) {
            return "video/av01";
        }
        if (strF2.startsWith("vp9") || strF2.startsWith("vp09")) {
            return "video/x-vnd.on2.vp9";
        }
        if (strF2.startsWith("vp8") || strF2.startsWith("vp08")) {
            return "video/x-vnd.on2.vp8";
        }
        if (strF2.startsWith("mp4a")) {
            if (strF2.startsWith("mp4a.") && (vz2_aG = g(strF2)) != null) {
                strF = f(vz2_aG.a);
            }
            return strF == null ? "audio/mp4a-latm" : strF;
        }
        if (strF2.startsWith("mha1")) {
            return "audio/mha1";
        }
        if (strF2.startsWith("mhm1")) {
            return "audio/mhm1";
        }
        if (strF2.startsWith("ac-3") || strF2.startsWith("dac3")) {
            return "audio/ac3";
        }
        if (strF2.startsWith("ec-3") || strF2.startsWith("dec3")) {
            return "audio/eac3";
        }
        if (strF2.startsWith("ec+3")) {
            return "audio/eac3-joc";
        }
        if (strF2.startsWith("ac-4") || strF2.startsWith("dac4")) {
            return "audio/ac4";
        }
        if (strF2.startsWith("dtsc")) {
            return "audio/vnd.dts";
        }
        if (strF2.startsWith("dtse")) {
            return "audio/vnd.dts.hd;profile=lbr";
        }
        if (strF2.startsWith("dtsh") || strF2.startsWith("dtsl")) {
            return "audio/vnd.dts.hd";
        }
        if (strF2.startsWith("dtsx")) {
            return "audio/vnd.dts.uhd;profile=p2";
        }
        if (strF2.startsWith("opus")) {
            return "audio/opus";
        }
        if (strF2.startsWith("vorbis")) {
            return "audio/vorbis";
        }
        if (strF2.startsWith("flac")) {
            return "audio/flac";
        }
        if (strF2.startsWith("stpp")) {
            return "application/ttml+xml";
        }
        if (strF2.startsWith("wvtt")) {
            return "text/vtt";
        }
        if (strF2.contains("cea708")) {
            return "application/cea-708";
        }
        return (strF2.contains("eia608") || strF2.contains("cea608")) ? "application/cea-608" : c(strF2);
    }

    public static String f(int i) {
        if (i == 32) {
            return "video/mp4v-es";
        }
        if (i == 33) {
            return "video/avc";
        }
        if (i == 35) {
            return "video/hevc";
        }
        if (i == 64) {
            return "audio/mp4a-latm";
        }
        if (i == 163) {
            return "video/wvc1";
        }
        if (i == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i == 221) {
            return "audio/vorbis";
        }
        if (i == 165) {
            return "audio/ac3";
        }
        if (i == 166) {
            return "audio/eac3";
        }
        switch (i) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return "video/mpeg2";
            case 102:
            case 103:
            case 104:
                return "audio/mp4a-latm";
            case 105:
            case 107:
                return "audio/mpeg";
            case 106:
                return "video/mpeg";
            case 108:
                return "image/jpeg";
            default:
                switch (i) {
                    case 169:
                    case 172:
                        return "audio/vnd.dts";
                    case 170:
                    case 171:
                        return "audio/vnd.dts.hd";
                    case 173:
                        return "audio/opus";
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    public static vz2$a g(String str) {
        Matcher matcher = b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String str2 = (String) fw3.n(matcher.group(1));
        String strGroup = matcher.group(2);
        try {
            return new vz2$a(Integer.parseInt(str2, 16), strGroup != null ? Integer.parseInt(strGroup) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static String h(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    public static int i(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (l(str)) {
            return 1;
        }
        if (o(str)) {
            return 2;
        }
        if (n(str)) {
            return 3;
        }
        if (m(str)) {
            return 4;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str) || "application/meta".equals(str)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 6;
        }
        return j(str);
    }

    public static int j(String str) {
        ArrayList arrayList = a;
        if (arrayList.size() <= 0) {
            return -1;
        }
        ch5.a(arrayList.get(0));
        throw null;
    }

    public static String k(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : f85.j1(str)) {
            String strE = e(str2);
            if (strE != null && o(strE)) {
                return strE;
            }
        }
        return null;
    }

    public static boolean l(String str) {
        return "audio".equals(h(str));
    }

    public static boolean m(String str) {
        return "image".equals(h(str)) || "application/x-image-uri".equals(str);
    }

    public static boolean n(String str) {
        return "text".equals(h(str)) || "application/x-media3-cues".equals(str) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    public static boolean o(String str) {
        return "video".equals(h(str));
    }

    public static String p(String str) {
        if (str == null) {
            return null;
        }
        String strF = de.f(str);
        strF.getClass();
        switch (strF) {
            case "video/x-mvhevc":
                return "video/mv-hevc";
            case "audio/x-flac":
                return "audio/flac";
            case "application/x-mpegurl":
                return "application/x-mpegURL";
            case "audio/x-wav":
                return "audio/wav";
            case "audio/mpeg-l1":
                return "audio/mpeg-L1";
            case "audio/mpeg-l2":
                return "audio/mpeg-L2";
            case "audio/mp3":
                return "audio/mpeg";
            default:
                return strF;
        }
    }
}
