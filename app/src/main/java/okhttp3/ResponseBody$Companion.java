package okhttp3;

import defpackage.da0;
import defpackage.ts0;
import java.nio.charset.Charset;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ResponseBody$Companion {
    public /* synthetic */ ResponseBody$Companion(ts0 ts0Var) {
        this();
    }

    public static /* synthetic */ ResponseBody create$default(ResponseBody$Companion responseBody$Companion, BufferedSource bufferedSource, MediaType mediaType, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            mediaType = null;
        }
        if ((i & 2) != 0) {
            j = -1;
        }
        return responseBody$Companion.create(bufferedSource, mediaType, j);
    }

    public final ResponseBody create(String str, MediaType mediaType) {
        str.getClass();
        Charset charset = da0.b;
        if (mediaType != null) {
            Charset charsetCharset$default = MediaType.charset$default(mediaType, null, 1, null);
            if (charsetCharset$default == null) {
                mediaType = MediaType.Companion.parse(mediaType + "; charset=utf-8");
            } else {
                charset = charsetCharset$default;
            }
        }
        Buffer bufferWriteString = new Buffer().writeString(str, charset);
        return create(bufferWriteString, mediaType, bufferWriteString.size());
    }

    private ResponseBody$Companion() {
    }

    public static /* synthetic */ ResponseBody create$default(ResponseBody$Companion responseBody$Companion, byte[] bArr, MediaType mediaType, int i, Object obj) {
        if ((i & 1) != 0) {
            mediaType = null;
        }
        return responseBody$Companion.create(bArr, mediaType);
    }

    public static /* synthetic */ ResponseBody create$default(ResponseBody$Companion responseBody$Companion, ByteString byteString, MediaType mediaType, int i, Object obj) {
        if ((i & 1) != 0) {
            mediaType = null;
        }
        return responseBody$Companion.create(byteString, mediaType);
    }

    public static /* synthetic */ ResponseBody create$default(ResponseBody$Companion responseBody$Companion, String str, MediaType mediaType, int i, Object obj) {
        if ((i & 1) != 0) {
            mediaType = null;
        }
        return responseBody$Companion.create(str, mediaType);
    }

    public final ResponseBody create(byte[] bArr, MediaType mediaType) {
        bArr.getClass();
        return create(new Buffer().write(bArr), mediaType, bArr.length);
    }

    public final ResponseBody create(ByteString byteString, MediaType mediaType) {
        byteString.getClass();
        return create(new Buffer().write(byteString), mediaType, byteString.size());
    }

    public final ResponseBody create(BufferedSource bufferedSource, MediaType mediaType, long j) {
        bufferedSource.getClass();
        return new ResponseBody$Companion$asResponseBody$1(mediaType, j, bufferedSource);
    }

    public final ResponseBody create(MediaType mediaType, String str) {
        str.getClass();
        return create(str, mediaType);
    }

    public final ResponseBody create(MediaType mediaType, byte[] bArr) {
        bArr.getClass();
        return create(bArr, mediaType);
    }

    public final ResponseBody create(MediaType mediaType, ByteString byteString) {
        byteString.getClass();
        return create(byteString, mediaType);
    }

    public final ResponseBody create(MediaType mediaType, long j, BufferedSource bufferedSource) {
        bufferedSource.getClass();
        return create(bufferedSource, mediaType, j);
    }
}
