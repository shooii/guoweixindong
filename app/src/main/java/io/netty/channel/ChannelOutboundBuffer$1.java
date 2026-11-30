package io.netty.channel;

import com.iflytek.sparkchain.utils.Encrypter;
import io.netty.util.concurrent.FastThreadLocal;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ChannelOutboundBuffer$1 extends FastThreadLocal<ByteBuffer[]> {
    public /* bridge */ /* synthetic */ Object initialValue() throws Exception {
        return m101initialValue();
    }

    /* JADX INFO: renamed from: initialValue, reason: collision with other method in class */
    public ByteBuffer[] m101initialValue() throws Exception {
        return new ByteBuffer[Encrypter.BUFFER_SIZE];
    }
}
