package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class w01 {
    public static Boolean a;
    public static Boolean b;
    public static Boolean c;
    public static Boolean d;

    public static boolean a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        Boolean boolValueOf = d;
        if (boolValueOf == null) {
            boolean z = false;
            if (vt3.f() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z = true;
            }
            boolValueOf = Boolean.valueOf(z);
            d = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    public static boolean b(Context context) {
        return f(context.getPackageManager());
    }

    public static boolean c(Context context) {
        if (b(context) && !vt3.e()) {
            return true;
        }
        if (d(context)) {
            return !vt3.f() || vt3.h();
        }
        return false;
    }

    public static boolean d(Context context) {
        Boolean boolValueOf = b;
        if (boolValueOf == null) {
            boolean z = false;
            if (vt3.d() && context.getPackageManager().hasSystemFeature("cn.google")) {
                z = true;
            }
            boolValueOf = Boolean.valueOf(z);
            b = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    public static boolean e(Context context) {
        Boolean boolValueOf = c;
        if (boolValueOf == null) {
            boolean z = true;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.iot") && !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
            c = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    public static boolean f(PackageManager packageManager) {
        Boolean boolValueOf = a;
        if (boolValueOf == null) {
            boolean z = false;
            if (vt3.c() && packageManager.hasSystemFeature("android.hardware.type.watch")) {
                z = true;
            }
            boolValueOf = Boolean.valueOf(z);
            a = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }
}
