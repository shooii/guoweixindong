package defpackage;

import android.text.TextUtils;
import com.amap.api.location.AMapLocation;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class xo5 {
    public yo5 a = null;
    public long b = 0;
    public long c = 0;
    public boolean d = true;
    public int e = 0;
    public long f = 0;
    public AMapLocation g = null;
    public long h = 0;

    public final AMapLocation a(AMapLocation aMapLocation) {
        if (gq5.q(aMapLocation)) {
            long jB = gq5.B() - this.h;
            this.h = gq5.B();
            if (jB <= 5000) {
                AMapLocation aMapLocation2 = this.g;
                if (aMapLocation2 == null) {
                    this.g = aMapLocation;
                    return aMapLocation;
                }
                if (1 != aMapLocation2.getLocationType() && !"gps".equalsIgnoreCase(this.g.getProvider())) {
                    this.g = aMapLocation;
                    return aMapLocation;
                }
                if (this.g.getAltitude() == aMapLocation.getAltitude() && this.g.getLongitude() == aMapLocation.getLongitude()) {
                    this.g = aMapLocation;
                    return aMapLocation;
                }
                long jAbs = Math.abs(aMapLocation.getTime() - this.g.getTime());
                if (30000 < jAbs) {
                    this.g = aMapLocation;
                    return aMapLocation;
                }
                if (gq5.c(aMapLocation, this.g) > (((this.g.getSpeed() + aMapLocation.getSpeed()) * jAbs) / 2000.0f) + ((this.g.getAccuracy() + aMapLocation.getAccuracy()) * 2.0f) + 3000.0f) {
                    return this.g;
                }
                this.g = aMapLocation;
                return aMapLocation;
            }
        }
        return aMapLocation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final yo5 b(yo5 yo5Var) {
        if (gq5.B() - this.f > 30000) {
            this.a = yo5Var;
            this.f = gq5.B();
            return this.a;
        }
        this.f = gq5.B();
        if (!gq5.r(this.a) || !gq5.r(yo5Var)) {
            this.b = gq5.B();
            this.a = yo5Var;
            return yo5Var;
        }
        if (yo5Var.getTime() == this.a.getTime() && yo5Var.getAccuracy() < 300.0f) {
            return yo5Var;
        }
        if ("gps".equals(yo5Var.getProvider())) {
            this.b = gq5.B();
            this.a = yo5Var;
            return yo5Var;
        }
        if (yo5Var.y() != this.a.y()) {
            this.b = gq5.B();
            this.a = yo5Var;
            return yo5Var;
        }
        if (yo5Var.getBuildingId() != null && !yo5Var.getBuildingId().equals(this.a.getBuildingId()) && !TextUtils.isEmpty(yo5Var.getBuildingId())) {
            this.b = gq5.B();
            this.a = yo5Var;
            return yo5Var;
        }
        this.e = yo5Var.getLocationType();
        float fC = gq5.c(yo5Var, this.a);
        float accuracy = this.a.getAccuracy();
        float accuracy2 = yo5Var.getAccuracy();
        float f = accuracy2 - accuracy;
        long jB = gq5.B();
        long j = jB - this.b;
        boolean z = false;
        boolean z2 = accuracy <= 100.0f && accuracy2 > 299.0f;
        if (accuracy > 299.0f && accuracy2 > 299.0f) {
            z = true;
        }
        if (z2 || z) {
            long j2 = this.c;
            if (j2 == 0) {
                this.c = jB;
            } else if (jB - j2 > 30000) {
                this.b = jB;
                this.a = yo5Var;
                this.c = 0L;
                return yo5Var;
            }
            yo5 yo5VarE = e(this.a);
            this.a = yo5VarE;
            return yo5VarE;
        }
        if (accuracy2 < 100.0f && accuracy > 299.0f) {
            this.b = jB;
            this.a = yo5Var;
            this.c = 0L;
            return yo5Var;
        }
        if (accuracy2 <= 299.0f) {
            this.c = 0L;
        }
        if (fC >= 10.0f || fC <= 0.1d || accuracy2 <= 5.0f) {
            if (f < 300.0f) {
                this.b = gq5.B();
                this.a = yo5Var;
                return yo5Var;
            }
            if (j >= 30000) {
                this.b = gq5.B();
                this.a = yo5Var;
                return yo5Var;
            }
            yo5 yo5VarE2 = e(this.a);
            this.a = yo5VarE2;
            return yo5VarE2;
        }
        if (f >= -300.0f) {
            yo5 yo5VarE3 = e(this.a);
            this.a = yo5VarE3;
            return yo5VarE3;
        }
        if (accuracy / accuracy2 >= 2.0f) {
            this.b = jB;
            this.a = yo5Var;
            return yo5Var;
        }
        yo5 yo5VarE4 = e(this.a);
        this.a = yo5VarE4;
        return yo5VarE4;
    }

    public final void c() {
        this.a = null;
        this.b = 0L;
        this.c = 0L;
        this.g = null;
        this.h = 0L;
    }

    public final void d(boolean z) {
        this.d = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final yo5 e(yo5 yo5Var) {
        int i;
        if (gq5.r(yo5Var)) {
            if (!this.d || !wp5.f(yo5Var.getTime())) {
                i = this.e;
            } else if (yo5Var.getLocationType() == 5 || yo5Var.getLocationType() == 6) {
                i = 4;
            }
            yo5Var.setLocationType(i);
            return yo5Var;
        }
        return yo5Var;
    }
}
