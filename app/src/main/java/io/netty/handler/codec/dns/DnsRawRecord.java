package io.netty.handler.codec.dns;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface DnsRawRecord extends DnsRecord, ByteBufHolder {
    /* JADX INFO: renamed from: copy */
    DnsRawRecord mo30copy();

    /* JADX INFO: renamed from: duplicate */
    DnsRawRecord mo31duplicate();

    /* JADX INFO: renamed from: replace */
    DnsRawRecord mo32replace(ByteBuf byteBuf);

    /* JADX INFO: renamed from: retain */
    DnsRawRecord mo33retain();

    /* JADX INFO: renamed from: retain */
    DnsRawRecord mo34retain(int i);

    /* JADX INFO: renamed from: retainedDuplicate */
    DnsRawRecord mo37retainedDuplicate();

    /* JADX INFO: renamed from: touch */
    DnsRawRecord mo38touch();

    /* JADX INFO: renamed from: touch */
    DnsRawRecord mo39touch(Object obj);
}
