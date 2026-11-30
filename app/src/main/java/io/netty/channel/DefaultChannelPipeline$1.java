package io.netty.channel;

import io.netty.util.concurrent.FastThreadLocal;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DefaultChannelPipeline$1 extends FastThreadLocal<Map<Class<?>, String>> {
    /* JADX INFO: renamed from: initialValue, reason: collision with other method in class */
    public Map<Class<?>, String> m120initialValue() {
        return new WeakHashMap();
    }

    public /* bridge */ /* synthetic */ Object initialValue() throws Exception {
        return m120initialValue();
    }
}
