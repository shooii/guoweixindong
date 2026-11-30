package com.amap.api.mapcore2d;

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
public class fk extends fo {
    private Context a;
    private String b;
    private df e;
    private Object[] f;

    public fk(Context context, fo foVar, df dfVar, String str, Object... objArr) {
        super(foVar);
        this.a = context;
        this.b = str;
        this.e = dfVar;
        this.f = objArr;
    }

    private String b(Context context) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException {
        return db.a(this.e.b(db.a(a(context))));
    }

    @Override // com.amap.api.mapcore2d.fo
    public byte[] a(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException {
        String strA = db.a(bArr);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return db.a("{\"pinfo\":\"" + b(this.a) + "\",\"els\":[" + strA + "]}");
    }

    private String a(Context context) {
        try {
            return String.format(db.c(this.b), this.f);
        } catch (Throwable th) {
            th.printStackTrace();
            Cdo.c(th, "ofm", "gpj");
            return "";
        }
    }
}
