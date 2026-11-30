package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HpackEncoder$NameValueEntry extends HpackHeaderField {
    HpackEncoder$NameValueEntry after;
    final int counter;
    final int hash;
    HpackEncoder$NameValueEntry next;

    public HpackEncoder$NameValueEntry(int i, CharSequence charSequence, CharSequence charSequence2, int i2, HpackEncoder$NameValueEntry hpackEncoder$NameValueEntry) {
        super(charSequence, charSequence2);
        this.next = hpackEncoder$NameValueEntry;
        this.hash = i;
        this.counter = i2;
    }

    public void unlink() {
        this.after = null;
        this.next = null;
    }
}
