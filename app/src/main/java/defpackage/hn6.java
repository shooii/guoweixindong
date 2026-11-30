package defpackage;

import com.huawei.hms.adapter.internal.AvailableCode;
import com.tencent.trtc.TRTCCloudDef;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class hn6 implements bc6 {
    public static final bc6 a = new hn6();

    @Override // defpackage.bc6
    public final boolean a(int i) {
        switch (i) {
            case 17:
            case 18:
            case 21:
            case 22:
            case 23:
            case 24:
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return true;
            case 19:
            case TRTCCloudDef.TRTCRoleAnchor /* 20 */:
            default:
                return false;
        }
    }
}
