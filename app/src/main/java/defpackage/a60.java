package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import cn.jpush.android.service.WakedResultReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class a60 {
    public static String a(d50 d50Var, Integer num, List list) {
        if (num != null && list.contains("0") && list.contains(WakedResultReceiver.CONTEXT_KEY)) {
            if (num.intValue() == 1) {
                if (((Integer) d50Var.c("0").a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                    return WakedResultReceiver.CONTEXT_KEY;
                }
            } else if (num.intValue() == 0 && ((Integer) d50Var.c(WakedResultReceiver.CONTEXT_KEY).a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                return "0";
            }
        }
        return null;
    }

    public static List b(rz rzVar, b60 b60Var, List list) throws c92 {
        String strA;
        try {
            ArrayList arrayList = new ArrayList();
            if (b60Var == null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) it.next());
                }
            } else {
                try {
                    strA = a(rzVar.i(), b60Var.d(), list);
                } catch (IllegalStateException unused) {
                    strA = null;
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    String str = (String) it2.next();
                    if (!str.equals(strA)) {
                        arrayList2.add(rzVar.h(str));
                    }
                }
                Iterator it3 = b60Var.b(arrayList2).iterator();
                while (it3.hasNext()) {
                    arrayList.add(((w40) ((v40) it3.next())).g());
                }
            }
            return arrayList;
        } catch (l60 e) {
            throw new c92(e);
        } catch (s20 e2) {
            throw new c92(m60.a(e2));
        }
    }
}
