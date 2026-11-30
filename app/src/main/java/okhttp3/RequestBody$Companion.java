package okhttp3;

import defpackage.da0;
import defpackage.ts0;
import java.io.File;
import java.nio.charset.Charset;
import okhttp3.internal.Util;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class RequestBody$Companion {
    public /* synthetic */ RequestBody$Companion(ts0 ts0Var) {
        this();
    }

    public static /* synthetic */ RequestBody create$default(RequestBody$Companion requestBody$Companion, byte[] bArr, MediaType mediaType, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            mediaType = null;
        }
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        return requestBody$Companion.create(bArr, mediaType, i, i2);
    }

    public final RequestBody create(String str, MediaType mediaType) {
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
        byte[] bytes = str.getBytes(charset);
        bytes.getClass();
        return create(bytes, mediaType, 0, bytes.length);
    }

    private RequestBody$Companion() {
    }

    public static /* synthetic */ RequestBody create$default(RequestBody$Companion requestBody$Companion, ByteString byteString, MediaType mediaType, int i, Object obj) {
        if ((i & 1) != 0) {
            mediaType = null;
        }
        return requestBody$Companion.create(byteString, mediaType);
    }

    public static /* synthetic */ RequestBody create$default(RequestBody$Companion requestBody$Companion, String str, MediaType mediaType, int i, Object obj) {
        if ((i & 1) != 0) {
            mediaType = null;
        }
        return requestBody$Companion.create(str, mediaType);
    }

    public static /* synthetic */ RequestBody create$default(RequestBody$Companion requestBody$Companion, File file, MediaType mediaType, int i, Object obj) {
        if ((i & 1) != 0) {
            mediaType = null;
        }
        return requestBody$Companion.create(file, mediaType);
    }

    public static /* synthetic */ RequestBody create$default(RequestBody$Companion requestBody$Companion, MediaType mediaType, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = bArr.length;
        }
        return requestBody$Companion.create(mediaType, bArr, i, i2);
    }

    public final RequestBody create(MediaType mediaType, byte[] bArr, int i) {
        bArr.getClass();
        return create$default(this, mediaType, bArr, i, 0, 8, (Object) null);
    }

    public final RequestBody create(byte[] bArr) {
        bArr.getClass();
        return create$default(this, bArr, (MediaType) null, 0, 0, 7, (Object) null);
    }

    public final RequestBody create(byte[] bArr, MediaType mediaType) {
        bArr.getClass();
        return create$default(this, bArr, mediaType, 0, 0, 6, (Object) null);
    }

    public final RequestBody create(byte[] bArr, MediaType mediaType, int i) {
        bArr.getClass();
        return create$default(this, bArr, mediaType, i, 0, 4, (Object) null);
    }

    public final RequestBody create(MediaType mediaType, byte[] bArr) {
        bArr.getClass();
        return create$default(this, mediaType, bArr, 0, 0, 12, (Object) null);
    }

    public final RequestBody create(ByteString byteString, MediaType mediaType) {
        byteString.getClass();
        return new RequestBody$Companion$toRequestBody$1(mediaType, byteString);
    }

    public final RequestBody create(byte[] bArr, MediaType mediaType, int i, int i2) {
        bArr.getClass();
        Util.checkOffsetAndCount(bArr.length, i, i2);
        return new RequestBody$Companion$toRequestBody$2(mediaType, i2, bArr, i);
    }

    public final RequestBody create(File file, MediaType mediaType) {
        file.getClass();
        return new RequestBody$Companion$asRequestBody$1(mediaType, file);
    }

    public final RequestBody create(MediaType mediaType, String str) {
        str.getClass();
        return create(str, mediaType);
    }

    public final RequestBody create(MediaType mediaType, ByteString byteString) {
        byteString.getClass();
        return create(byteString, mediaType);
    }

    public final RequestBody create(MediaType mediaType, byte[] bArr, int i, int i2) {
        bArr.getClass();
        return create(bArr, mediaType, i, i2);
    }

    public final RequestBody create(MediaType mediaType, File file) {
        file.getClass();
        return create(file, mediaType);
    }
}
