package io.netty.channel;

import io.netty.util.Constant;
import io.netty.util.ConstantPool;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ChannelOption$1 extends ConstantPool<ChannelOption<Object>> {
    public ChannelOption<Object> newConstant(int i, String str) {
        return new ChannelOption<>(i, str, null);
    }

    /* JADX INFO: renamed from: newConstant, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Constant m100newConstant(int i, String str) {
        return newConstant(i, str);
    }
}
