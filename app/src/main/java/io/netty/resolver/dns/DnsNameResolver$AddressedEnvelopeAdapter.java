package io.netty.resolver.dns;

import io.netty.channel.AddressedEnvelope;
import io.netty.handler.codec.dns.DnsResponse;
import io.netty.util.ReferenceCounted;
import java.net.InetSocketAddress;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DnsNameResolver$AddressedEnvelopeAdapter implements AddressedEnvelope<DnsResponse, InetSocketAddress> {
    private final InetSocketAddress recipient;
    private final DnsResponse response;
    private final InetSocketAddress sender;

    public DnsNameResolver$AddressedEnvelopeAdapter(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, DnsResponse dnsResponse) {
        this.sender = inetSocketAddress;
        this.recipient = inetSocketAddress2;
        this.response = dnsResponse;
    }

    /* JADX INFO: renamed from: content, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m108content() {
        return content();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddressedEnvelope)) {
            return false;
        }
        AddressedEnvelope addressedEnvelope = (AddressedEnvelope) obj;
        if (sender() == null) {
            if (addressedEnvelope.sender() != null) {
                return false;
            }
        } else if (!sender().equals(addressedEnvelope.sender())) {
            return false;
        }
        if (recipient() == null) {
            if (addressedEnvelope.recipient() != null) {
                return false;
            }
        } else if (!recipient().equals(addressedEnvelope.recipient())) {
            return false;
        }
        return this.response.equals(obj);
    }

    public int hashCode() {
        int iHashCode = this.response.hashCode();
        if (sender() != null) {
            iHashCode = (iHashCode * 31) + sender().hashCode();
        }
        return recipient() != null ? (iHashCode * 31) + recipient().hashCode() : iHashCode;
    }

    /* JADX INFO: renamed from: recipient, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ SocketAddress m109recipient() {
        return recipient();
    }

    public int refCnt() {
        return this.response.refCnt();
    }

    public boolean release() {
        return this.response.release();
    }

    public AddressedEnvelope<DnsResponse, InetSocketAddress> retain() {
        this.response.retain();
        return this;
    }

    /* JADX INFO: renamed from: sender, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ SocketAddress m112sender() {
        return sender();
    }

    public AddressedEnvelope<DnsResponse, InetSocketAddress> touch() {
        this.response.touch();
        return this;
    }

    public DnsResponse content() {
        return this.response;
    }

    public InetSocketAddress recipient() {
        return this.recipient;
    }

    public InetSocketAddress sender() {
        return this.sender;
    }

    /* JADX INFO: renamed from: retain, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m111retain(int i) {
        return retain(i);
    }

    /* JADX INFO: renamed from: touch, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m114touch(Object obj) {
        return touch(obj);
    }

    public boolean release(int i) {
        return this.response.release(i);
    }

    /* JADX INFO: renamed from: retain, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m110retain() {
        return retain();
    }

    /* JADX INFO: renamed from: touch, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m113touch() {
        return touch();
    }

    public AddressedEnvelope<DnsResponse, InetSocketAddress> retain(int i) {
        this.response.retain(i);
        return this;
    }

    public AddressedEnvelope<DnsResponse, InetSocketAddress> touch(Object obj) {
        this.response.touch(obj);
        return this;
    }
}
