package io.netty.handler.codec.http;

import defpackage.gv;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ReadOnlyHttpHeaders$ReadOnlyStringIterator implements Map$Entry<String, String>, Iterator<Map$Entry<String, String>> {
    private String key;
    private int nextNameIndex;
    final /* synthetic */ ReadOnlyHttpHeaders this$0;
    private String value;

    private ReadOnlyHttpHeaders$ReadOnlyStringIterator(ReadOnlyHttpHeaders readOnlyHttpHeaders) {
        this.this$0 = readOnlyHttpHeaders;
    }

    @Override // java.util.Map$Entry
    public /* bridge */ /* synthetic */ String getKey() {
        return getKey2();
    }

    @Override // java.util.Map$Entry
    public /* bridge */ /* synthetic */ String getValue() {
        return getValue2();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.nextNameIndex != ReadOnlyHttpHeaders.access$200(this.this$0).length;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: next, reason: avoid collision after fix types in other method */
    public Map$Entry<String, String> next2() {
        if (!hasNext()) {
            gv.a();
            return null;
        }
        this.key = ReadOnlyHttpHeaders.access$200(this.this$0)[this.nextNameIndex].toString();
        this.value = ReadOnlyHttpHeaders.access$200(this.this$0)[this.nextNameIndex + 1].toString();
        this.nextNameIndex += 2;
        return this;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: setValue, reason: avoid collision after fix types in other method */
    public String setValue2(String str) {
        throw new UnsupportedOperationException("read only");
    }

    public String toString() {
        return this.key + '=' + this.value;
    }

    @Override // java.util.Map$Entry
    /* JADX INFO: renamed from: getKey, reason: avoid collision after fix types in other method */
    public String getKey2() {
        return this.key;
    }

    @Override // java.util.Map$Entry
    /* JADX INFO: renamed from: getValue, reason: avoid collision after fix types in other method */
    public String getValue2() {
        return this.value;
    }

    public /* synthetic */ ReadOnlyHttpHeaders$ReadOnlyStringIterator(ReadOnlyHttpHeaders readOnlyHttpHeaders, ReadOnlyHttpHeaders$1 readOnlyHttpHeaders$1) {
        this(readOnlyHttpHeaders);
    }

    @Override // java.util.Map$Entry
    public /* bridge */ /* synthetic */ String setValue(String str) {
        return setValue2(str);
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Map$Entry<String, String> next() {
        return next2();
    }
}
