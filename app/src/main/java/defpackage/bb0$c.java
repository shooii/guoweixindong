package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager$NameNotFoundException;
import android.location.LocationManager;
import android.os.Build$VERSION;
import io.netty.channel.internal.ChannelUtils;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class bb0$c {
    public static t3 a(int i, iz3 iz3Var, iz3 iz3Var2) {
        return i < 26 ? (t3) iz3Var.get() : (t3) iz3Var2.get();
    }

    public static BluetoothAdapter b() {
        return BluetoothAdapter.getDefaultAdapter();
    }

    public static zc4 c() {
        return ca4.e(new ba4());
    }

    public static ExecutorService d() {
        return Executors.newSingleThreadExecutor();
    }

    public static zc4 e(ExecutorService executorService) {
        return dd4.b(executorService);
    }

    public static BluetoothManager f(Context context) {
        return (BluetoothManager) context.getSystemService("bluetooth");
    }

    public static zc4 g() {
        return dd4.a();
    }

    public static ExecutorService h() {
        return Executors.newCachedThreadPool();
    }

    public static ContentResolver i(Context context) {
        return context.getContentResolver();
    }

    public static int j() {
        return Build$VERSION.SDK_INT;
    }

    public static bb0$b k(ExecutorService executorService, zc4 zc4Var, ExecutorService executorService2) {
        return new bb0$c$a(executorService, zc4Var, executorService2);
    }

    public static boolean l(Context context, int i) {
        return i >= 20 && context.getPackageManager().hasSystemFeature("android.hardware.type.watch");
    }

    public static cd2 m(int i, iz3 iz3Var, iz3 iz3Var2) {
        return i < 26 ? (cd2) iz3Var.get() : (cd2) iz3Var2.get();
    }

    public static boolean n(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD);
            int i = 0;
            while (true) {
                String[] strArr = packageInfo.requestedPermissions;
                if (i >= strArr.length) {
                    break;
                }
                if ("android.permission.BLUETOOTH_SCAN".equals(strArr[i])) {
                    return (packageInfo.requestedPermissionsFlags[i] & 65536) != 0;
                }
                i++;
            }
        } catch (PackageManager$NameNotFoundException e) {
            aa4.b(e, "Could not find application PackageInfo", new Object[0]);
        }
        return false;
    }

    public static LocationManager o(Context context) {
        return (LocationManager) context.getSystemService("location");
    }

    public static hi3 p(int i, cn2 cn2Var) {
        return i < 23 ? zi3.a(Boolean.TRUE) : cn2Var.a();
    }

    public static en2 q(int i, iz3 iz3Var, iz3 iz3Var2, iz3 iz3Var3) {
        if (i < 23) {
            return (en2) iz3Var.get();
        }
        return i < 31 ? (en2) iz3Var2.get() : (en2) iz3Var3.get();
    }

    public static String[][] r(int i, int i2) {
        return Math.min(i, i2) < 31 ? new String[0][] : new String[][]{new String[]{"android.permission.BLUETOOTH_CONNECT"}};
    }

    public static String[][] s(int i, int i2, boolean z) {
        int iMin = Math.min(i, i2);
        if (iMin < 23) {
            return new String[0][];
        }
        if (iMin < 29) {
            return new String[][]{new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}};
        }
        if (iMin < 31) {
            return new String[][]{new String[]{"android.permission.ACCESS_FINE_LOCATION"}};
        }
        return z ? new String[][]{new String[]{"android.permission.BLUETOOTH_SCAN"}} : new String[][]{new String[]{"android.permission.BLUETOOTH_SCAN"}, new String[]{"android.permission.ACCESS_FINE_LOCATION"}};
    }

    public static ec4 t(int i, iz3 iz3Var, iz3 iz3Var2) {
        return i < 24 ? (ec4) iz3Var.get() : (ec4) iz3Var2.get();
    }

    public static pc4 u(int i, iz3 iz3Var, iz3 iz3Var2, iz3 iz3Var3) {
        if (i < 21) {
            return (pc4) iz3Var.get();
        }
        return i < 23 ? (pc4) iz3Var2.get() : (pc4) iz3Var3.get();
    }

    public static int v(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion;
        } catch (Throwable unused) {
            return Integer.MAX_VALUE;
        }
    }
}
