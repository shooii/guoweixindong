package defpackage;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vn0$c$a implements vn0$a {
    public final /* synthetic */ vn0$c a;

    public vn0$c$a(vn0$c vn0_c) {
        this.a = vn0_c;
    }

    @Override // defpackage.vn0$a
    public Class a() {
        return InputStream.class;
    }

    @Override // defpackage.vn0$a
    public /* bridge */ /* synthetic */ Object b(String str) {
        return d(str);
    }

    public void c(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // defpackage.vn0$a
    public /* bridge */ /* synthetic */ void close(Object obj) throws IOException {
        c((InputStream) obj);
    }

    public InputStream d(String str) {
        if (!str.startsWith("data:image")) {
            xm5.a("Not a valid image data URL.");
            return null;
        }
        int iIndexOf = str.indexOf(44);
        if (iIndexOf == -1) {
            xm5.a("Missing comma in data URL.");
            return null;
        }
        if (str.substring(0, iIndexOf).endsWith(";base64")) {
            return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
        }
        xm5.a("Not a base64 image data URL.");
        return null;
    }
}
