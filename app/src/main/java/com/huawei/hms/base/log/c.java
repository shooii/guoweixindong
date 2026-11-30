package com.huawei.hms.base.log;

import android.content.Context;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c implements d {
    private d a;

    @Override // com.huawei.hms.base.log.d
    public void a(String str, int i, String str2, String str3) {
        Log.println(i, "HMSSDK_" + str2, str3);
        d dVar = this.a;
        if (dVar != null) {
            dVar.a(str, i, str2, str3);
        }
    }

    @Override // com.huawei.hms.base.log.d
    public void a(d dVar) {
        this.a = dVar;
    }

    @Override // com.huawei.hms.base.log.d
    public void a(Context context, String str) {
        d dVar = this.a;
        if (dVar != null) {
            dVar.a(context, str);
        }
    }
}
