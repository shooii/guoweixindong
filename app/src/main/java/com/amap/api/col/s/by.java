package com.amap.api.col.s;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class by extends dm {
    @Override // com.amap.api.col.s.dm
    public String a() {
        if (TextUtils.isEmpty(h())) {
            return h();
        }
        String strH = h();
        Uri uri = Uri.parse(strH);
        if (uri.getAuthority().startsWith("dualstack-")) {
            return strH;
        }
        if (uri.getAuthority().startsWith("restsdk.amap.com")) {
            return uri.buildUpon().authority("dualstack-arestapi.amap.com").build().toString();
        }
        return uri.buildUpon().authority("dualstack-" + uri.getAuthority()).build().toString();
    }
}
