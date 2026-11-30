package defpackage;

import android.content.res.Resources;
import android.content.res.Resources$NotFoundException;
import android.net.Uri;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f74 implements h03 {
    public final h03 a;
    public final Resources b;

    public f74(Resources resources, h03 h03Var) {
        this.b = resources;
        this.a = h03Var;
    }

    @Override // defpackage.h03
    public /* bridge */ /* synthetic */ boolean a(Object obj) {
        return e((Integer) obj);
    }

    @Override // defpackage.h03
    public /* bridge */ /* synthetic */ h03$a b(Object obj, int i, int i2, jn3 jn3Var) {
        return c((Integer) obj, i, i2, jn3Var);
    }

    public h03$a c(Integer num, int i, int i2, jn3 jn3Var) {
        Uri uriD = d(num);
        if (uriD == null) {
            return null;
        }
        return this.a.b(uriD, i, i2, jn3Var);
    }

    public final Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.b.getResourcePackageName(num.intValue()) + '/' + this.b.getResourceTypeName(num.intValue()) + '/' + this.b.getResourceEntryName(num.intValue()));
        } catch (Resources$NotFoundException e) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e);
            return null;
        }
    }

    public boolean e(Integer num) {
        return true;
    }
}
