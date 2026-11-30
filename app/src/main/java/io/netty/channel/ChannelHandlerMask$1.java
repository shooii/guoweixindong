package io.netty.channel;

import io.netty.util.concurrent.FastThreadLocal;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ChannelHandlerMask$1 extends FastThreadLocal<Map<Class<? extends ChannelHandler>, Integer>> {
    /* JADX INFO: renamed from: initialValue, reason: collision with other method in class */
    public Map<Class<? extends ChannelHandler>, Integer> m99initialValue() {
        return new WeakHashMap(32);
    }

    public /* bridge */ /* synthetic */ Object initialValue() throws Exception {
        return m99initialValue();
    }
}
