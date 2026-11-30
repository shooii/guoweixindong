package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dx extends eb {
    private Context a;
    private String b;
    private cz e;
    private Object[] f;

    public dx(Context context, eb ebVar, cz czVar, String str, Object... objArr) {
        super(ebVar);
        this.a = context;
        this.b = str;
        this.e = czVar;
        this.f = objArr;
    }

    private String b() {
        try {
            return String.format(cd.c(this.b), this.f);
        } catch (Throwable th) {
            th.printStackTrace();
            cs.c(th, "ofm", "gpj");
            return "";
        }
    }

    @Override // com.amap.api.col.s.eb
    public final byte[] a(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException {
        String strA = cd.a(bArr);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return cd.a("{\"pinfo\":\"" + cd.a(this.e.b(cd.a(b()))) + "\",\"els\":[" + strA + "]}");
    }
}
