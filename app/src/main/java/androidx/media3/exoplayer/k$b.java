package androidx.media3.exoplayer;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class k$b {
    public long a = -9223372036854775807L;
    public float b = -3.4028235E38f;
    public long c = -9223372036854775807L;

    public static /* synthetic */ long a(k$b k_b) {
        return k_b.a;
    }

    public static /* synthetic */ float b(k$b k_b) {
        return k_b.b;
    }

    public static /* synthetic */ long c(k$b k_b) {
        return k_b.c;
    }

    public k d() {
        return new k(this, null);
    }

    public k$b e(long j) {
        fw3.d(j >= 0 || j == -9223372036854775807L);
        this.c = j;
        return this;
    }

    public k$b f(long j) {
        this.a = j;
        return this;
    }

    public k$b g(float f) {
        fw3.d(f > BitmapDescriptorFactory.HUE_RED || f == -3.4028235E38f);
        this.b = f;
        return this;
    }
}
