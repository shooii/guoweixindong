package defpackage;

import android.text.TextUtils;
import com.google.common.collect.p0;
import com.google.common.collect.p0$e;
import com.google.common.collect.v;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class kx4 {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final v e = v.of("auto", "none");
    public static final v f = v.of("dot", "sesame", "circle");
    public static final v g = v.of("filled", "open");
    public static final v h = v.of("after", "before", "outside");
    public final int a;
    public final int b;
    public final int c;

    public kx4(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public static kx4 a(String str) {
        if (str == null) {
            return null;
        }
        String strF = de.f(str.trim());
        if (strF.isEmpty()) {
            return null;
        }
        return b(v.copyOf(TextUtils.split(strF, d)));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00da  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ee  */
    public static kx4 b(v vVar) {
        int i;
        p0$e p0_eE;
        int i2;
        p0$e p0_eE2;
        p0$e p0_eE3;
        String str;
        int iHashCode;
        int i3;
        String str2;
        int iHashCode2;
        String str3;
        int iHashCode3;
        String str4 = (String) hd2.e(p0.e(h, vVar), "outside");
        int iHashCode4 = str4.hashCode();
        int i4 = 1;
        if (iHashCode4 != -1392885889) {
            if (iHashCode4 != -1106037339) {
                if (iHashCode4 == 92734940 && str4.equals("after")) {
                    i = 2;
                }
            } else if (str4.equals("outside")) {
                i = -2;
            }
            p0_eE = p0.e(e, vVar);
            i2 = -1;
            if (!p0_eE.isEmpty()) {
                str3 = (String) p0_eE.iterator().next();
                iHashCode3 = str3.hashCode();
                if (iHashCode3 != 3005871) {
                    str3.equals("auto");
                } else if (iHashCode3 == 3387192 && str3.equals("none")) {
                    i2 = 0;
                }
                return new kx4(i2, 0, i);
            }
            p0_eE2 = p0.e(g, vVar);
            p0_eE3 = p0.e(f, vVar);
            if (!p0_eE2.isEmpty() && p0_eE3.isEmpty()) {
                return new kx4(-1, 0, i);
            }
            str = (String) hd2.e(p0_eE2, "filled");
            iHashCode = str.hashCode();
            if (iHashCode != -1274499742) {
                if (iHashCode == 3417674 && str.equals("open")) {
                    i3 = 2;
                }
                str2 = (String) hd2.e(p0_eE3, "circle");
                iHashCode2 = str2.hashCode();
                if (iHashCode2 != -1360216880) {
                    str2.equals("circle");
                } else if (iHashCode2 != -905816648) {
                    if (iHashCode2 == 99657 && str2.equals("dot")) {
                        i4 = 2;
                    }
                } else if (str2.equals("sesame")) {
                    i4 = 3;
                }
                return new kx4(i4, i3, i);
            }
            str.equals("filled");
            i3 = 1;
            str2 = (String) hd2.e(p0_eE3, "circle");
            iHashCode2 = str2.hashCode();
            if (iHashCode2 != -1360216880) {
                str2.equals("circle");
            } else if (iHashCode2 != -905816648) {
                if (iHashCode2 == 99657) {
                    i4 = 2;
                }
            } else if (str2.equals("sesame")) {
                i4 = 3;
            }
            return new kx4(i4, i3, i);
        }
        str4.equals("before");
        i = 1;
        p0_eE = p0.e(e, vVar);
        i2 = -1;
        if (!p0_eE.isEmpty()) {
            str3 = (String) p0_eE.iterator().next();
            iHashCode3 = str3.hashCode();
            if (iHashCode3 != 3005871) {
                str3.equals("auto");
            } else if (iHashCode3 == 3387192) {
                i2 = 0;
            }
            return new kx4(i2, 0, i);
        }
        p0_eE2 = p0.e(g, vVar);
        p0_eE3 = p0.e(f, vVar);
        if (!p0_eE2.isEmpty()) {
        }
        str = (String) hd2.e(p0_eE2, "filled");
        iHashCode = str.hashCode();
        if (iHashCode != -1274499742) {
            if (iHashCode == 3417674) {
                i3 = 2;
            }
            str2 = (String) hd2.e(p0_eE3, "circle");
            iHashCode2 = str2.hashCode();
            if (iHashCode2 != -1360216880) {
                str2.equals("circle");
            } else if (iHashCode2 != -905816648) {
                if (iHashCode2 == 99657) {
                    i4 = 2;
                }
            } else if (str2.equals("sesame")) {
                i4 = 3;
            }
            return new kx4(i4, i3, i);
        }
        str.equals("filled");
        i3 = 1;
        str2 = (String) hd2.e(p0_eE3, "circle");
        iHashCode2 = str2.hashCode();
        if (iHashCode2 != -1360216880) {
            str2.equals("circle");
        } else if (iHashCode2 != -905816648) {
            if (iHashCode2 == 99657) {
                i4 = 2;
            }
        } else if (str2.equals("sesame")) {
            i4 = 3;
        }
        return new kx4(i4, i3, i);
    }
}
