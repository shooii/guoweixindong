package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraCharacteristics$Key;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build$VERSION;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class r30 {
    public final r30$a b;
    public final String c;
    public final Map a = new HashMap();
    public xm4 d = null;

    public r30(CameraCharacteristics cameraCharacteristics, String str) {
        this.b = new m30(cameraCharacteristics);
        this.c = str;
    }

    public static r30 k(CameraCharacteristics cameraCharacteristics, String str) {
        return new r30(cameraCharacteristics, str);
    }

    public Object a(CameraCharacteristics$Key cameraCharacteristics$Key) {
        if (g(cameraCharacteristics$Key)) {
            return this.b.b(cameraCharacteristics$Key);
        }
        synchronized (this) {
            try {
                Object obj = this.a.get(cameraCharacteristics$Key);
                if (obj != null) {
                    return obj;
                }
                Object objB = this.b.b(cameraCharacteristics$Key);
                if (objB != null) {
                    this.a.put(cameraCharacteristics$Key, objB);
                }
                return objB;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String b() {
        return this.c;
    }

    public int c() {
        Integer num = (!f() || Build$VERSION.SDK_INT < 35) ? null : (Integer) a(o30.a());
        if (num == null) {
            return 1;
        }
        return num.intValue();
    }

    public int d() {
        Integer num = (!f() || Build$VERSION.SDK_INT < 35) ? null : (Integer) a(q30.a());
        if (num == null) {
            return 1;
        }
        return num.intValue();
    }

    public xm4 e() {
        xm4 xm4Var = this.d;
        if (xm4Var == null) {
            xm4Var = null;
            try {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                if (streamConfigurationMap == null) {
                    xm5.a("StreamConfigurationMap is null!");
                    return null;
                }
                xm4 xm4VarH = xm4.h(streamConfigurationMap, new lo3(this.c));
                this.d = xm4VarH;
                return xm4VarH;
            } catch (AssertionError | NullPointerException e) {
                xm5.a(e.getMessage());
            }
        }
        return xm4Var;
    }

    public final boolean f() {
        Boolean bool = (Boolean) a(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        return bool != null && bool.booleanValue();
    }

    public final boolean g(CameraCharacteristics$Key cameraCharacteristics$Key) {
        return cameraCharacteristics$Key.equals(CameraCharacteristics.SENSOR_ORIENTATION);
    }

    public boolean h() {
        return f() && Build$VERSION.SDK_INT >= 35 && d() > 1;
    }

    public boolean i() {
        int[] iArr;
        if (Build$VERSION.SDK_INT >= 34 && (iArr = (int[]) this.b.b(p30.a())) != null) {
            for (int i : iArr) {
                if (i == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public CameraCharacteristics j() {
        return this.b.a();
    }
}
