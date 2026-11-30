package defpackage;

import android.content.Intent;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class lo0 {
    public static final Pattern a = Pattern.compile(",");
    public static final Set b;
    public static final Set c;
    public static final Set d;
    public static final Set e;
    public static final Set f;
    public static final Set g;
    public static final Set h;
    public static final Map i;

    static {
        EnumSet enumSetOf = EnumSet.of(an.QR_CODE);
        e = enumSetOf;
        EnumSet enumSetOf2 = EnumSet.of(an.DATA_MATRIX);
        f = enumSetOf2;
        EnumSet enumSetOf3 = EnumSet.of(an.AZTEC);
        g = enumSetOf3;
        EnumSet enumSetOf4 = EnumSet.of(an.PDF_417);
        h = enumSetOf4;
        EnumSet enumSetOf5 = EnumSet.of(an.UPC_A, an.UPC_E, an.EAN_13, an.EAN_8, an.RSS_14, an.RSS_EXPANDED);
        b = enumSetOf5;
        EnumSet enumSetOf6 = EnumSet.of(an.CODE_39, an.CODE_93, an.CODE_128, an.ITF, an.CODABAR);
        c = enumSetOf6;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) enumSetOf5);
        d = enumSetCopyOf;
        enumSetCopyOf.addAll(enumSetOf6);
        HashMap map = new HashMap();
        i = map;
        map.put("ONE_D_MODE", enumSetCopyOf);
        map.put("PRODUCT_MODE", enumSetOf5);
        map.put("QR_CODE_MODE", enumSetOf);
        map.put("DATA_MATRIX_MODE", enumSetOf2);
        map.put("AZTEC_MODE", enumSetOf3);
        map.put("PDF417_MODE", enumSetOf4);
    }

    public static Set a(Intent intent) {
        String stringExtra = intent.getStringExtra("SCAN_FORMATS");
        return b(stringExtra != null ? Arrays.asList(a.split(stringExtra)) : null, intent.getStringExtra("SCAN_MODE"));
    }

    public static Set b(Iterable iterable, String str) {
        if (iterable != null) {
            EnumSet enumSetNoneOf = EnumSet.noneOf(an.class);
            try {
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    enumSetNoneOf.add(an.valueOf((String) it.next()));
                }
                return enumSetNoneOf;
            } catch (IllegalArgumentException unused) {
            }
        }
        if (str != null) {
            return (Set) i.get(str);
        }
        return null;
    }
}
