package com.umeng.commonsdk;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMLogDataProtocol$UMBusinessType;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.a;
import com.umeng.commonsdk.internal.b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UMConfigureInternation$1 implements Runnable {
    final /* synthetic */ Context a;

    public UMConfigureInternation$1(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            String currentProcessName = UMFrUtils.getCurrentProcessName(this.a);
            String packageName = this.a.getPackageName();
            if (TextUtils.isEmpty(currentProcessName) || TextUtils.isEmpty(packageName) || !currentProcessName.equals(packageName) || !UMEnvelopeBuild.isReadyBuild(this.a, UMLogDataProtocol$UMBusinessType.U_INTERNAL)) {
                return;
            }
            Context context = this.a;
            UMWorkDispatch.sendEvent(context, a.n, b.a(context).a(), null, 5000L);
        } catch (Throwable unused) {
        }
    }
}
