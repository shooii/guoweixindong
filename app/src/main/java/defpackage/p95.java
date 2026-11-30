package defpackage;

import android.util.Range;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class p95 {
    public long a;
    public long b;
    public double c;
    public Range d;

    public p95(float f) {
        fw3.d(f > BitmapDescriptorFactory.HUE_RED);
        Range range = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) f)));
        this.d = range;
        this.c = ((Double) range.getUpper()).doubleValue();
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }

    public final double a(long j, long j2) {
        long j3 = this.a;
        if (j3 != -9223372036854775807L) {
            long j4 = this.b;
            if (j4 != -9223372036854775807L && j != j3) {
                return (j2 - j4) / (j - j3);
            }
        }
        return ((Double) this.d.getUpper()).doubleValue();
    }

    public void b(long j, long j2) {
        fw3.d(j != -9223372036854775807L);
        fw3.d(j2 != -9223372036854775807L);
        f(((Double) this.d.clamp(Double.valueOf(a(j, j2)))).doubleValue());
        this.a = j;
        this.b = j2;
    }

    public long c(long j) {
        long j2 = this.a;
        if (j2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (long) (this.b + ((j - j2) * this.c));
    }

    public void d() {
        this.c = ((Double) this.d.getUpper()).doubleValue();
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }

    public void e(float f) {
        fw3.d(f > BitmapDescriptorFactory.HUE_RED);
        this.d = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) f)));
        d();
    }

    public final void f(double d) {
        this.c = (this.c * 0.800000011920929d) + (d * 0.20000000298023224d);
    }
}
