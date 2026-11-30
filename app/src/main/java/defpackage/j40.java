package defpackage;

import android.content.Context;
import android.content.pm.PackageManager$NameNotFoundException;
import android.content.pm.ServiceInfo;
import android.os.Build$VERSION;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class j40 {
    public final Context a;
    public k40 b;
    public k40 c;

    public j40(Context context) {
        this.a = context;
        if (Build$VERSION.SDK_INT >= 35) {
            this.c = new qz(context);
        }
        this.b = b();
    }

    public i40 a(String str) {
        ArrayList arrayList = new ArrayList();
        k40 k40Var = this.b;
        if (k40Var != null) {
            arrayList.add(k40Var.a(str));
        }
        k40 k40Var2 = this.c;
        if (k40Var2 != null) {
            try {
                arrayList.add(k40Var2.a(str));
            } catch (UnsupportedOperationException unused) {
            }
        }
        return new z3(arrayList);
    }

    public final k40 b() {
        String string;
        try {
            ServiceInfo[] serviceInfoArr = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 132).services;
            if (serviceInfoArr == null) {
                return null;
            }
            String str = null;
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                Bundle bundle = serviceInfo.metaData;
                if (bundle != null && (string = bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                    if (str != null) {
                        uk5.a("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                        return null;
                    }
                    str = string;
                }
            }
            if (str == null) {
                return null;
            }
            return c(str);
        } catch (PackageManager$NameNotFoundException unused) {
            return null;
        }
    }

    public final k40 c(String str) {
        try {
            return (k40) Class.forName(str).getConstructor(Context.class).newInstance(this.a);
        } catch (Exception e) {
            wk0.a("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e);
            return null;
        }
    }
}
