package io.netty.handler.codec;

import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HeadersUtils$StringEntryIterator implements Iterator<Map$Entry<String, String>> {
    private final Iterator<Map$Entry<CharSequence, CharSequence>> iter;

    public HeadersUtils$StringEntryIterator(Iterator<Map$Entry<CharSequence, CharSequence>> it) {
        this.iter = it;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iter.hasNext();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: next, reason: avoid collision after fix types in other method */
    public Map$Entry<String, String> next2() {
        return new HeadersUtils$StringEntry(this.iter.next());
    }

    @Override // java.util.Iterator
    public void remove() {
        this.iter.remove();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Map$Entry<String, String> next() {
        return next2();
    }
}
