package io.netty.util.concurrent;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ImmediateEventExecutor$1 extends FastThreadLocal<Queue<Runnable>> {
    @Override // io.netty.util.concurrent.FastThreadLocal
    /* JADX INFO: renamed from: initialValue, reason: avoid collision after fix types in other method */
    public Queue<Runnable> initialValue2() throws Exception {
        return new ArrayDeque();
    }

    @Override // io.netty.util.concurrent.FastThreadLocal
    public /* bridge */ /* synthetic */ Queue<Runnable> initialValue() throws Exception {
        return initialValue2();
    }
}
