package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build$VERSION;
import android.view.InputDevice;
import android.view.ViewConfiguration;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class za5 {
    public static int a(Resources resources, int i, or4 or4Var, int i2) {
        int dimensionPixelSize;
        if (i != -1) {
            return (i == 0 || (dimensionPixelSize = resources.getDimensionPixelSize(i)) < 0) ? i2 : dimensionPixelSize;
        }
        return ((Integer) or4Var.get()).intValue();
    }

    public static int b(Resources resources, String str, String str2) {
        return resources.getIdentifier(str, str2, "android");
    }

    public static int c(Resources resources, int i, int i2) {
        if (i == 4194304 && i2 == 26) {
            return b(resources, "config_viewMaxRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    public static int d(Resources resources, int i, int i2) {
        if (i == 4194304 && i2 == 26) {
            return b(resources, "config_viewMinRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    public static float e(ViewConfiguration viewConfiguration, Context context) {
        return za5$a.a(viewConfiguration);
    }

    public static int f(Context context, ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        if (Build$VERSION.SDK_INT >= 34) {
            return za5$c.a(viewConfiguration, i, i2, i3);
        }
        if (!i(i, i2, i3)) {
            return Integer.MIN_VALUE;
        }
        Resources resources = context.getResources();
        int iC = c(resources, i3, i2);
        Objects.requireNonNull(viewConfiguration);
        return a(resources, iC, new xa5(viewConfiguration), Integer.MIN_VALUE);
    }

    public static int g(Context context, ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        if (Build$VERSION.SDK_INT >= 34) {
            return za5$c.b(viewConfiguration, i, i2, i3);
        }
        if (!i(i, i2, i3)) {
            return Integer.MAX_VALUE;
        }
        Resources resources = context.getResources();
        int iD = d(resources, i3, i2);
        Objects.requireNonNull(viewConfiguration);
        return a(resources, iD, new ya5(viewConfiguration), Integer.MAX_VALUE);
    }

    public static float h(ViewConfiguration viewConfiguration, Context context) {
        return za5$a.b(viewConfiguration);
    }

    public static boolean i(int i, int i2, int i3) {
        InputDevice device = InputDevice.getDevice(i);
        return (device == null || device.getMotionRange(i2, i3) == null) ? false : true;
    }

    public static boolean j(ViewConfiguration viewConfiguration, Context context) {
        return za5$b.b(viewConfiguration);
    }
}
