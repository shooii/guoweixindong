package defpackage;

import android.hardware.camera2.CameraCaptureSession$StateCallback;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.OutputConfiguration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nf4 {
    public final nf4$b a;

    public nf4(int i, List list, Executor executor, CameraCaptureSession$StateCallback cameraCaptureSession$StateCallback) {
        this.a = new nf4$a(i, list, executor, cameraCaptureSession$StateCallback);
    }

    public static List c(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((OutputConfiguration) ((fo3) it.next()).h());
        }
        return arrayList;
    }

    public static List d(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(fo3.i((OutputConfiguration) it.next()));
        }
        return arrayList;
    }

    public void a(l92 l92Var) {
        this.a.a(l92Var);
    }

    public void b(CaptureRequest captureRequest) {
        this.a.c(captureRequest);
    }

    public Object e() {
        return this.a.b();
    }

    public boolean equals(Object obj) {
        if (obj instanceof nf4) {
            return this.a.equals(((nf4) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
