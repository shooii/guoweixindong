package io.netty.channel.nio;

import java.nio.channels.Selector;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class NioEventLoop$SelectorTuple {
    final Selector selector;
    final Selector unwrappedSelector;

    public NioEventLoop$SelectorTuple(Selector selector) {
        this.unwrappedSelector = selector;
        this.selector = selector;
    }

    public NioEventLoop$SelectorTuple(Selector selector, Selector selector2) {
        this.unwrappedSelector = selector;
        this.selector = selector2;
    }
}
