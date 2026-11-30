package defpackage;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraDevice$StateCallback;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class t80$a extends CameraDevice$StateCallback {
    public final /* synthetic */ t80 a;

    public t80$a(t80 t80Var) {
        this.a = t80Var;
    }

    public static /* synthetic */ void a(LinkedHashSet linkedHashSet, int i) {
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((lu4) it.next()).c(i);
        }
    }

    public static /* synthetic */ void b(LinkedHashSet linkedHashSet) {
        t80.b(linkedHashSet);
    }

    public final void c() {
        List listF;
        synchronized (this.a.b) {
            listF = this.a.f();
            this.a.e.clear();
            this.a.c.clear();
            this.a.d.clear();
        }
        Iterator it = listF.iterator();
        while (it.hasNext()) {
            ((lu4) it.next()).a();
        }
    }

    public final void d(int i) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (this.a.b) {
            linkedHashSet.addAll(this.a.e);
            linkedHashSet.addAll(this.a.c);
        }
        this.a.a.execute(new s80(linkedHashSet, i));
    }

    public final void e() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (this.a.b) {
            linkedHashSet.addAll(this.a.e);
            linkedHashSet.addAll(this.a.c);
        }
        this.a.a.execute(new r80(linkedHashSet));
    }

    @Override // android.hardware.camera2.CameraDevice$StateCallback
    public void onClosed(CameraDevice cameraDevice) {
        e();
        c();
    }

    @Override // android.hardware.camera2.CameraDevice$StateCallback
    public void onDisconnected(CameraDevice cameraDevice) {
        e();
        c();
    }

    @Override // android.hardware.camera2.CameraDevice$StateCallback
    public void onError(CameraDevice cameraDevice, int i) {
        e();
        d(i);
        c();
    }

    @Override // android.hardware.camera2.CameraDevice$StateCallback
    public void onOpened(CameraDevice cameraDevice) {
    }
}
