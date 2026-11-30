package defpackage;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build$VERSION;
import android.view.View;
import android.view.Window;
import com.bluetrum.utils.BluetoothUtils;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class e61 {
    public static final int a = Color.argb(230, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
    public static final int b = Color.argb(128, 27, 27, 27);
    public static k61 c;

    public static final void a(xg0 xg0Var) {
        xg0Var.getClass();
        c(xg0Var, null, null, 3, null);
    }

    public static final void b(xg0 xg0Var, fv4 fv4Var, fv4 fv4Var2) {
        xg0Var.getClass();
        fv4Var.getClass();
        fv4Var2.getClass();
        View decorView = xg0Var.getWindow().getDecorView();
        decorView.getClass();
        Function1 function1A = fv4Var.a();
        Resources resources = decorView.getResources();
        resources.getClass();
        boolean zBooleanValue = ((Boolean) function1A.invoke(resources)).booleanValue();
        Function1 function1A2 = fv4Var2.a();
        Resources resources2 = decorView.getResources();
        resources2.getClass();
        boolean zBooleanValue2 = ((Boolean) function1A2.invoke(resources2)).booleanValue();
        k61 i61Var = c;
        if (i61Var == null) {
            i61Var = Build$VERSION.SDK_INT >= 30 ? new i61() : new h61();
        }
        k61 k61Var = i61Var;
        Window window = xg0Var.getWindow();
        window.getClass();
        k61Var.a(fv4Var, fv4Var2, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = xg0Var.getWindow();
        window2.getClass();
        k61Var.b(window2);
    }

    public static /* synthetic */ void c(xg0 xg0Var, fv4 fv4Var, fv4 fv4Var2, int i, Object obj) {
        if ((i & 1) != 0) {
            fv4Var = fv4$a.b(fv4.e, 0, 0, null, 4, null);
        }
        if ((i & 2) != 0) {
            fv4Var2 = fv4$a.b(fv4.e, a, b, null, 4, null);
        }
        b(xg0Var, fv4Var, fv4Var2);
    }
}
