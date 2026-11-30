package okio;

import defpackage.ts0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HashingSource$Companion {
    public /* synthetic */ HashingSource$Companion(ts0 ts0Var) {
        this();
    }

    public final HashingSource hmacSha1(Source source, ByteString byteString) {
        source.getClass();
        byteString.getClass();
        return new HashingSource(source, byteString, "HmacSHA1");
    }

    public final HashingSource hmacSha256(Source source, ByteString byteString) {
        source.getClass();
        byteString.getClass();
        return new HashingSource(source, byteString, "HmacSHA256");
    }

    public final HashingSource hmacSha512(Source source, ByteString byteString) {
        source.getClass();
        byteString.getClass();
        return new HashingSource(source, byteString, "HmacSHA512");
    }

    public final HashingSource md5(Source source) {
        source.getClass();
        return new HashingSource(source, "MD5");
    }

    public final HashingSource sha1(Source source) {
        source.getClass();
        return new HashingSource(source, "SHA-1");
    }

    public final HashingSource sha256(Source source) {
        source.getClass();
        return new HashingSource(source, "SHA-256");
    }

    public final HashingSource sha512(Source source) {
        source.getClass();
        return new HashingSource(source, "SHA-512");
    }

    private HashingSource$Companion() {
    }
}
