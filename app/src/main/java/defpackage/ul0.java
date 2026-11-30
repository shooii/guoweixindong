package defpackage;

import android.media.MediaCodec$CryptoInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ul0 {
    public byte[] a;
    public byte[] b;
    public int c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    public final MediaCodec$CryptoInfo i;
    public final ul0$b j;

    public ul0() {
        MediaCodec$CryptoInfo mediaCodec$CryptoInfo = new MediaCodec$CryptoInfo();
        this.i = mediaCodec$CryptoInfo;
        this.j = new ul0$b(mediaCodec$CryptoInfo, null);
    }

    public MediaCodec$CryptoInfo a() {
        return this.i;
    }

    public void b(int i) {
        if (i == 0) {
            return;
        }
        int[] iArr = this.d;
        if (iArr == null) {
            iArr = new int[1];
            this.d = iArr;
            this.i.numBytesOfClearData = iArr;
        }
        iArr[0] = iArr[0] + i;
    }

    public void c(int i, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i2, int i3, int i4) {
        this.f = i;
        this.d = iArr;
        this.e = iArr2;
        this.b = bArr;
        this.a = bArr2;
        this.c = i2;
        this.g = i3;
        this.h = i4;
        MediaCodec$CryptoInfo mediaCodec$CryptoInfo = this.i;
        mediaCodec$CryptoInfo.numSubSamples = i;
        mediaCodec$CryptoInfo.numBytesOfClearData = iArr;
        mediaCodec$CryptoInfo.numBytesOfEncryptedData = iArr2;
        mediaCodec$CryptoInfo.key = bArr;
        mediaCodec$CryptoInfo.iv = bArr2;
        mediaCodec$CryptoInfo.mode = i2;
        ul0$b.a((ul0$b) fw3.n(this.j), i3, i4);
    }
}
