package cn.jiguang.commons.x;

import java.lang.ref.WeakReference;
import java.security.SecureRandom;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$a extends ThreadLocal {
    public WeakReference a() {
        return new WeakReference(new SecureRandom());
    }

    @Override // java.lang.ThreadLocal
    public /* synthetic */ Object initialValue() {
        return a();
    }
}
