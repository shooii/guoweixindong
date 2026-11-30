package defpackage;

import android.hardware.camera2.CameraCaptureSession$CaptureCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class n70 {
    public static CameraCaptureSession$CaptureCallback a(u20 u20Var) {
        if (u20Var == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        b(u20Var, arrayList);
        return arrayList.size() == 1 ? (CameraCaptureSession$CaptureCallback) arrayList.get(0) : t00.a(arrayList);
    }

    public static void b(u20 u20Var, List list) {
        if (u20Var instanceof v20$a) {
            Iterator it = ((v20$a) u20Var).e().iterator();
            while (it.hasNext()) {
                b((u20) it.next(), list);
            }
        } else if (u20Var instanceof m70) {
            list.add(((m70) u20Var).f());
        } else {
            list.add(new l70(u20Var));
        }
    }
}
