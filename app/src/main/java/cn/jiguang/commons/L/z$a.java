package cn.jiguang.commons.L;

import java.lang.ref.WeakReference;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class z$a extends ThreadLocal {
    public WeakReference a() {
        try {
            return new WeakReference(new z$b(Cipher.getInstance(cn.jiguang.commons.p000a.d.k)));
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("SECURE", "failed to init thread local cipher: " + e.getMessage());
            return new WeakReference(null);
        }
    }

    @Override // java.lang.ThreadLocal
    public /* synthetic */ Object initialValue() {
        return a();
    }
}
