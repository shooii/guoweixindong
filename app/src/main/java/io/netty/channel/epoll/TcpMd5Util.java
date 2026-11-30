package io.netty.channel.epoll;

import defpackage.tw4;
import io.netty.util.internal.ObjectUtil;
import java.io.IOException;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final class TcpMd5Util {
    private TcpMd5Util() {
    }

    public static Collection<InetAddress> newTcpMd5Sigs(AbstractEpollChannel abstractEpollChannel, Collection<InetAddress> collection, Map<InetAddress, byte[]> map) throws IOException {
        ObjectUtil.checkNotNull(abstractEpollChannel, "channel");
        ObjectUtil.checkNotNull(collection, "current");
        ObjectUtil.checkNotNull(map, "newKeys");
        for (Map$Entry<InetAddress, byte[]> map$Entry : map.entrySet()) {
            byte[] value = map$Entry.getValue();
            ObjectUtil.checkNotNullWithIAE(map$Entry.getKey(), "e.getKey");
            ObjectUtil.checkNonEmpty(value, map$Entry.getKey().toString());
            int length = value.length;
            int i = Native.TCP_MD5SIG_MAXKEYLEN;
            if (length > i) {
                tw4.a("newKeys[", map$Entry.getKey(), "] has a key with invalid length; should not exceed the maximum length (", i, 41);
                return null;
            }
        }
        for (InetAddress inetAddress : collection) {
            if (!map.containsKey(inetAddress)) {
                abstractEpollChannel.socket.setTcpMd5Sig(inetAddress, null);
            }
        }
        if (map.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map$Entry<InetAddress, byte[]> map$Entry2 : map.entrySet()) {
            abstractEpollChannel.socket.setTcpMd5Sig(map$Entry2.getKey(), map$Entry2.getValue());
            arrayList.add(map$Entry2.getKey());
        }
        return arrayList;
    }
}
