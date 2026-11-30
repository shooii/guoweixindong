package defpackage;

import android.net.Uri;
import android.net.Uri$Builder;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class zq5 extends fl5 {
    @Override // defpackage.fl5
    public String m() {
        Uri$Builder uri$BuilderBuildUpon;
        String str;
        boolean zIsEmpty = TextUtils.isEmpty(j());
        String strJ = j();
        if (zIsEmpty) {
            return strJ;
        }
        Uri uri = Uri.parse(strJ);
        if (uri.getAuthority().startsWith("dualstack-")) {
            return strJ;
        }
        if (uri.getAuthority().startsWith("restsdk.amap.com")) {
            uri$BuilderBuildUpon = uri.buildUpon();
            str = "dualstack-arestapi.amap.com";
        } else {
            uri$BuilderBuildUpon = uri.buildUpon();
            str = "dualstack-" + uri.getAuthority();
        }
        return uri$BuilderBuildUpon.authority(str).build().toString();
    }
}
