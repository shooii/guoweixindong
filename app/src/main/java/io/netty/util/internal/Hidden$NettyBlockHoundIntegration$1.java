package io.netty.util.internal;

import java.util.function.Function;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Hidden$NettyBlockHoundIntegration$1 implements Function<Predicate<Thread>, Predicate<Thread>> {
    final /* synthetic */ Hidden$NettyBlockHoundIntegration this$0;

    public Hidden$NettyBlockHoundIntegration$1(Hidden$NettyBlockHoundIntegration hidden$NettyBlockHoundIntegration) {
        this.this$0 = hidden$NettyBlockHoundIntegration;
    }

    @Override // java.util.function.Function
    public /* bridge */ /* synthetic */ Predicate<Thread> apply(Predicate<Thread> predicate) {
        return apply2(predicate);
    }

    /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method */
    public Predicate<Thread> apply2(Predicate<Thread> predicate) {
        return new Hidden$NettyBlockHoundIntegration$1$1(this, predicate);
    }
}
