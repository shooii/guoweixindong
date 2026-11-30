package io.netty.channel.kqueue;

import io.netty.channel.unix.DomainSocketReadMode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public /* synthetic */ class KQueueDomainSocketChannel$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$channel$unix$DomainSocketReadMode;

    static {
        int[] iArr = new int[DomainSocketReadMode.values().length];
        $SwitchMap$io$netty$channel$unix$DomainSocketReadMode = iArr;
        try {
            iArr[DomainSocketReadMode.BYTES.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$channel$unix$DomainSocketReadMode[DomainSocketReadMode.FILE_DESCRIPTORS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
