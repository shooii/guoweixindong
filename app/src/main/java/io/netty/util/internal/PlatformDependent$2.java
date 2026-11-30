package io.netty.util.internal;

import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class PlatformDependent$2 implements PlatformDependent$ThreadLocalRandomProvider {
    @Override // io.netty.util.internal.PlatformDependent$ThreadLocalRandomProvider
    public Random current() {
        return java.util.concurrent.ThreadLocalRandom.current();
    }
}
