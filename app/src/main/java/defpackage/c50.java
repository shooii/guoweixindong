package defpackage;

import android.content.Context;
import android.hardware.Camera;
import android.hardware.Camera$CameraInfo;
import android.hardware.Camera$Parameters;
import android.hardware.Camera$Size;
import android.os.Build;
import android.util.Log;
import com.tencent.rtmp.TXLiveConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class c50 {
    public static final String n = "c50";
    public Camera a;
    public Camera$CameraInfo b;
    public pi c;
    public e9 d;
    public boolean e;
    public String f;
    public m21 h;
    public xi4 i;
    public xi4 j;
    public Context l;
    public c60 g = new c60();
    public int k = -1;
    public final c50$a m = new c50$a(this);

    public c50(Context context) {
        this.l = context;
    }

    public static /* synthetic */ Camera$CameraInfo a(c50 c50Var) {
        return c50Var.b;
    }

    public static /* synthetic */ String b() {
        return n;
    }

    public static List i(Camera$Parameters camera$Parameters) {
        List<Camera$Size> supportedPreviewSizes = camera$Parameters.getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        if (supportedPreviewSizes == null) {
            Camera$Size previewSize = camera$Parameters.getPreviewSize();
            if (previewSize != null) {
                new xi4(previewSize.width, previewSize.height);
                arrayList.add(new xi4(previewSize.width, previewSize.height));
                return arrayList;
            }
        } else {
            for (Camera$Size camera$Size : supportedPreviewSizes) {
                arrayList.add(new xi4(camera$Size.width, camera$Size.height));
            }
        }
        return arrayList;
    }

    public final int c() {
        int iC = this.h.c();
        int i = 0;
        if (iC != 0) {
            if (iC == 1) {
                i = 90;
            } else if (iC == 2) {
                i = TXLiveConstants.RENDER_ROTATION_180;
            } else if (iC == 3) {
                i = 270;
            }
        }
        Camera$CameraInfo camera$CameraInfo = this.b;
        return camera$CameraInfo.facing == 1 ? (360 - ((camera$CameraInfo.orientation + i) % 360)) % 360 : ((camera$CameraInfo.orientation - i) + 360) % 360;
    }

    public void d() {
        Camera camera = this.a;
        if (camera != null) {
            camera.release();
            this.a = null;
        }
    }

    public void e() {
        if (this.a != null) {
            r();
        } else {
            tl5.a("Camera not open");
        }
    }

    public int f() {
        return this.k;
    }

    public final Camera$Parameters g() {
        Camera$Parameters parameters = this.a.getParameters();
        String str = this.f;
        if (str == null) {
            this.f = parameters.flatten();
            return parameters;
        }
        parameters.unflatten(str);
        return parameters;
    }

    public xi4 h() {
        if (this.j == null) {
            return null;
        }
        boolean zJ = j();
        xi4 xi4Var = this.j;
        return zJ ? xi4Var.b() : xi4Var;
    }

    public boolean j() {
        int i = this.k;
        if (i != -1) {
            return i % TXLiveConstants.RENDER_ROTATION_180 != 0;
        }
        uk5.a("Rotation not calculated yet. Call configure() first.");
        return false;
    }

    public boolean k() {
        String flashMode;
        Camera$Parameters parameters = this.a.getParameters();
        return (parameters == null || (flashMode = parameters.getFlashMode()) == null || (!"on".equals(flashMode) && !"torch".equals(flashMode))) ? false : true;
    }

    public void l() {
        Camera cameraB = tm3.b(this.g.b());
        this.a = cameraB;
        if (cameraB == null) {
            tl5.a("Failed to open camera");
            return;
        }
        int iA = tm3.a(this.g.b());
        Camera$CameraInfo camera$CameraInfo = new Camera$CameraInfo();
        this.b = camera$CameraInfo;
        Camera.getCameraInfo(iA, camera$CameraInfo);
    }

    public void m(xw3 xw3Var) {
        Camera camera = this.a;
        if (camera == null || !this.e) {
            return;
        }
        this.m.a(xw3Var);
        camera.setOneShotPreviewCallback(this.m);
    }

    public final void n(int i) {
        this.a.setDisplayOrientation(i);
    }

    public void o(c60 c60Var) {
        this.g = c60Var;
    }

    public final void p(boolean z) {
        Camera$Parameters camera$ParametersG = g();
        if (camera$ParametersG == null) {
            Log.w(n, "Device error: no camera parameters are available. Proceeding without configuration.");
            return;
        }
        camera$ParametersG.flatten();
        if (z) {
            Log.w(n, "In camera config safe mode -- most settings will not be honored");
        }
        y30.g(camera$ParametersG, this.g.a(), z);
        if (!z) {
            y30.k(camera$ParametersG, false);
            if (this.g.h()) {
                y30.i(camera$ParametersG);
            }
            if (this.g.e()) {
                y30.c(camera$ParametersG);
            }
            if (this.g.g()) {
                y30.l(camera$ParametersG);
                y30.h(camera$ParametersG);
                y30.j(camera$ParametersG);
            }
        }
        List listI = i(camera$ParametersG);
        if (listI.size() == 0) {
            this.i = null;
        } else {
            xi4 xi4VarA = this.h.a(listI, j());
            this.i = xi4VarA;
            camera$ParametersG.setPreviewSize(xi4VarA.a, xi4VarA.b);
        }
        if (Build.DEVICE.equals("glass-1")) {
            y30.e(camera$ParametersG);
        }
        camera$ParametersG.flatten();
        this.a.setParameters(camera$ParametersG);
    }

    public void q(m21 m21Var) {
        this.h = m21Var;
    }

    public final void r() {
        xi4 xi4Var;
        try {
            int iC = c();
            this.k = iC;
            n(iC);
        } catch (Exception unused) {
            Log.w(n, "Failed to set rotation.");
        }
        try {
            p(false);
        } catch (Exception unused2) {
            try {
                p(true);
            } catch (Exception unused3) {
                Log.w(n, "Camera rejected even safe-mode parameters! No configuration");
            }
        }
        Camera$Size previewSize = this.a.getParameters().getPreviewSize();
        if (previewSize == null) {
            xi4Var = this.i;
            this.j = xi4Var;
        } else {
            xi4 xi4Var2 = new xi4(previewSize.width, previewSize.height);
            this.j = xi4Var2;
            xi4Var = xi4Var2;
        }
        this.m.b(xi4Var);
    }

    public void s(i60 i60Var) throws IOException {
        i60Var.a(this.a);
    }

    public void t(boolean z) {
        if (this.a != null) {
            try {
                if (z != k()) {
                    pi piVar = this.c;
                    if (piVar != null) {
                        piVar.j();
                    }
                    Camera$Parameters parameters = this.a.getParameters();
                    y30.k(parameters, z);
                    if (this.g.f()) {
                        y30.d(parameters, z);
                    }
                    this.a.setParameters(parameters);
                    pi piVar2 = this.c;
                    if (piVar2 != null) {
                        piVar2.i();
                    }
                }
            } catch (RuntimeException e) {
                Log.e(n, "Failed to set torch", e);
            }
        }
    }

    public void u() {
        Camera camera = this.a;
        if (camera == null || this.e) {
            return;
        }
        camera.startPreview();
        this.e = true;
        this.c = new pi(this.a, this.g);
        e9 e9Var = new e9(this.l, this, this.g);
        this.d = e9Var;
        e9Var.c();
    }

    public void v() {
        pi piVar = this.c;
        if (piVar != null) {
            piVar.j();
            this.c = null;
        }
        e9 e9Var = this.d;
        if (e9Var != null) {
            e9Var.d();
            this.d = null;
        }
        Camera camera = this.a;
        if (camera == null || !this.e) {
            return;
        }
        camera.stopPreview();
        this.m.a(null);
        this.e = false;
    }
}
