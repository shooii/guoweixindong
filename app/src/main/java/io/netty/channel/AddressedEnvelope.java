package io.netty.channel;

import io.netty.util.ReferenceCounted;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface AddressedEnvelope<M, A extends SocketAddress> extends ReferenceCounted {
    M content();

    A recipient();

    AddressedEnvelope<M, A> retain();

    AddressedEnvelope<M, A> retain(int i);

    A sender();

    AddressedEnvelope<M, A> touch();

    AddressedEnvelope<M, A> touch(Object obj);
}
