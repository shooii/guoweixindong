package com.amap.api.mapcore2d;

import android.text.TextUtils;
import com.amap.api.services.geocoder.GeocodeSearch;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gc {
    private static gc b;
    private gg c = null;
    private long d = 0;
    private long e = 0;
    long a = 0;

    private gc() {
    }

    public final gg a(gg ggVar) {
        if (gy.b() - this.a > 30000) {
            this.c = ggVar;
            this.a = gy.b();
            return this.c;
        }
        this.a = gy.b();
        if (!gk.a(this.c) || !gk.a(ggVar)) {
            this.d = gy.b();
            this.c = ggVar;
            return ggVar;
        }
        if (ggVar.getTime() == this.c.getTime() && ggVar.getAccuracy() < 300.0f) {
            return ggVar;
        }
        if (ggVar.getProvider().equalsIgnoreCase(GeocodeSearch.GPS)) {
            this.d = gy.b();
            this.c = ggVar;
            return ggVar;
        }
        if (ggVar.c() != this.c.c()) {
            this.d = gy.b();
            this.c = ggVar;
            return ggVar;
        }
        if (!ggVar.getBuildingId().equals(this.c.getBuildingId()) && !TextUtils.isEmpty(ggVar.getBuildingId())) {
            this.d = gy.b();
            this.c = ggVar;
            return ggVar;
        }
        float fA = gy.a(new double[]{ggVar.getLatitude(), ggVar.getLongitude(), this.c.getLatitude(), this.c.getLongitude()});
        float accuracy = this.c.getAccuracy();
        float accuracy2 = ggVar.getAccuracy();
        float f = accuracy2 - accuracy;
        long jB = gy.b();
        long j = jB - this.d;
        if ((accuracy < 101.0f && accuracy2 > 299.0f) || (accuracy > 299.0f && accuracy2 > 299.0f)) {
            long j2 = this.e;
            if (j2 == 0) {
                this.e = jB;
            } else if (jB - j2 > 30000) {
                this.d = jB;
                this.c = ggVar;
                this.e = 0L;
                return ggVar;
            }
            return this.c;
        }
        if (accuracy2 < 101.0f && accuracy > 299.0f) {
            this.d = jB;
            this.c = ggVar;
            this.e = 0L;
            return ggVar;
        }
        if (accuracy2 <= 299.0f) {
            this.e = 0L;
        }
        if (fA < 10.0f && fA > 0.1d && accuracy2 > 5.0f) {
            if (f >= -300.0f) {
                return this.c;
            }
            if (accuracy / accuracy2 < 2.0f) {
                return this.c;
            }
            this.d = jB;
            this.c = ggVar;
            return ggVar;
        }
        if (f < 300.0f) {
            this.d = gy.b();
            this.c = ggVar;
            return ggVar;
        }
        if (j < 30000) {
            return this.c;
        }
        this.d = gy.b();
        this.c = ggVar;
        return ggVar;
    }

    public static gg b(gg ggVar) {
        return ggVar;
    }

    public static synchronized gc a() {
        gc gcVar;
        gcVar = b;
        if (gcVar == null) {
            gcVar = new gc();
            b = gcVar;
        }
        return gcVar;
    }
}
