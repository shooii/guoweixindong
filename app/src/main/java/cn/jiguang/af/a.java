package cn.jiguang.af;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import cn.jiguang.ab.c$a;
import cn.jiguang.av.s;
import cn.jiguang.av.t;
import cn.jiguang.w.f;
import com.amap.api.services.core.AMapException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    public static Pair<c, ByteBuffer> a(Context context, byte[] bArr, String str) {
        String str2;
        int i;
        ByteBuffer byteBufferWrap;
        if (bArr.length < 20) {
            str2 = "Error: received body-length short than common head-length, return null";
            f.j("JCommands", "Error: received body-length short than common head-length, return null");
            i = 1300;
        } else {
            byte[] bArr2 = new byte[20];
            System.arraycopy(bArr, 0, bArr2, 0, 20);
            c cVar = new c(false, bArr2);
            f.c("JCommands", "parsed head - " + cVar.toString());
            int i2 = cVar.a - 20;
            if (i2 >= 0) {
                f.a("JCommands", "body size:" + i2);
                if (TextUtils.isEmpty(str)) {
                    str = b.a(context);
                }
                byte[] bArr3 = new byte[i2];
                System.arraycopy(bArr, 20, bArr3, 0, i2);
                if (TextUtils.isEmpty(str)) {
                    System.arraycopy(bArr, 20, bArr3, 0, i2);
                    byteBufferWrap = ByteBuffer.wrap(bArr3);
                } else {
                    try {
                        byteBufferWrap = ByteBuffer.wrap(cVar.d == 2 ? new s().b(bArr3, str) : t.a(bArr3, str, str.substring(0, 16), false));
                    } catch (Exception e) {
                        f.c("JCommands", "decryptBytes error:" + e.getMessage());
                        str2 = "decryptBytes error:" + e.getMessage();
                        i = 1302;
                    }
                }
                return new Pair<>(cVar, byteBufferWrap);
            }
            str2 = "Error: totalBytes length error with no encrypted, return null";
            f.j("JCommands", "Error: totalBytes length error with no encrypted, return null");
            i = 1301;
        }
        c$a.a(context, i, str2);
        return null;
    }

    public static boolean a(cn.jiguang.ag.a aVar, Context context, byte[] bArr) {
        try {
            Pair<c, ByteBuffer> pairA = a(context, bArr, "");
            if (pairA == null) {
                c$a.a(context, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, " recv failed parse Inner Response");
                cn.jiguang.al.c.a().a(aVar.h + ":" + aVar.i, "unknown_conn", bArr.length);
                return false;
            }
            cn.jiguang.al.c.a().a(aVar.h + ":" + aVar.i, "conn", bArr.length);
            cn.jiguang.d.a.f(context);
            long j = ((c) pairA.first).g;
            f.c("JCommands", "first:" + pairA.first);
            cn.jiguang.ad.b.a().a(context, (c) pairA.first, (ByteBuffer) pairA.second);
            return true;
        } catch (Throwable th) {
            f.j("JCommands", "dispatchMessage error:" + th.getMessage());
            return false;
        }
    }
}
