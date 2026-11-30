package io.netty.util.internal;

import io.netty.util.concurrent.FastThreadLocalThread;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Hidden$NettyBlockHoundIntegration$1$1 implements Predicate<Thread> {
    final /* synthetic */ Hidden$NettyBlockHoundIntegration$1 this$1;
    final /* synthetic */ Predicate val$p;

    public Hidden$NettyBlockHoundIntegration$1$1(Hidden$NettyBlockHoundIntegration$1 hidden$NettyBlockHoundIntegration$1, Predicate predicate) {
        this.this$1 = hidden$NettyBlockHoundIntegration$1;
        this.val$p = predicate;
    }

    /* JADX INFO: renamed from: test, reason: avoid collision after fix types in other method */
    public boolean test2(Thread thread) {
        if (this.val$p.test(thread)) {
            return true;
        }
        return (thread instanceof FastThreadLocalThread) && !((FastThreadLocalThread) thread).permitBlockingCalls();
    }

    @Override // java.util.function.Predicate
    public /* bridge */ /* synthetic */ boolean test(Thread thread) {
        return test2(thread);
    }
}
