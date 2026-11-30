package okio;

import defpackage.ts0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HashingSink$Companion {
    public /* synthetic */ HashingSink$Companion(ts0 ts0Var) {
        this();
    }

    public final HashingSink hmacSha1(Sink sink, ByteString byteString) {
        sink.getClass();
        byteString.getClass();
        return new HashingSink(sink, byteString, "HmacSHA1");
    }

    public final HashingSink hmacSha256(Sink sink, ByteString byteString) {
        sink.getClass();
        byteString.getClass();
        return new HashingSink(sink, byteString, "HmacSHA256");
    }

    public final HashingSink hmacSha512(Sink sink, ByteString byteString) {
        sink.getClass();
        byteString.getClass();
        return new HashingSink(sink, byteString, "HmacSHA512");
    }

    public final HashingSink md5(Sink sink) {
        sink.getClass();
        return new HashingSink(sink, "MD5");
    }

    public final HashingSink sha1(Sink sink) {
        sink.getClass();
        return new HashingSink(sink, "SHA-1");
    }

    public final HashingSink sha256(Sink sink) {
        sink.getClass();
        return new HashingSink(sink, "SHA-256");
    }

    public final HashingSink sha512(Sink sink) {
        sink.getClass();
        return new HashingSink(sink, "SHA-512");
    }

    private HashingSink$Companion() {
    }
}
