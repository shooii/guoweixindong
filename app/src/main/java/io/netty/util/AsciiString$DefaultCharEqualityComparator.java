package io.netty.util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class AsciiString$DefaultCharEqualityComparator implements AsciiString$CharEqualityComparator {
    static final AsciiString$DefaultCharEqualityComparator INSTANCE = new AsciiString$DefaultCharEqualityComparator();

    private AsciiString$DefaultCharEqualityComparator() {
    }

    @Override // io.netty.util.AsciiString$CharEqualityComparator
    public boolean equals(char c, char c2) {
        return c == c2;
    }
}
