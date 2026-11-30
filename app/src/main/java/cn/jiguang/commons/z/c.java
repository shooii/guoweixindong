package cn.jiguang.commons.z;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.commons.L.k;
import cn.jiguang.commons.L.m;
import cn.jiguang.commons.L.p;
import defpackage.tl5;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c {
    private final Context a;

    public c(Context context) {
        this.a = context;
    }

    public d$c a(String str, String str2) {
        cn.jiguang.commons.A.a aVarF = cn.jiguang.commons.A.a.f();
        aVarF.l(3070);
        cn.jiguang.commons.w.a.a("JSM", "s d: " + str);
        try {
            cn.jiguang.commons.x.d dVarC = e.c(str, "GET");
            if (dVarC == null) {
                throw new IOException("failed to download file: response is null");
            }
            int iD = dVarC.d();
            if (iD != 200) {
                aVarF.l(3085);
                throw new IOException("download failed with response code: " + iD);
            }
            byte[] bArrC = dVarC.c();
            if (bArrC == null || bArrC.length == 0) {
                aVarF.l(3095);
                throw new IOException("File size exceeds maximum allowed size");
            }
            String strA = e.a(dVarC);
            if (TextUtils.isEmpty(strA)) {
                strA = e.g();
            }
            d$c d_cA = a(bArrC, strA);
            a(str2, d_cA.d);
            if (!TextUtils.isEmpty(strA)) {
                e.e(strA);
                cn.jiguang.commons.w.a.a("JSM", "save zip md5: " + strA);
            }
            aVarF.l(3072);
            return d_cA;
        } catch (Exception e) {
            aVarF.l(3075);
            cn.jiguang.commons.w.a.c("JSM", "dl f: " + e.getMessage());
            return new d$c(false, null, null);
        }
    }

    private d$c a(byte[] bArr, String str) throws Exception {
        cn.jiguang.commons.A.a aVarF = cn.jiguang.commons.A.a.f();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strD = k.d(bArr);
        if (!TextUtils.equals(strD, str)) {
            aVarF.l(3086);
            cn.jiguang.commons.w.a.c("JSM", "m f: " + str + " vs " + strD);
            tl5.a("MD5 validation failed");
            return null;
        }
        aVarF.l(3087);
        cn.jiguang.commons.w.a.a("JSM", "m ok");
        try {
            byte[] bArrA = p.a(bArr);
            aVarF.l(3089);
            String strA = g.a(bArrA);
            if (strA != null) {
                cn.jiguang.commons.w.a.a("JSM", "v info: ".concat(strA));
            }
            return new d$c(true, strA, bArrA);
        } catch (Exception e) {
            aVarF.l(3088);
            cn.jiguang.commons.w.a.c("JSM", "decompress err: " + e.getMessage());
            throw e;
        }
    }

    private void a(String str, byte[] bArr) {
        cn.jiguang.commons.A.a aVarF = cn.jiguang.commons.A.a.f();
        if (bArr == null || bArr.length == 0) {
            aVarF.l(3090);
            sk5.a("Downloaded data is null or empty");
            return;
        }
        if (!a(bArr)) {
            aVarF.l(3091);
            cn.jiguang.commons.w.a.c("JSM", "d invalid");
            sk5.a("Downloaded data validation failed");
            return;
        }
        String strD = k.d(bArr);
        if (!m.a(new File(a.a(this.a, str)), bArr)) {
            aVarF.l(3092);
            sk5.a("Failed to save file atomically");
            return;
        }
        if (!a(str, bArr.length, strD)) {
            aVarF.l(3094);
            sk5.a("Saved file integrity verification failed");
            return;
        }
        aVarF.l(3093);
        cn.jiguang.commons.w.a.a("JSM", "s ok:  " + bArr.length);
        if (TextUtils.isEmpty(strD)) {
            return;
        }
        e.d(strD);
        cn.jiguang.commons.w.a.a("JSM", "c m: " + strD);
    }

    public boolean a(String str) {
        cn.jiguang.commons.A.a aVarF = cn.jiguang.commons.A.a.f();
        aVarF.l(3077);
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            cn.jiguang.commons.x.d dVarC = e.c(str, "HEAD");
            if (dVarC == null) {
                aVarF.l(3079);
                return false;
            }
            String strA = e.a(dVarC);
            cn.jiguang.commons.w.a.a("JSM", "m check: " + strA);
            if (TextUtils.isEmpty(strA)) {
                aVarF.l(3079);
                return false;
            }
            aVarF.l(3078);
            return true;
        } catch (Exception e) {
            aVarF.l(3080);
            cn.jiguang.commons.w.a.f("JSM", "pre-check f: " + e.getMessage());
        }
    }

    private boolean a(String str, long j, String str2) {
        try {
            String strA = a.a(this.a, str);
            File file = new File(strA);
            if (file.exists() && file.length() == j) {
                if (TextUtils.equals(m.a(strA), str2)) {
                    return true;
                }
                cn.jiguang.commons.w.a.c("JSM", "s verify f");
                return false;
            }
            cn.jiguang.commons.w.a.c("JSM", "s mismatch");
            return false;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("JSM", "s verify err: " + e.getMessage());
            return false;
        }
    }

    private boolean a(byte[] bArr) {
        return bArr != null && bArr.length >= 4 && bArr[0] == 127 && bArr[1] == 69 && bArr[2] == 76 && bArr[3] == 70;
    }
}
