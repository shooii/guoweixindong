package io.netty.handler.codec.http;

import defpackage.gv;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ReadOnlyHttpHeaders$ReadOnlyIterator implements Map$Entry<CharSequence, CharSequence>, Iterator<Map$Entry<CharSequence, CharSequence>> {
    private CharSequence key;
    private int nextNameIndex;
    final /* synthetic */ ReadOnlyHttpHeaders this$0;
    private CharSequence value;

    private ReadOnlyHttpHeaders$ReadOnlyIterator(ReadOnlyHttpHeaders readOnlyHttpHeaders) {
        this.this$0 = readOnlyHttpHeaders;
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
        return this.nextNameIndex != ReadOnlyHttpHeaders.access$200(this.this$0).length;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: next, reason: avoid collision after fix types in other method */
    public Map$Entry<CharSequence, CharSequence> next2() {
        if (!hasNext()) {
            gv.a();
            return null;
        }
        this.key = ReadOnlyHttpHeaders.access$200(this.this$0)[this.nextNameIndex];
        CharSequence[] charSequenceArrAccess$200 = ReadOnlyHttpHeaders.access$200(this.this$0);
        int i = this.nextNameIndex;
        this.value = charSequenceArrAccess$200[i + 1];
        this.nextNameIndex = i + 2;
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

    public /* synthetic */ ReadOnlyHttpHeaders$ReadOnlyIterator(ReadOnlyHttpHeaders readOnlyHttpHeaders, ReadOnlyHttpHeaders$1 readOnlyHttpHeaders$1) {
        this(readOnlyHttpHeaders);
    }

    @Override // java.util.Map$Entry
    public /* bridge */ /* synthetic */ CharSequence setValue(CharSequence charSequence) {
        return setValue2(charSequence);
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Map$Entry<CharSequence, CharSequence> next() {
        return next2();
    }
}
