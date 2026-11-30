package defpackage;

import android.content.Context;
import com.tencent.bugly.crashreport.CrashReport;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.MobclickAgent$PageMode;
import com.umeng.commonsdk.UMConfigure;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class m55 {
    public static void a(Context context) {
        try {
            if (UMConfigure.isInit) {
                return;
            }
            UMConfigure.init(context, "67c93c228f232a05f1287232", "Umeng", 1, null);
            MobclickAgent.setPageCollectionMode(MobclickAgent$PageMode.AUTO);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void b(Context context) {
        try {
            UMConfigure.preInit(context, "67c93c228f232a05f1287232", "Umeng");
            UMConfigure.setLogEnabled(true);
            MobclickAgent.setPageCollectionMode(MobclickAgent$PageMode.MANUAL);
            if (pw3.f()) {
                a(context);
                CrashReport.initCrashReport(context, "6b3388e6ad", false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
