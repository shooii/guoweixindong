package io.netty.handler.codec.http.multipart;

import io.netty.handler.codec.http.HttpHeaders$Values;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public enum HttpPostBodyUtil$TransferEncodingMechanism {
    BIT7("7bit"),
    BIT8("8bit"),
    BINARY(HttpHeaders$Values.BINARY);

    private final String value;

    HttpPostBodyUtil$TransferEncodingMechanism(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public String value() {
        return this.value;
    }
}
