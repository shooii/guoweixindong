package cn.jiguang.av;

import java.security.MessageDigest;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class v$1 extends ThreadLocal<MessageDigest> {
    public MessageDigest a() {
        try {
            return MessageDigest.getInstance(t.a);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // java.lang.ThreadLocal
    public /* synthetic */ MessageDigest initialValue() {
        return a();
    }
}
