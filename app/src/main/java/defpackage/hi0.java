package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable$Creator;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.network.grs.GrsBaseInfo$CountryCodeSource;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant$HaKey;
import com.tencent.trtc.TRTCCloudDef;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class hi0 extends k1 {
    public final int a;
    public final int b;
    public final PendingIntent c;
    public final String d;
    public static final hi0 e = new hi0(0);
    public static final Parcelable$Creator<hi0> CREATOR = new h16();

    public hi0(int i, int i2, PendingIntent pendingIntent, String str) {
        this.a = i;
        this.b = i2;
        this.c = pendingIntent;
        this.d = str;
    }

    public static String f(int i) {
        if (i == 99) {
            return "UNFINISHED";
        }
        if (i == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i) {
            case -1:
                return GrsBaseInfo$CountryCodeSource.UNKNOWN;
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case TRTCCloudDef.TRTCRoleAnchor /* 20 */:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return "UNKNOWN_ERROR_CODE(" + i + ")";
                }
        }
    }

    public int a() {
        return this.b;
    }

    public String b() {
        return this.d;
    }

    public PendingIntent c() {
        return this.c;
    }

    public boolean d() {
        return (this.b == 0 || this.c == null) ? false : true;
    }

    public boolean e() {
        return this.b == 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hi0)) {
            return false;
        }
        hi0 hi0Var = (hi0) obj;
        return this.b == hi0Var.b && bi3.a(this.c, hi0Var.c) && bi3.a(this.d, hi0Var.d);
    }

    public int hashCode() {
        return bi3.b(Integer.valueOf(this.b), this.c, this.d);
    }

    public String toString() {
        bi3$a bi3_aC = bi3.c(this);
        bi3_aC.a(HiAnalyticsConstant$HaKey.BI_KEY_RESULT, f(this.b));
        bi3_aC.a("resolution", this.c);
        bi3_aC.a(CrashHianalyticsData.MESSAGE, this.d);
        return bi3_aC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2 = this.a;
        int iA = gb4.a(parcel);
        gb4.j(parcel, 1, i2);
        gb4.j(parcel, 2, a());
        gb4.m(parcel, 3, c(), i, false);
        gb4.n(parcel, 4, b(), false);
        gb4.b(parcel, iA);
    }

    public hi0(int i) {
        this(i, null, null);
    }

    public hi0(int i, PendingIntent pendingIntent) {
        this(i, pendingIntent, null);
    }

    public hi0(int i, PendingIntent pendingIntent, String str) {
        this(1, i, pendingIntent, str);
    }
}
