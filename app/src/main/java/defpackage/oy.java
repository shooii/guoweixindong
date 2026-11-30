package defpackage;

import android.hardware.camera2.CaptureResult;
import java.nio.BufferUnderflowException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class oy implements f30 {
    public final pv4 a;
    public final CaptureResult b;

    public oy(pv4 pv4Var, CaptureResult captureResult) {
        this.a = pv4Var;
        this.b = captureResult;
    }

    @Override // defpackage.f30
    public void a(na1$b na1_b) {
        super.a(na1_b);
        try {
            Integer num = (Integer) this.b.get(CaptureResult.JPEG_ORIENTATION);
            if (num != null) {
                na1_b.m(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
            wn2.l("C2CameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l = (Long) this.b.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l != null) {
            na1_b.f(l.longValue());
        }
        Float f = (Float) this.b.get(CaptureResult.LENS_APERTURE);
        if (f != null) {
            na1_b.l(f.floatValue());
        }
        Integer numValueOf = (Integer) this.b.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            Integer num2 = (Integer) this.b.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
            if (num2 != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (num2.intValue() / 100.0f)));
            }
            na1_b.k(numValueOf.intValue());
        }
        Float f2 = (Float) this.b.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f2 != null) {
            na1_b.h(f2.floatValue());
        }
        Integer num3 = (Integer) this.b.get(CaptureResult.CONTROL_AWB_MODE);
        if (num3 != null) {
            na1$c na1_c = na1$c.AUTO;
            if (num3.intValue() == 0) {
                na1_c = na1$c.MANUAL;
            }
            na1_b.n(na1_c);
        }
    }

    @Override // defpackage.f30
    public d30 b() {
        Integer num = (Integer) this.b.get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return d30.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return d30.NONE;
        }
        if (iIntValue == 2) {
            return d30.READY;
        }
        if (iIntValue == 3 || iIntValue == 4) {
            return d30.FIRED;
        }
        wn2.c("C2CameraCaptureResult", "Undefined flash state: " + num);
        return d30.UNKNOWN;
    }

    @Override // defpackage.f30
    public pv4 c() {
        return this.a;
    }

    @Override // defpackage.f30
    public long d() {
        Long l = (Long) this.b.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l == null) {
            return -1L;
        }
        return l.longValue();
    }

    @Override // defpackage.f30
    public b30 e() {
        Integer num = (Integer) this.b.get(CaptureResult.CONTROL_AWB_MODE);
        if (num == null) {
            return b30.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return b30.OFF;
            case 1:
                return b30.AUTO;
            case 2:
                return b30.INCANDESCENT;
            case 3:
                return b30.FLUORESCENT;
            case 4:
                return b30.WARM_FLUORESCENT;
            case 5:
                return b30.DAYLIGHT;
            case 6:
                return b30.CLOUDY_DAYLIGHT;
            case 7:
                return b30.TWILIGHT;
            case 8:
                return b30.SHADE;
            default:
                return b30.UNKNOWN;
        }
    }

    @Override // defpackage.f30
    public CaptureResult f() {
        return this.b;
    }

    @Override // defpackage.f30
    public x20 g() {
        Integer num = (Integer) this.b.get(CaptureResult.CONTROL_AE_MODE);
        if (num == null) {
            return x20.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return x20.OFF;
        }
        if (iIntValue == 1) {
            return x20.ON;
        }
        if (iIntValue == 2) {
            return x20.ON_AUTO_FLASH;
        }
        if (iIntValue == 3) {
            return x20.ON_ALWAYS_FLASH;
        }
        if (iIntValue != 4) {
            return iIntValue != 5 ? x20.UNKNOWN : x20.ON_EXTERNAL_FLASH;
        }
        return x20.ON_AUTO_FLASH_REDEYE;
    }

    @Override // defpackage.f30
    public a30 h() {
        Integer num = (Integer) this.b.get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return a30.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return a30.INACTIVE;
            case 1:
            case 3:
                return a30.SCANNING;
            case 2:
                return a30.PASSIVE_FOCUSED;
            case 4:
                return a30.LOCKED_FOCUSED;
            case 5:
                return a30.LOCKED_NOT_FOCUSED;
            case 6:
                return a30.PASSIVE_NOT_FOCUSED;
            default:
                wn2.c("C2CameraCaptureResult", "Undefined af state: " + num);
                return a30.UNKNOWN;
        }
    }

    @Override // defpackage.f30
    public c30 i() {
        Integer num = (Integer) this.b.get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return c30.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return c30.INACTIVE;
        }
        if (iIntValue == 1) {
            return c30.METERING;
        }
        if (iIntValue == 2) {
            return c30.CONVERGED;
        }
        if (iIntValue == 3) {
            return c30.LOCKED;
        }
        wn2.c("C2CameraCaptureResult", "Undefined awb state: " + num);
        return c30.UNKNOWN;
    }

    @Override // defpackage.f30
    public z20 j() {
        Integer num = (Integer) this.b.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return z20.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue == 2) {
                return z20.ON_MANUAL_AUTO;
            }
            if (iIntValue == 3 || iIntValue == 4) {
                return z20.ON_CONTINUOUS_AUTO;
            }
            if (iIntValue != 5) {
                wn2.c("C2CameraCaptureResult", "Undefined af mode: " + num);
                return z20.UNKNOWN;
            }
        }
        return z20.OFF;
    }

    @Override // defpackage.f30
    public y20 k() {
        Integer num = (Integer) this.b.get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return y20.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return y20.INACTIVE;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return y20.CONVERGED;
            }
            if (iIntValue == 3) {
                return y20.LOCKED;
            }
            if (iIntValue == 4) {
                return y20.FLASH_REQUIRED;
            }
            if (iIntValue != 5) {
                wn2.c("C2CameraCaptureResult", "Undefined ae state: " + num);
                return y20.UNKNOWN;
            }
        }
        return y20.SEARCHING;
    }

    public oy(CaptureResult captureResult) {
        this(pv4.b(), captureResult);
    }
}
