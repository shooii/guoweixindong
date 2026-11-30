package cn.jiguang.av;

import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class t$1 extends ThreadLocal<Map<String, Cipher>> {
    public Map<String, Cipher> a() {
        return new HashMap();
    }

    @Override // java.lang.ThreadLocal
    public /* synthetic */ Map<String, Cipher> initialValue() {
        return a();
    }
}
