package io.netty.handler.ssl;

import io.netty.util.ReferenceCounted;
import java.security.cert.X509Certificate;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
interface OpenSslKeyMaterial extends ReferenceCounted {
    X509Certificate[] certificateChain();

    long certificateChainAddress();

    long privateKeyAddress();

    @Override // io.netty.util.ReferenceCounted
    boolean release();

    @Override // io.netty.util.ReferenceCounted
    boolean release(int i);

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    OpenSslKeyMaterial retain();

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    OpenSslKeyMaterial retain(int i);

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    OpenSslKeyMaterial touch();

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    OpenSslKeyMaterial touch(Object obj);
}
