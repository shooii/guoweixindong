package cn.jiguang.x;

import cn.jiguang.w.f;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$1 extends ThreadLocal<Cipher> {
    public Cipher a() {
        try {
            return Cipher.getInstance(a.b);
        } catch (Exception e) {
            f.i("CryptoUtils", "Failed to create Cipher: " + e.getMessage());
            return null;
        }
    }

    @Override // java.lang.ThreadLocal
    public /* synthetic */ Cipher initialValue() {
        return a();
    }
}
