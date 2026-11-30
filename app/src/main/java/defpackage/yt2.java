package defpackage;

import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaCodecInfo$CodecCapabilities;
import android.media.MediaCodecInfo$CodecProfileLevel;
import android.os.Build$VERSION;
import android.util.Pair;
import com.google.common.collect.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class yt2 {
    public static final HashMap a = new HashMap();
    public static int b = -1;

    public static void A(List list, yt2$f yt2_f) {
        Collections.sort(list, new xt2(yt2_f));
    }

    public static /* synthetic */ int a(yt2$f yt2_f, Object obj, Object obj2) {
        return yt2_f.a(obj2) - yt2_f.a(obj);
    }

    public static /* synthetic */ int b(nt2 nt2Var) {
        return (nt2Var.i ? 2 : 0) + (!nt2Var.j ? 1 : 0);
    }

    public static /* synthetic */ int c(Context context, zr1 zr1Var, nt2 nt2Var) {
        return nt2Var.p(context, zr1Var) ? 1 : 0;
    }

    public static /* synthetic */ int d(nt2 nt2Var) {
        String str = nt2Var.a;
        return (str.startsWith("OMX.google") || str.startsWith("c2.android")) ? 1 : 0;
    }

    public static void e(String str, List list) {
        if ("audio/raw".equals(str)) {
            A(list, new vt2());
        }
        if (Build$VERSION.SDK_INT >= 32 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((nt2) list.get(0)).a)) {
            return;
        }
        list.add((nt2) list.remove(0));
    }

    public static MediaCodecInfo$CodecProfileLevel f(int i, int i2) {
        MediaCodecInfo$CodecProfileLevel mediaCodecInfo$CodecProfileLevel = new MediaCodecInfo$CodecProfileLevel();
        mediaCodecInfo$CodecProfileLevel.profile = i;
        mediaCodecInfo$CodecProfileLevel.level = i2;
        return mediaCodecInfo$CodecProfileLevel;
    }

    public static String g(zr1 zr1Var) {
        Pair pairT;
        if ("audio/eac3-joc".equals(zr1Var.o)) {
            return "audio/eac3";
        }
        if ("video/dolby-vision".equals(zr1Var.o) && (pairT = zc0.t(zr1Var)) != null) {
            int iIntValue = ((Integer) pairT.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                return "video/hevc";
            }
            if (iIntValue == 512) {
                return "video/avc";
            }
            if (iIntValue == 1024) {
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(zr1Var.o)) {
            return "video/hevc";
        }
        return null;
    }

    public static List h(tt2 tt2Var, zr1 zr1Var, boolean z, boolean z2) {
        String strG = g(zr1Var);
        return strG == null ? p.of() : tt2Var.b(strG, z, z2);
    }

    public static String i(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("video/mv-hevc")) {
            if ("c2.qti.mvhevc.decoder".equals(str) || "c2.qti.mvhevc.decoder.secure".equals(str)) {
                return "video/x-mvhevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    public static nt2 j(String str, boolean z, boolean z2) {
        List listK = k(str, z, z2);
        if (listK.isEmpty()) {
            return null;
        }
        return (nt2) listK.get(0);
    }

    public static synchronized List k(String str, boolean z, boolean z2) {
        try {
            yt2$b yt2_b = new yt2$b(str, z, z2);
            HashMap map = a;
            List list = (List) map.get(yt2_b);
            if (list != null) {
                return list;
            }
            ArrayList arrayListL = l(yt2_b, new yt2$e(z, z2, str.equals("video/mv-hevc")));
            if (z) {
                arrayListL.isEmpty();
            }
            e(str, arrayListL);
            p pVarCopyOf = p.copyOf(arrayListL);
            map.put(yt2_b, pVarCopyOf);
            return pVarCopyOf;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    public static ArrayList l(yt2$b yt2_b, yt2$d yt2_d) throws yt2$c {
        String strI;
        String str;
        int i;
        yt2$d yt2_d2 = yt2_d;
        try {
            ArrayList arrayList = new ArrayList();
            String str2 = yt2_b.a;
            int iD = yt2_d2.d();
            boolean zE = yt2_d2.e();
            int i2 = 0;
            while (i2 < iD) {
                MediaCodecInfo mediaCodecInfoA = yt2_d2.a(i2);
                if (r(mediaCodecInfoA)) {
                    i = i2;
                } else {
                    int i3 = i2;
                    String name = mediaCodecInfoA.getName();
                    if (t(mediaCodecInfoA, name, zE, str2) && (strI = i(mediaCodecInfoA, name, str2)) != null) {
                        try {
                            MediaCodecInfo$CodecCapabilities capabilitiesForType = mediaCodecInfoA.getCapabilitiesForType(strI);
                            boolean zB = yt2_d2.b("tunneled-playback", strI, capabilitiesForType);
                            boolean zC = yt2_d2.c("tunneled-playback", strI, capabilitiesForType);
                            boolean z = yt2_b.c;
                            if ((z || !zC) && (!z || zB)) {
                                boolean zB2 = yt2_d2.b("secure-playback", strI, capabilitiesForType);
                                boolean zC2 = yt2_d2.c("secure-playback", strI, capabilitiesForType);
                                boolean z2 = yt2_b.b;
                                if ((z2 || !zC2) && (!z2 || zB2)) {
                                    try {
                                        boolean zU = u(mediaCodecInfoA, str2);
                                        boolean zW = w(mediaCodecInfoA, str2);
                                        boolean zY = y(mediaCodecInfoA);
                                        try {
                                            if (zE) {
                                                if (yt2_b.b != zB2) {
                                                }
                                                str = strI;
                                                i = i3;
                                                arrayList.add(nt2.E(name, str2, str, capabilitiesForType, zU, zW, zY, false, false));
                                            }
                                            arrayList.add(nt2.E(name, str2, str, capabilitiesForType, zU, zW, zY, false, false));
                                        } catch (Exception e) {
                                            e = e;
                                            nn2.c("MediaCodecUtil", "Failed to query codec " + name + " (" + str + ")");
                                            throw e;
                                        }
                                        if (zE || yt2_b.b) {
                                            str = strI;
                                            i = i3;
                                            if (!zE && zB2) {
                                                try {
                                                    try {
                                                        arrayList.add(nt2.E(name + ".secure", str2, str, capabilitiesForType, zU, zW, zY, false, true));
                                                        return arrayList;
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        name = name;
                                                        nn2.c("MediaCodecUtil", "Failed to query codec " + name + " (" + str + ")");
                                                        throw e;
                                                    }
                                                } catch (Exception e3) {
                                                    e = e3;
                                                }
                                            }
                                        }
                                        str = strI;
                                        i = i3;
                                    } catch (Exception e4) {
                                        e = e4;
                                        str = strI;
                                    }
                                } else {
                                    i = i3;
                                }
                            } else {
                                i = i3;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            str = strI;
                        }
                    } else {
                        i = i3;
                    }
                }
                i2 = i + 1;
                yt2_d2 = yt2_d;
            }
            return arrayList;
        } catch (Exception e6) {
            throw new yt2$c(e6, null);
        }
    }

    public static List m(tt2 tt2Var, zr1 zr1Var, boolean z, boolean z2) {
        List listB = tt2Var.b(zr1Var.o, z, z2);
        return p.builder().l(listB).l(h(tt2Var, zr1Var, z, z2)).n();
    }

    public static List n(Context context, List list, zr1 zr1Var) {
        ArrayList arrayList = new ArrayList(list);
        A(arrayList, new ut2(context, zr1Var));
        return arrayList;
    }

    public static List o(List list) {
        ArrayList arrayList = new ArrayList(list);
        A(arrayList, new wt2());
        return p.copyOf(arrayList);
    }

    public static nt2 p() {
        return j("audio/raw", false, false);
    }

    public static Pair q(zr1 zr1Var) {
        String strH = o33.h(zr1Var.r);
        if (strH == null) {
            return null;
        }
        return zc0.w(strH, f85.h1(strH.trim(), "\\."), zr1Var.E);
    }

    public static boolean r(MediaCodecInfo mediaCodecInfo) {
        return s(mediaCodecInfo);
    }

    public static boolean s(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    public static boolean t(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder()) {
            return false;
        }
        return z || !str.endsWith(".secure");
    }

    public static boolean u(MediaCodecInfo mediaCodecInfo, String str) {
        return v(mediaCodecInfo);
    }

    public static boolean v(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    public static boolean w(MediaCodecInfo mediaCodecInfo, String str) {
        return x(mediaCodecInfo);
    }

    public static boolean x(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    public static boolean y(MediaCodecInfo mediaCodecInfo) {
        return z(mediaCodecInfo);
    }

    public static boolean z(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }
}
