package io.netty.handler.codec.dns;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultDnsRawRecord extends AbstractDnsRecord implements DnsRawRecord {
    private final ByteBuf content;

    public DefaultDnsRawRecord(String str, DnsRecordType dnsRecordType, int i, long j, ByteBuf byteBuf) {
        super(str, dnsRecordType, i, j);
        this.content = (ByteBuf) ObjectUtil.checkNotNull(byteBuf, "content");
    }

    public ByteBuf content() {
        return this.content;
    }

    @Override // io.netty.handler.codec.dns.DnsRawRecord
    /* JADX INFO: renamed from: copy, reason: collision with other method in class */
    public DnsRawRecord mo30copy() {
        return mo32replace(content().copy());
    }

    @Override // io.netty.handler.codec.dns.DnsRawRecord
    /* JADX INFO: renamed from: duplicate, reason: collision with other method in class */
    public DnsRawRecord mo31duplicate() {
        return mo32replace(content().duplicate());
    }

    public int refCnt() {
        return content().refCnt();
    }

    public boolean release() {
        return content().release();
    }

    @Override // io.netty.handler.codec.dns.DnsRawRecord
    /* JADX INFO: renamed from: replace, reason: collision with other method in class */
    public DnsRawRecord mo32replace(ByteBuf byteBuf) {
        return new DefaultDnsRawRecord(name(), type(), dnsClass(), timeToLive(), byteBuf);
    }

    @Override // io.netty.handler.codec.dns.DnsRawRecord
    /* JADX INFO: renamed from: retain, reason: collision with other method in class */
    public DnsRawRecord mo33retain() {
        content().retain();
        return this;
    }

    @Override // io.netty.handler.codec.dns.DnsRawRecord
    /* JADX INFO: renamed from: retainedDuplicate, reason: collision with other method in class */
    public DnsRawRecord mo37retainedDuplicate() {
        return mo32replace(content().retainedDuplicate());
    }

    @Override // io.netty.handler.codec.dns.AbstractDnsRecord
    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append(StringUtil.simpleClassName(this));
        sb.append('(');
        DnsRecordType dnsRecordTypeType = type();
        if (dnsRecordTypeType != DnsRecordType.OPT) {
            sb.append(name().isEmpty() ? "<root>" : name());
            sb.append(' ');
            sb.append(timeToLive());
            sb.append(' ');
            StringBuilder sbAppendRecordClass = DnsMessageUtil.appendRecordClass(sb, dnsClass());
            sbAppendRecordClass.append(' ');
            sbAppendRecordClass.append(dnsRecordTypeType.name());
        } else {
            sb.append("OPT flags:");
            sb.append(timeToLive());
            sb.append(" udp:");
            sb.append(dnsClass());
        }
        sb.append(' ');
        sb.append(content().readableBytes());
        sb.append("B)");
        return sb.toString();
    }

    @Override // io.netty.handler.codec.dns.DnsRawRecord
    /* JADX INFO: renamed from: touch, reason: collision with other method in class */
    public DnsRawRecord mo38touch() {
        content().touch();
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retain(int i) {
        return mo34retain(i);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder touch(Object obj) {
        return mo39touch(obj);
    }

    public boolean release(int i) {
        return content().release(i);
    }

    /* JADX INFO: renamed from: retain, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m35retain() {
        return mo33retain();
    }

    /* JADX INFO: renamed from: touch, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m40touch() {
        return mo38touch();
    }

    /* JADX INFO: renamed from: retain, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m36retain(int i) {
        return mo34retain(i);
    }

    /* JADX INFO: renamed from: touch, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m41touch(Object obj) {
        return mo39touch(obj);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retain() {
        return mo33retain();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder touch() {
        return mo38touch();
    }

    @Override // io.netty.handler.codec.dns.DnsRawRecord
    /* JADX INFO: renamed from: retain, reason: collision with other method in class */
    public DnsRawRecord mo34retain(int i) {
        content().retain(i);
        return this;
    }

    @Override // io.netty.handler.codec.dns.DnsRawRecord
    /* JADX INFO: renamed from: touch, reason: collision with other method in class */
    public DnsRawRecord mo39touch(Object obj) {
        content().touch(obj);
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBufHolder copy() {
        return mo30copy();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder duplicate() {
        return mo31duplicate();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retainedDuplicate() {
        return mo37retainedDuplicate();
    }

    public DefaultDnsRawRecord(String str, DnsRecordType dnsRecordType, long j, ByteBuf byteBuf) {
        this(str, dnsRecordType, 1, j, byteBuf);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder replace(ByteBuf byteBuf) {
        return mo32replace(byteBuf);
    }
}
