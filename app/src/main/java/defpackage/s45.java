package defpackage;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import cn.jiguang.internal.JConstants;
import com.amap.api.services.geocoder.GeocodeSearch;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class s45 {
    public static s45 d;
    public final Context a;
    public final LocationManager b;
    public final s45$a c = new s45$a();

    public s45(Context context, LocationManager locationManager) {
        this.a = context;
        this.b = locationManager;
    }

    public static s45 a(Context context) {
        s45 s45Var = d;
        if (s45Var != null) {
            return s45Var;
        }
        Context applicationContext = context.getApplicationContext();
        s45 s45Var2 = new s45(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        d = s45Var2;
        return s45Var2;
    }

    public final Location b() {
        Location locationC = jq3.b(this.a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location locationC2 = jq3.b(this.a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c(GeocodeSearch.GPS) : null;
        if (locationC2 == null || locationC == null) {
            return locationC2 != null ? locationC2 : locationC;
        }
        return locationC2.getTime() > locationC.getTime() ? locationC2 : locationC;
    }

    public final Location c(String str) {
        try {
            if (this.b.isProviderEnabled(str)) {
                return this.b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean d() {
        s45$a s45_a = this.c;
        if (e()) {
            return s45_a.a;
        }
        Location locationB = b();
        if (locationB != null) {
            f(locationB);
            return s45_a.a;
        }
        int i = Calendar.getInstance().get(11);
        return i < 6 || i >= 22;
    }

    public final boolean e() {
        return this.c.b > System.currentTimeMillis();
    }

    public final void f(Location location) {
        long j;
        s45$a s45_a = this.c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        r45 r45VarB = r45.b();
        r45VarB.a(jCurrentTimeMillis - JConstants.DAY, location.getLatitude(), location.getLongitude());
        r45VarB.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z = r45VarB.c == 1;
        long j2 = r45VarB.b;
        long j3 = r45VarB.a;
        r45VarB.a(jCurrentTimeMillis + JConstants.DAY, location.getLatitude(), location.getLongitude());
        long j4 = r45VarB.b;
        if (j2 == -1 || j3 == -1) {
            j = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis > j3) {
                j2 = j4;
            } else if (jCurrentTimeMillis > j2) {
                j2 = j3;
            }
            j = j2 + JConstants.MIN;
        }
        s45_a.a = z;
        s45_a.b = j;
    }
}
