package defpackage;

import android.os.SystemClock;
import com.amap.api.services.core.AMapException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l00$j$a {
    public final long a;
    public long b = -1;
    public final /* synthetic */ l00$j c;

    public l00$j$a(l00$j l00_j, long j) {
        this.c = l00_j;
        this.a = j;
    }

    public boolean a() {
        if (b() < d()) {
            return true;
        }
        e();
        return false;
    }

    public long b() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = this.b;
        if (j == -1) {
            this.b = jUptimeMillis;
            j = jUptimeMillis;
        }
        return jUptimeMillis - j;
    }

    public int c() {
        if (!this.c.f()) {
            return 700;
        }
        long jB = b();
        if (jB <= 120000) {
            return 1000;
        }
        if (jB <= 300000) {
            return 2000;
        }
        return AMapException.CODE_AMAP_SHARE_LICENSE_IS_EXPIRED;
    }

    public int d() {
        boolean zF = this.c.f();
        long j = this.a;
        if (zF) {
            if (j > 0) {
                return Math.min((int) j, 1800000);
            }
            return 1800000;
        }
        if (j > 0) {
            return Math.min((int) j, 10000);
        }
        return 10000;
    }

    public void e() {
        this.b = -1L;
    }
}
