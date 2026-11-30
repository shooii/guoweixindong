package io.netty.handler.codec.http.websocketx;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.util.CharsetUtil;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.PlatformDependent;
import java.security.MessageDigest;
import java.util.Base64;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class WebSocketUtil {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final FastThreadLocal<MessageDigest> MD5 = new WebSocketUtil$1();
    private static final FastThreadLocal<MessageDigest> SHA1 = new WebSocketUtil$2();

    private WebSocketUtil() {
    }

    public static String base64(byte[] bArr) {
        if (PlatformDependent.javaVersion() >= 8) {
            return Base64.getEncoder().encodeToString(bArr);
        }
        ByteBuf byteBufWrappedBuffer = Unpooled.wrappedBuffer(bArr);
        try {
            ByteBuf byteBufEncode = io.netty.handler.codec.base64.Base64.encode(byteBufWrappedBuffer);
            try {
                String string = byteBufEncode.toString(CharsetUtil.UTF_8);
                byteBufEncode.release();
                byteBufWrappedBuffer.release();
                return string;
            } catch (Throwable th) {
                byteBufEncode.release();
                throw th;
            }
        } catch (Throwable th2) {
            byteBufWrappedBuffer.release();
            throw th2;
        }
    }

    public static int byteAtIndex(int i, int i2) {
        return (i >> ((3 - i2) * 8)) & DnsRecord.CLASS_ANY;
    }

    private static byte[] digest(FastThreadLocal<MessageDigest> fastThreadLocal, byte[] bArr) {
        MessageDigest messageDigest = fastThreadLocal.get();
        messageDigest.reset();
        return messageDigest.digest(bArr);
    }

    public static byte[] md5(byte[] bArr) {
        return digest(MD5, bArr);
    }

    public static byte[] randomBytes(int i) {
        byte[] bArr = new byte[i];
        PlatformDependent.threadLocalRandom().nextBytes(bArr);
        return bArr;
    }

    public static int randomNumber(int i, int i2) {
        return (int) (((double) i) + (PlatformDependent.threadLocalRandom().nextDouble() * ((double) (i2 - i))));
    }

    public static byte[] sha1(byte[] bArr) {
        return digest(SHA1, bArr);
    }
}
