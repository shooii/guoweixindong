package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g50 extends f50 {
    public g50(Context context) {
        super(context);
    }

    @Override // defpackage.h50, defpackage.d50$a
    public Set d() throws s20 {
        try {
            return this.a.getConcurrentCameraIds();
        } catch (CameraAccessException e) {
            throw s20.toCameraAccessExceptionCompat(e);
        }
    }
}
