package io.netty.handler.codec.http2;

import defpackage.gv;
import io.netty.util.AsciiString;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ReadOnlyHttp2Headers$ReadOnlyIterator implements Map$Entry<CharSequence, CharSequence>, Iterator<Map$Entry<CharSequence, CharSequence>> {
    private AsciiString[] current;
    private int i;
    private AsciiString key;
    final /* synthetic */ ReadOnlyHttp2Headers this$0;
    private AsciiString value;

    private ReadOnlyHttp2Headers$ReadOnlyIterator(ReadOnlyHttp2Headers readOnlyHttp2Headers) {
        this.this$0 = readOnlyHttp2Headers;
        this.current = ReadOnlyHttp2Headers.access$100(readOnlyHttp2Headers).length != 0 ? ReadOnlyHttp2Headers.access$100(readOnlyHttp2Headers) : ReadOnlyHttp2Headers.access$200(readOnlyHttp2Headers);
    }

    @Override // java.util.Map$Entry
    public /* bridge */ /* synthetic */ CharSequence getKey() {
        return getKey();
    }

    @Override // java.util.Map$Entry
    public /* bridge */ /* synthetic */ CharSequence getValue() {
        return getValue();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.i != this.current.length;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: next, reason: avoid collision after fix types in other method */
    public Map$Entry<CharSequence, CharSequence> next2() {
        if (!hasNext()) {
            gv.a();
            return null;
        }
        AsciiString[] asciiStringArr = this.current;
        int i = this.i;
        this.key = asciiStringArr[i];
        this.value = asciiStringArr[i + 1];
        int i2 = i + 2;
        this.i = i2;
        if (i2 == asciiStringArr.length && asciiStringArr == ReadOnlyHttp2Headers.access$100(this.this$0)) {
            this.current = ReadOnlyHttp2Headers.access$200(this.this$0);
            this.i = 0;
        }
        return this;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: setValue, reason: avoid collision after fix types in other method */
    public CharSequence setValue2(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    public String toString() {
        return this.key.toString() + '=' + this.value.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Map$Entry
    public CharSequence getKey() {
        return this.key;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Map$Entry
    public CharSequence getValue() {
        return this.value;
    }

    @Override // java.util.Map$Entry
    public /* bridge */ /* synthetic */ CharSequence setValue(CharSequence charSequence) {
        return setValue2(charSequence);
    }

    public /* synthetic */ ReadOnlyHttp2Headers$ReadOnlyIterator(ReadOnlyHttp2Headers readOnlyHttp2Headers, ReadOnlyHttp2Headers$1 readOnlyHttp2Headers$1) {
        this(readOnlyHttp2Headers);
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Map$Entry<CharSequence, CharSequence> next() {
        return next2();
    }
}
