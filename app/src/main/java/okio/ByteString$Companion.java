package okio;

import defpackage.ae;
import defpackage.da0;
import defpackage.s75;
import defpackage.ts0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ByteString$Companion {
    public /* synthetic */ ByteString$Companion(ts0 ts0Var) {
        this();
    }

    public static /* synthetic */ ByteString encodeString$default(ByteString$Companion byteString$Companion, String str, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = da0.b;
        }
        return byteString$Companion.encodeString(str, charset);
    }

    public static /* synthetic */ ByteString of$default(ByteString$Companion byteString$Companion, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = SegmentedByteString.getDEFAULT__ByteString_size();
        }
        return byteString$Companion.of(bArr, i, i2);
    }

    /* JADX INFO: renamed from: -deprecated_decodeBase64, reason: not valid java name */
    public final ByteString m255deprecated_decodeBase64(String str) {
        str.getClass();
        return decodeBase64(str);
    }

    /* JADX INFO: renamed from: -deprecated_decodeHex, reason: not valid java name */
    public final ByteString m256deprecated_decodeHex(String str) {
        str.getClass();
        return decodeHex(str);
    }

    /* JADX INFO: renamed from: -deprecated_encodeString, reason: not valid java name */
    public final ByteString m257deprecated_encodeString(String str, Charset charset) {
        str.getClass();
        charset.getClass();
        return encodeString(str, charset);
    }

    /* JADX INFO: renamed from: -deprecated_encodeUtf8, reason: not valid java name */
    public final ByteString m258deprecated_encodeUtf8(String str) {
        str.getClass();
        return encodeUtf8(str);
    }

    /* JADX INFO: renamed from: -deprecated_of, reason: not valid java name */
    public final ByteString m259deprecated_of(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        return of(byteBuffer);
    }

    /* JADX INFO: renamed from: -deprecated_read, reason: not valid java name */
    public final ByteString m261deprecated_read(InputStream inputStream, int i) {
        inputStream.getClass();
        return read(inputStream, i);
    }

    public final ByteString decodeBase64(String str) {
        str.getClass();
        byte[] bArrDecodeBase64ToArray = Base64.decodeBase64ToArray(str);
        if (bArrDecodeBase64ToArray != null) {
            return new ByteString(bArrDecodeBase64ToArray);
        }
        return null;
    }

    public final ByteString decodeHex(String str) {
        str.getClass();
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) ((okio.internal.ByteString.access$decodeHexDigit(str.charAt(i2)) << 4) + okio.internal.ByteString.access$decodeHexDigit(str.charAt(i2 + 1)));
        }
        return new ByteString(bArr);
    }

    public final ByteString encodeString(String str, Charset charset) {
        str.getClass();
        charset.getClass();
        byte[] bytes = str.getBytes(charset);
        bytes.getClass();
        return new ByteString(bytes);
    }

    public final ByteString encodeUtf8(String str) {
        str.getClass();
        ByteString byteString = new ByteString(_JvmPlatformKt.asUtf8ToByteArray(str));
        byteString.setUtf8$okio(str);
        return byteString;
    }

    public final ByteString of(byte[] bArr, int i, int i2) {
        bArr.getClass();
        int iResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(bArr, i2);
        SegmentedByteString.checkOffsetAndCount(bArr.length, i, iResolveDefaultParameter);
        return new ByteString(ae.k(bArr, i, iResolveDefaultParameter + i));
    }

    public final ByteString read(InputStream inputStream, int i) throws IOException {
        inputStream.getClass();
        if (i < 0) {
            s75.a("byteCount < 0: ", i);
            return null;
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 == -1) {
                xk5.a();
                return null;
            }
            i2 += i3;
        }
        return new ByteString(bArr);
    }

    private ByteString$Companion() {
    }

    /* JADX INFO: renamed from: -deprecated_of, reason: not valid java name */
    public final ByteString m260deprecated_of(byte[] bArr, int i, int i2) {
        bArr.getClass();
        return of(bArr, i, i2);
    }

    public final ByteString of(byte... bArr) {
        bArr.getClass();
        return new ByteString(Arrays.copyOf(bArr, bArr.length));
    }

    public final ByteString of(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return new ByteString(bArr);
    }
}
