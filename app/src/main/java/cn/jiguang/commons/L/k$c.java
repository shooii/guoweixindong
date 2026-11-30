package cn.jiguang.commons.L;

import java.lang.ref.WeakReference;
import java.security.MessageDigest;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class k$c extends ThreadLocal {
    public WeakReference a() {
        try {
            return new WeakReference(MessageDigest.getInstance(cn.jiguang.commons.p000a.d.i));
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("DigestUtils", "failed to init sha256 digest: " + e.getMessage());
            return new WeakReference(null);
        }
    }

    @Override // java.lang.ThreadLocal
    public /* synthetic */ Object initialValue() {
        return a();
    }
}
