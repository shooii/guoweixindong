package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager$NameNotFoundException;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yx2$a {
    public final Context a;
    public Map b = null;

    public yx2$a(Context context) {
        this.a = context;
    }

    public static Bundle d(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("BackendRegistry", "Context has no PackageManager.");
                return null;
            }
            ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
            if (serviceInfo != null) {
                return serviceInfo.metaData;
            }
            Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
            return null;
        } catch (PackageManager$NameNotFoundException unused) {
            Log.w("BackendRegistry", "Application info not found.");
            return null;
        }
    }

    public final Map a(Context context) {
        Bundle bundleD = d(context);
        if (bundleD == null) {
            Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        for (String str : bundleD.keySet()) {
            Object obj = bundleD.get(str);
            if ((obj instanceof String) && str.startsWith("backend:")) {
                for (String str2 : ((String) obj).split(",", -1)) {
                    String strTrim = str2.trim();
                    if (!strTrim.isEmpty()) {
                        map.put(strTrim, str.substring(8));
                    }
                }
            }
        }
        return map;
    }

    public fm b(String str) {
        String str2 = (String) c().get(str);
        if (str2 == null) {
            return null;
        }
        try {
            return (fm) Class.forName(str2).asSubclass(fm.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            Log.w("BackendRegistry", String.format("Class %s is not found.", str2), e);
            return null;
        } catch (IllegalAccessException e2) {
            Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e2);
            return null;
        } catch (InstantiationException e3) {
            Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e3);
            return null;
        } catch (NoSuchMethodException e4) {
            Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e4);
            return null;
        } catch (InvocationTargetException e5) {
            Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e5);
            return null;
        }
    }

    public final Map c() {
        Map map = this.b;
        if (map != null) {
            return map;
        }
        Map mapA = a(this.a);
        this.b = mapA;
        return mapA;
    }
}
