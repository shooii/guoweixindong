package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import cn.jpush.android.service.WakedResultReceiver;
import defpackage.os4;
import defpackage.ps4;
import defpackage.ps4$b;
import defpackage.ps4$d;
import defpackage.tz3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ExtraSupportedSurfaceCombinationsQuirk implements tz3 {
    public static final os4 a = d();
    public static final os4 b = e();
    public static final Set c = new HashSet(Arrays.asList("PIXEL 6", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO", "PIXEL 9", "PIXEL 9 PRO", "PIXEL 9 PRO XL", "PIXEL 9 PRO FOLD"));
    public static final Set d = new HashSet(Arrays.asList("SM-S921", "SC-51E", "SCG25", "SM-S926", "SM-S928", "SC-52E", "SCG26", "SM-S931", "SM-S936", "SM-S937", "SM-S938", "SCG31", "SCG32", "SC-51F", "SC-52F"));

    public static os4 d() {
        os4 os4Var = new os4();
        ps4$d ps4_d = ps4$d.YUV;
        os4Var.a(ps4.c(ps4_d, ps4$b.VGA));
        os4Var.a(ps4.c(ps4$d.PRIV, ps4$b.PREVIEW));
        os4Var.a(ps4.c(ps4_d, ps4$b.MAXIMUM));
        return os4Var;
    }

    public static os4 e() {
        os4 os4Var = new os4();
        ps4$d ps4_d = ps4$d.PRIV;
        os4Var.a(ps4.c(ps4_d, ps4$b.PREVIEW));
        os4Var.a(ps4.c(ps4_d, ps4$b.VGA));
        os4Var.a(ps4.c(ps4$d.YUV, ps4$b.MAXIMUM));
        return os4Var;
    }

    public static boolean h() {
        String str = Build.DEVICE;
        return "heroqltevzw".equalsIgnoreCase(str) || "heroqltetmo".equalsIgnoreCase(str);
    }

    public static boolean i() {
        return h() || j() || k();
    }

    public static boolean j() {
        if (!"google".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        return c.contains(Build.MODEL.toUpperCase(Locale.US));
    }

    public static boolean k() {
        if (!"samsung".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        String upperCase = Build.MODEL.toUpperCase(Locale.US);
        Iterator it = d.iterator();
        while (it.hasNext()) {
            if (upperCase.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public List f(String str) {
        if (h()) {
            return g(str);
        }
        return (j() || k()) ? Collections.singletonList(b) : Collections.EMPTY_LIST;
    }

    public final List g(String str) {
        ArrayList arrayList = new ArrayList();
        if (str.equals(WakedResultReceiver.CONTEXT_KEY)) {
            arrayList.add(a);
        }
        return arrayList;
    }
}
