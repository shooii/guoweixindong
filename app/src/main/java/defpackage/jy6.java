package defpackage;

import android.os.SystemClock;
import com.huawei.agconnect.exception.AGCServerException;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class jy6 implements Closeable {
    public static final Map h = new HashMap();
    public final String a;
    public int b;
    public double c;
    public long d;
    public long e;
    public long f;
    public long g;

    public jy6(String str) {
        this.f = 2147483647L;
        this.g = -2147483648L;
        this.a = str;
    }

    public static jy6 j(String str) {
        s07.a();
        if (!s07.b()) {
            return fy6.k();
        }
        Map map = h;
        if (map.get("detectorTaskWithResource#run") == null) {
            map.put("detectorTaskWithResource#run", new jy6("detectorTaskWithResource#run"));
        }
        return (jy6) map.get("detectorTaskWithResource#run");
    }

    public final void a() {
        this.b = 0;
        this.c = 0.0d;
        this.d = 0L;
        this.f = 2147483647L;
        this.g = -2147483648L;
    }

    public jy6 b() {
        this.d = SystemClock.elapsedRealtimeNanos() / 1000;
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.d;
        if (j != 0) {
            i(j);
        } else {
            uk5.a("Did you forget to call start()?");
        }
    }

    public void e(long j) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        long j2 = this.e;
        if (j2 != 0 && jElapsedRealtimeNanos - j2 >= 1000000) {
            a();
        }
        this.e = jElapsedRealtimeNanos;
        this.b++;
        this.c += j;
        this.f = Math.min(this.f, j);
        this.g = Math.max(this.g, j);
        if (this.b % 50 == 0) {
            String.format(Locale.US, "[%s] cur=%dus, counts=%d, min=%dus, max=%dus, avg=%dus", this.a, Long.valueOf(j), Integer.valueOf(this.b), Long.valueOf(this.f), Long.valueOf(this.g), Integer.valueOf((int) (this.c / ((double) this.b))));
            s07.a();
        }
        if (this.b % AGCServerException.UNKNOW_EXCEPTION == 0) {
            a();
        }
    }

    public void i(long j) {
        e((SystemClock.elapsedRealtimeNanos() / 1000) - j);
    }

    public /* synthetic */ jy6(String str, hy6 hy6Var) {
        this("unusedTag");
    }
}
