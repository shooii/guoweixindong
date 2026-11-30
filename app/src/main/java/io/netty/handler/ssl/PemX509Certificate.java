package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBufHolder;
import io.netty.buffer.Unpooled;
import io.netty.handler.ssl.util.LazyX509Certificate;
import io.netty.util.CharsetUtil;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.ObjectUtil;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Date;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class PemX509Certificate extends X509Certificate implements PemEncoded {
    private static final byte[] BEGIN_CERT;
    private static final byte[] END_CERT;
    private final ByteBuf content;

    static {
        Charset charset = CharsetUtil.US_ASCII;
        BEGIN_CERT = "-----BEGIN CERTIFICATE-----\n".getBytes(charset);
        END_CERT = "\n-----END CERTIFICATE-----\n".getBytes(charset);
    }

    private PemX509Certificate(ByteBuf byteBuf) {
        this.content = (ByteBuf) ObjectUtil.checkNotNull(byteBuf, "content");
    }

    private static ByteBuf append(ByteBufAllocator byteBufAllocator, boolean z, X509Certificate x509Certificate, int i, ByteBuf byteBuf) throws CertificateEncodingException {
        ByteBuf byteBufWrappedBuffer = Unpooled.wrappedBuffer(x509Certificate.getEncoded());
        try {
            ByteBuf base64 = SslUtils.toBase64(byteBufAllocator, byteBufWrappedBuffer);
            if (byteBuf == null) {
                try {
                    byteBuf = newBuffer(byteBufAllocator, z, (BEGIN_CERT.length + base64.readableBytes() + END_CERT.length) * i);
                } catch (Throwable th) {
                    base64.release();
                    throw th;
                }
            }
            byteBuf.writeBytes(BEGIN_CERT);
            byteBuf.writeBytes(base64);
            byteBuf.writeBytes(END_CERT);
            base64.release();
            byteBufWrappedBuffer.release();
            return byteBuf;
        } catch (Throwable th2) {
            byteBufWrappedBuffer.release();
            throw th2;
        }
    }

    private static ByteBuf newBuffer(ByteBufAllocator byteBufAllocator, boolean z, int i) {
        return z ? byteBufAllocator.directBuffer(i) : byteBufAllocator.buffer(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PemEncoded toPEM(ByteBufAllocator byteBufAllocator, boolean z, X509Certificate... x509CertificateArr) throws CertificateEncodingException {
        ObjectUtil.checkNonEmpty(x509CertificateArr, "chain");
        if (x509CertificateArr.length == 1) {
            Object[] objArr = x509CertificateArr[0];
            if (objArr instanceof PemEncoded) {
                return ((PemEncoded) objArr).mo99retain();
            }
        }
        ByteBuf byteBufAppend = null;
        try {
            for (LazyX509Certificate lazyX509Certificate : x509CertificateArr) {
                if (lazyX509Certificate == 0) {
                    throw new IllegalArgumentException("Null element in chain: " + Arrays.toString(x509CertificateArr));
                }
                byteBufAppend = lazyX509Certificate instanceof PemEncoded ? append(byteBufAllocator, z, (PemEncoded) lazyX509Certificate, x509CertificateArr.length, byteBufAppend) : append(byteBufAllocator, z, lazyX509Certificate, x509CertificateArr.length, byteBufAppend);
            }
            return new PemValue(byteBufAppend, false);
        } catch (Throwable th) {
            if (0 != 0) {
                byteBufAppend.release();
            }
            throw th;
        }
    }

    public static PemX509Certificate valueOf(byte[] bArr) {
        return valueOf(Unpooled.wrappedBuffer(bArr));
    }

    @Override // java.security.cert.X509Certificate
    public void checkValidity() {
        throw new UnsupportedOperationException();
    }

    public ByteBuf content() {
        int iRefCnt = refCnt();
        if (iRefCnt > 0) {
            return this.content;
        }
        throw new IllegalReferenceCountException(iRefCnt);
    }

    @Override // io.netty.handler.ssl.PemEncoded
    public PemX509Certificate copy() {
        return replace(this.content.copy());
    }

    @Override // io.netty.handler.ssl.PemEncoded
    public PemX509Certificate duplicate() {
        return replace(this.content.duplicate());
    }

    @Override // java.security.cert.Certificate
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof PemX509Certificate) {
            return this.content.equals(((PemX509Certificate) obj).content);
        }
        return false;
    }

    @Override // java.security.cert.X509Certificate
    public int getBasicConstraints() {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.X509Extension
    public Set<String> getCriticalExtensionOIDs() {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.Certificate
    public byte[] getEncoded() {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.X509Extension
    public byte[] getExtensionValue(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.X509Certificate
    public Principal getIssuerDN() {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.X509Certificate
    public boolean[] getIssuerUniqueID() {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.X509Certificate
    public boolean[] getKeyUsage() {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.X509Extension
    public Set<String> getNonCriticalExtensionOIDs() {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.X509Certificate
    public Date getNotAfter() {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.X509Certificate
    public Date getNotBefore() {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.Certificate
    public PublicKey getPublicKey() {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.X509Certificate
    public BigInteger getSerialNumber() {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.X509Certificate
    public String getSigAlgName() {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.X509Certificate
    public String getSigAlgOID() {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.X509Certificate
    public byte[] getSigAlgParams() {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.X509Certificate
    public byte[] getSignature() {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.X509Certificate
    public Principal getSubjectDN() {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.X509Certificate
    public boolean[] getSubjectUniqueID() {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.X509Certificate
    public byte[] getTBSCertificate() {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.X509Certificate
    public int getVersion() {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.X509Extension
    public boolean hasUnsupportedCriticalExtension() {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.Certificate
    public int hashCode() {
        return this.content.hashCode();
    }

    @Override // io.netty.handler.ssl.PemEncoded
    public boolean isSensitive() {
        return false;
    }

    public int refCnt() {
        return this.content.refCnt();
    }

    public boolean release() {
        return this.content.release();
    }

    @Override // io.netty.handler.ssl.PemEncoded
    public PemX509Certificate replace(ByteBuf byteBuf) {
        return new PemX509Certificate(byteBuf);
    }

    @Override // io.netty.handler.ssl.PemEncoded
    /* JADX INFO: renamed from: retain */
    public PemX509Certificate mo99retain() {
        this.content.retain();
        return this;
    }

    @Override // io.netty.handler.ssl.PemEncoded
    public PemX509Certificate retainedDuplicate() {
        return replace(this.content.retainedDuplicate());
    }

    @Override // java.security.cert.Certificate
    public String toString() {
        return this.content.toString(CharsetUtil.UTF_8);
    }

    @Override // io.netty.handler.ssl.PemEncoded
    /* JADX INFO: renamed from: touch */
    public PemX509Certificate mo101touch() {
        this.content.touch();
        return this;
    }

    @Override // java.security.cert.Certificate
    public void verify(PublicKey publicKey) {
        throw new UnsupportedOperationException();
    }

    @Override // java.security.cert.X509Certificate
    public void checkValidity(Date date) {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.handler.ssl.PemEncoded
    public /* bridge */ /* synthetic */ PemEncoded replace(ByteBuf byteBuf) {
        return replace(byteBuf);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retain(int i) {
        return mo100retain(i);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder touch(Object obj) {
        return mo102touch(obj);
    }

    @Override // java.security.cert.Certificate
    public void verify(PublicKey publicKey, String str) {
        throw new UnsupportedOperationException();
    }

    public boolean release(int i) {
        return this.content.release(i);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder replace(ByteBuf byteBuf) {
        return replace(byteBuf);
    }

    @Override // io.netty.handler.ssl.PemEncoded
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ PemEncoded mo99retain() {
        return mo99retain();
    }

    @Override // io.netty.handler.ssl.PemEncoded
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ PemEncoded mo101touch() {
        return mo101touch();
    }

    @Override // io.netty.handler.ssl.PemEncoded
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ PemEncoded mo100retain(int i) {
        return mo100retain(i);
    }

    @Override // io.netty.handler.ssl.PemEncoded
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ PemEncoded mo102touch(Object obj) {
        return mo102touch(obj);
    }

    public static PemX509Certificate valueOf(ByteBuf byteBuf) {
        return new PemX509Certificate(byteBuf);
    }

    /* JADX INFO: renamed from: retain, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m103retain() {
        return mo99retain();
    }

    /* JADX INFO: renamed from: touch, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m105touch() {
        return mo101touch();
    }

    /* JADX INFO: renamed from: retain, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m104retain(int i) {
        return mo100retain(i);
    }

    /* JADX INFO: renamed from: touch, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m106touch(Object obj) {
        return mo102touch(obj);
    }

    @Override // io.netty.handler.ssl.PemEncoded
    public /* bridge */ /* synthetic */ PemEncoded copy() {
        return copy();
    }

    @Override // io.netty.handler.ssl.PemEncoded
    public /* bridge */ /* synthetic */ PemEncoded duplicate() {
        return duplicate();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retain() {
        return mo99retain();
    }

    @Override // io.netty.handler.ssl.PemEncoded
    public /* bridge */ /* synthetic */ PemEncoded retainedDuplicate() {
        return retainedDuplicate();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder touch() {
        return mo101touch();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder copy() {
        return copy();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder duplicate() {
        return duplicate();
    }

    @Override // io.netty.handler.ssl.PemEncoded
    /* JADX INFO: renamed from: retain */
    public PemX509Certificate mo100retain(int i) {
        this.content.retain(i);
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retainedDuplicate() {
        return retainedDuplicate();
    }

    @Override // io.netty.handler.ssl.PemEncoded
    /* JADX INFO: renamed from: touch */
    public PemX509Certificate mo102touch(Object obj) {
        this.content.touch(obj);
        return this;
    }

    private static ByteBuf append(ByteBufAllocator byteBufAllocator, boolean z, PemEncoded pemEncoded, int i, ByteBuf byteBuf) {
        ByteBuf byteBufContent = pemEncoded.content();
        if (byteBuf == null) {
            byteBuf = newBuffer(byteBufAllocator, z, byteBufContent.readableBytes() * i);
        }
        byteBuf.writeBytes(byteBufContent.slice());
        return byteBuf;
    }
}
