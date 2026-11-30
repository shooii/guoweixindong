package io.netty.handler.codec.http;

import defpackage.gv;
import io.netty.util.AsciiString;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ReadOnlyHttpHeaders$ReadOnlyStringValueIterator implements Iterator<String> {
    private final CharSequence name;
    private final int nameHash;
    private int nextNameIndex = findNextValue();
    final /* synthetic */ ReadOnlyHttpHeaders this$0;

    public ReadOnlyHttpHeaders$ReadOnlyStringValueIterator(ReadOnlyHttpHeaders readOnlyHttpHeaders, CharSequence charSequence) {
        this.this$0 = readOnlyHttpHeaders;
        this.name = charSequence;
        this.nameHash = AsciiString.hashCode(charSequence);
    }

    private int findNextValue() {
        for (int i = this.nextNameIndex; i < ReadOnlyHttpHeaders.access$200(this.this$0).length; i += 2) {
            CharSequence charSequence = ReadOnlyHttpHeaders.access$200(this.this$0)[i];
            if (this.nameHash == AsciiString.hashCode(charSequence) && AsciiString.contentEqualsIgnoreCase(this.name, charSequence)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.nextNameIndex != -1;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: next, reason: avoid collision after fix types in other method */
    public String next2() {
        if (!hasNext()) {
            gv.a();
            return null;
        }
        String string = ReadOnlyHttpHeaders.access$200(this.this$0)[this.nextNameIndex + 1].toString();
        this.nextNameIndex = findNextValue();
        return string;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("read only");
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ String next() {
        return next2();
    }
}
