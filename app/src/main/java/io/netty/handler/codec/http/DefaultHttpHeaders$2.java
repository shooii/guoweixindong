package io.netty.handler.codec.http;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttpHeaders$2 implements Iterator<String> {
    final /* synthetic */ DefaultHttpHeaders this$0;
    final /* synthetic */ Iterator val$itr;

    public DefaultHttpHeaders$2(DefaultHttpHeaders defaultHttpHeaders, Iterator it) {
        this.this$0 = defaultHttpHeaders;
        this.val$itr = it;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.val$itr.hasNext();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: next, reason: avoid collision after fix types in other method */
    public String next2() {
        return ((CharSequence) this.val$itr.next()).toString();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.val$itr.remove();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ String next() {
        return next2();
    }
}
