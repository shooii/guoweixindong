package io.netty.resolver.dns;

import io.netty.channel.EventLoop;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface DnsCnameCache {
    void cache(String str, String str2, long j, EventLoop eventLoop);

    void clear();

    boolean clear(String str);

    String get(String str);
}
