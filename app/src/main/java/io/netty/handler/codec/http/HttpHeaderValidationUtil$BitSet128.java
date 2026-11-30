package io.netty.handler.codec.http;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpHeaderValidationUtil$BitSet128 {
    private long high;
    private long low;

    private HttpHeaderValidationUtil$BitSet128() {
    }

    public static boolean contains(byte b, long j, long j2) {
        if (b < 0) {
            return false;
        }
        if (b < 64) {
            return 0 != ((1 << b) & j2);
        }
        return 0 != (j & (1 << (b - 64)));
    }

    public HttpHeaderValidationUtil$BitSet128 bits(char... cArr) {
        for (char c : cArr) {
            if (c < '@') {
                this.low = (1 << c) | this.low;
            } else {
                this.high = (1 << (c - '@')) | this.high;
            }
        }
        return this;
    }

    public long high() {
        return this.high;
    }

    public long low() {
        return this.low;
    }

    public HttpHeaderValidationUtil$BitSet128 range(char c, char c2) {
        for (int i = c; i <= c2; i++) {
            if (i < 64) {
                this.low = (1 << i) | this.low;
            } else {
                this.high = (1 << (i - 64)) | this.high;
            }
        }
        return this;
    }

    public /* synthetic */ HttpHeaderValidationUtil$BitSet128(HttpHeaderValidationUtil$1 httpHeaderValidationUtil$1) {
        this();
    }
}
