package io.netty.channel.oio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.ClosedChannelException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class OioByteStreamChannel$2 extends OutputStream {
    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        throw new ClosedChannelException();
    }
}
