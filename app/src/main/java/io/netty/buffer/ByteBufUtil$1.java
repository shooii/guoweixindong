package io.netty.buffer;

import com.iflytek.sparkchain.utils.Encrypter;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.PlatformDependent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ByteBufUtil$1 extends FastThreadLocal<byte[]> {
    /* JADX INFO: renamed from: initialValue, reason: collision with other method in class */
    public byte[] m73initialValue() throws Exception {
        return PlatformDependent.allocateUninitializedArray(Encrypter.BUFFER_SIZE);
    }

    public /* bridge */ /* synthetic */ Object initialValue() throws Exception {
        return m73initialValue();
    }
}
