package cn.jiguang.commons.p003e;

import android.os.Bundle;
import cn.jiguang.commons.w.a;
import java.nio.ByteBuffer;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class l {
    private static long a;

    public static JSONObject a(Bundle bundle) {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bundle.getByteArray("RESPONSE_BODY"));
            a = byteBufferWrap.getLong();
            byte[] bArr = new byte[byteBufferWrap.getShort()];
            byteBufferWrap.get(bArr);
            String str = new String(bArr, "UTF-8");
            a.a("JCmdUtils", "parseBundle2Json content: ".concat(str));
            return new JSONObject(str);
        } catch (Exception e) {
            a.f("JCmdUtils", "parseBundle2Json exception:" + e.getMessage());
            return null;
        }
    }
}
