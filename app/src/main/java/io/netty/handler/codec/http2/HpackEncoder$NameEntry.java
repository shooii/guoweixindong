package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HpackEncoder$NameEntry {
    int counter;
    final int hash;
    final CharSequence name;
    HpackEncoder$NameEntry next;

    public HpackEncoder$NameEntry(int i, CharSequence charSequence, int i2, HpackEncoder$NameEntry hpackEncoder$NameEntry) {
        this.hash = i;
        this.name = charSequence;
        this.counter = i2;
        this.next = hpackEncoder$NameEntry;
    }

    public void unlink() {
        this.next = null;
    }
}
