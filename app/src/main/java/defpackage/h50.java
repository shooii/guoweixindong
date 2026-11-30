package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class h50 implements d50$a {
    public final CameraManager a;
    public final Object b;

    public h50(Context context, Object obj) {
        this.a = (CameraManager) context.getSystemService("camera");
        this.b = obj;
    }

    @Override // defpackage.d50$a
    public CameraManager a() {
        return this.a;
    }

    @Override // defpackage.d50$a
    public Set d() {
        return Collections.EMPTY_SET;
    }

    @Override // defpackage.d50$a
    public String[] f() throws s20 {
        try {
            return this.a.getCameraIdList();
        } catch (CameraAccessException e) {
            throw s20.toCameraAccessExceptionCompat(e);
        }
    }
}
