package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import com.google.common.collect.r;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o42 implements bu2 {
    public final pn0$a a;
    public final String b;
    public final boolean c;
    public final Map d;

    public o42(String str, boolean z, pn0$a pn0_a) {
        fw3.d((z && TextUtils.isEmpty(str)) ? false : true);
        this.a = pn0_a;
        this.b = str;
        this.c = z;
        this.d = new HashMap();
    }

    @Override // defpackage.bu2
    public bu2$b a(UUID uuid, va1$d va1_d) {
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrB = cv.b("{\"signedRequest\":\"".getBytes(charset), va1_d.a(), "\"}".getBytes(charset));
        return i41.a(this.a.a(), va1_d.b(), bArrB, r.of("Content-Type", dw2.D0.toString(), "Content-Length", String.valueOf(bArrB.length)));
    }

    @Override // defpackage.bu2
    public bu2$b b(UUID uuid, va1$a va1_a) throws cu2 {
        String str;
        String strB = va1_a.b();
        if (this.c || TextUtils.isEmpty(strB)) {
            strB = this.b;
        }
        if (TextUtils.isEmpty(strB)) {
            un0$b un0_b = new un0$b();
            Uri uri = Uri.EMPTY;
            throw new cu2(un0_b.i(uri).a(), uri, r.of(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = ev.e;
        if (uuid2.equals(uuid)) {
            str = "text/xml";
        } else {
            str = ev.c.equals(uuid) ? "application/json" : "application/octet-stream";
        }
        map.put("Content-Type", str);
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.d) {
            map.putAll(this.d);
        }
        return i41.a(this.a.a(), strB, va1_a.a(), map);
    }

    public void c(String str, String str2) {
        fw3.n(str);
        fw3.n(str2);
        synchronized (this.d) {
            this.d.put(str, str2);
        }
    }
}
