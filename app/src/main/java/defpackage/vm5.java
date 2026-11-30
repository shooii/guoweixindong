package defpackage;

import android.util.Base64;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class vm5 {
    public static boolean a(byte[] bArr) {
        String strConcat;
        if (bArr == null) {
            return false;
        }
        try {
            lo5 lo5Var = new lo5();
            lo5Var.b.put("Content-Type", "application/octet-stream");
            lo5Var.b.put("aps_c_src", Base64.encodeToString(lo5.a().getBytes(), 2));
            lo5Var.b.put("aps_c_key", Base64.encodeToString(lo5.b().getBytes(), 2));
            lo5Var.d = bArr;
            if (mm5.a) {
                strConcat = "http://cgicol.amap.com/collection/collectData?src=baseCol&ver=v74&";
            } else {
                strConcat = (mm5.b ? "https://" : "http://").concat("cgicol.amap.com/collection/collectData?src=baseCol&ver=v74&");
            }
            lo5Var.a = strConcat;
            mo5 mo5VarA = wn5.c().a(lo5Var);
            byte[] bArr2 = (mo5VarA == null || mo5VarA.a != 200) ? null : mo5VarA.c;
            return bArr2 != null && "true".equals(new String(bArr2, StandardCharsets.UTF_8));
        } catch (Exception e) {
            ko5.a(e);
            return false;
        }
    }
}
