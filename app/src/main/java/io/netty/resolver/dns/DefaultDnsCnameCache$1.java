package io.netty.resolver.dns;

import io.netty.util.AsciiString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultDnsCnameCache$1 extends Cache<String> {
    final /* synthetic */ DefaultDnsCnameCache this$0;

    public DefaultDnsCnameCache$1(DefaultDnsCnameCache defaultDnsCnameCache) {
        this.this$0 = defaultDnsCnameCache;
    }

    @Override // io.netty.resolver.dns.Cache
    public /* bridge */ /* synthetic */ boolean equals(String str, String str2) {
        return equals2(str, str2);
    }

    @Override // io.netty.resolver.dns.Cache
    public /* bridge */ /* synthetic */ boolean shouldReplaceAll(String str) {
        return shouldReplaceAll2(str);
    }

    /* JADX INFO: renamed from: shouldReplaceAll, reason: avoid collision after fix types in other method */
    public boolean shouldReplaceAll2(String str) {
        return true;
    }

    /* JADX INFO: renamed from: equals, reason: avoid collision after fix types in other method */
    public boolean equals2(String str, String str2) {
        return AsciiString.contentEqualsIgnoreCase(str, str2);
    }
}
