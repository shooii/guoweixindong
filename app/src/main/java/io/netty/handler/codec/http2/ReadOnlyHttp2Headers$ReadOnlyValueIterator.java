package io.netty.handler.codec.http2;

import defpackage.gv;
import io.netty.util.AsciiString;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ReadOnlyHttp2Headers$ReadOnlyValueIterator implements Iterator<CharSequence> {
    private AsciiString[] current;
    private int i;
    private final CharSequence name;
    private final int nameHash;
    private AsciiString next;
    final /* synthetic */ ReadOnlyHttp2Headers this$0;

    public ReadOnlyHttp2Headers$ReadOnlyValueIterator(ReadOnlyHttp2Headers readOnlyHttp2Headers, CharSequence charSequence) {
        this.this$0 = readOnlyHttp2Headers;
        this.current = ReadOnlyHttp2Headers.access$100(readOnlyHttp2Headers).length != 0 ? ReadOnlyHttp2Headers.access$100(readOnlyHttp2Headers) : ReadOnlyHttp2Headers.access$200(readOnlyHttp2Headers);
        this.nameHash = AsciiString.hashCode(charSequence);
        this.name = charSequence;
        calculateNext();
    }

    private void calculateNext() {
        while (true) {
            int i = this.i;
            AsciiString[] asciiStringArr = this.current;
            if (i >= asciiStringArr.length) {
                if (asciiStringArr != ReadOnlyHttp2Headers.access$100(this.this$0)) {
                    this.next = null;
                    return;
                }
                this.i = 0;
                this.current = ReadOnlyHttp2Headers.access$200(this.this$0);
                calculateNext();
                return;
            }
            AsciiString asciiString = asciiStringArr[i];
            if (asciiString.hashCode() == this.nameHash && asciiString.contentEqualsIgnoreCase(this.name)) {
                int i2 = this.i;
                int i3 = i2 + 1;
                AsciiString[] asciiStringArr2 = this.current;
                if (i3 < asciiStringArr2.length) {
                    this.next = asciiStringArr2[i2 + 1];
                    this.i = i2 + 2;
                    return;
                }
                return;
            }
            this.i += 2;
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.next != null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public CharSequence next() {
        if (!hasNext()) {
            gv.a();
            return null;
        }
        AsciiString asciiString = this.next;
        calculateNext();
        return asciiString;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("read only");
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ CharSequence next() {
        return next();
    }
}
