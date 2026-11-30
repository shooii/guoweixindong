package defpackage;

import android.media.session.MediaSessionManager$RemoteUserInfo;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class yu2 {
    public zu2 a;

    public yu2(MediaSessionManager$RemoteUserInfo mediaSessionManager$RemoteUserInfo) {
        String strA = av2.a(mediaSessionManager$RemoteUserInfo);
        if (strA == null) {
            lj5.a("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(strA)) {
            xm5.a("packageName should be nonempty");
            throw null;
        }
        this.a = new av2(mediaSessionManager$RemoteUserInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yu2) {
            return this.a.equals(((yu2) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public yu2(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                this.a = new av2(str, i, i2);
                return;
            } else {
                xm5.a("packageName should be nonempty");
                throw null;
            }
        }
        lj5.a("package shouldn't be null");
        throw null;
    }
}
