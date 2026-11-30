package io.netty.resolver.dns;

import io.netty.channel.EventLoop;
import io.netty.handler.codec.dns.DnsQuestion;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.dns.DnsRecordType;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Promise;
import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class DnsRecordResolveContext extends DnsResolveContext<DnsRecord> {
    public DnsRecordResolveContext(DnsNameResolver dnsNameResolver, Promise<?> promise, DnsQuestion dnsQuestion, DnsRecord[] dnsRecordArr, DnsServerAddressStream dnsServerAddressStream, int i) {
        this(dnsNameResolver, promise, dnsQuestion.name(), dnsQuestion.dnsClass(), new DnsRecordType[]{dnsQuestion.type()}, dnsRecordArr, dnsServerAddressStream, i);
    }

    @Override // io.netty.resolver.dns.DnsResolveContext
    public /* bridge */ /* synthetic */ void cache(String str, DnsRecord[] dnsRecordArr, DnsRecord dnsRecord, DnsRecord dnsRecord2) {
        cache2(str, dnsRecordArr, dnsRecord, dnsRecord2);
    }

    @Override // io.netty.resolver.dns.DnsResolveContext
    public DnsCnameCache cnameCache() {
        return NoopDnsCnameCache.INSTANCE;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.resolver.dns.DnsResolveContext
    public DnsRecord convertRecord(DnsRecord dnsRecord, String str, DnsRecord[] dnsRecordArr, EventLoop eventLoop) {
        return (DnsRecord) ReferenceCountUtil.retain(dnsRecord);
    }

    @Override // io.netty.resolver.dns.DnsResolveContext
    public /* bridge */ /* synthetic */ boolean isCompleteEarly(DnsRecord dnsRecord) {
        return isCompleteEarly2(dnsRecord);
    }

    @Override // io.netty.resolver.dns.DnsResolveContext
    public boolean isDuplicateAllowed() {
        return true;
    }

    @Override // io.netty.resolver.dns.DnsResolveContext
    public DnsResolveContext<DnsRecord> newResolverContext(DnsNameResolver dnsNameResolver, Promise<?> promise, String str, int i, DnsRecordType[] dnsRecordTypeArr, DnsRecord[] dnsRecordArr, DnsServerAddressStream dnsServerAddressStream, int i2) {
        return new DnsRecordResolveContext(dnsNameResolver, promise, str, i, dnsRecordTypeArr, dnsRecordArr, dnsServerAddressStream, i2);
    }

    @Override // io.netty.resolver.dns.DnsResolveContext
    public void cache(String str, DnsRecord[] dnsRecordArr, UnknownHostException unknownHostException) {
    }

    /* JADX INFO: renamed from: cache, reason: avoid collision after fix types in other method */
    public void cache2(String str, DnsRecord[] dnsRecordArr, DnsRecord dnsRecord, DnsRecord dnsRecord2) {
    }

    @Override // io.netty.resolver.dns.DnsResolveContext
    public /* bridge */ /* synthetic */ DnsRecord convertRecord(DnsRecord dnsRecord, String str, DnsRecord[] dnsRecordArr, EventLoop eventLoop) {
        return convertRecord(dnsRecord, str, dnsRecordArr, eventLoop);
    }

    /* JADX INFO: renamed from: isCompleteEarly, reason: avoid collision after fix types in other method */
    public boolean isCompleteEarly2(DnsRecord dnsRecord) {
        return false;
    }

    private DnsRecordResolveContext(DnsNameResolver dnsNameResolver, Promise<?> promise, String str, int i, DnsRecordType[] dnsRecordTypeArr, DnsRecord[] dnsRecordArr, DnsServerAddressStream dnsServerAddressStream, int i2) {
        super(dnsNameResolver, promise, str, i, dnsRecordTypeArr, dnsRecordArr, dnsServerAddressStream, i2);
    }

    @Override // io.netty.resolver.dns.DnsResolveContext
    public List<DnsRecord> filterResults(List<DnsRecord> list) {
        return list;
    }
}
