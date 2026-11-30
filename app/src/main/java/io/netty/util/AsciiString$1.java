package io.netty.util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AsciiString$1 implements HashingStrategy<CharSequence> {
    @Override // io.netty.util.HashingStrategy
    public /* bridge */ /* synthetic */ boolean equals(CharSequence charSequence, CharSequence charSequence2) {
        return equals2(charSequence, charSequence2);
    }

    @Override // io.netty.util.HashingStrategy
    public /* bridge */ /* synthetic */ int hashCode(CharSequence charSequence) {
        return hashCode2(charSequence);
    }

    /* JADX INFO: renamed from: hashCode, reason: avoid collision after fix types in other method */
    public int hashCode2(CharSequence charSequence) {
        return AsciiString.hashCode(charSequence);
    }

    /* JADX INFO: renamed from: equals, reason: avoid collision after fix types in other method */
    public boolean equals2(CharSequence charSequence, CharSequence charSequence2) {
        return AsciiString.contentEqualsIgnoreCase(charSequence, charSequence2);
    }
}
