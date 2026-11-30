package okhttp3.internal.publicsuffix;

import defpackage.ts0;
import io.netty.handler.codec.dns.DnsRecord;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class PublicSuffixDatabase$Companion {
    public /* synthetic */ PublicSuffixDatabase$Companion(ts0 ts0Var) {
        this();
    }

    public static final /* synthetic */ String access$binarySearch(PublicSuffixDatabase$Companion publicSuffixDatabase$Companion, byte[] bArr, byte[][] bArr2, int i) {
        return publicSuffixDatabase$Companion.binarySearch(bArr, bArr2, i);
    }

    private final String binarySearch(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        int iAnd;
        boolean z;
        int iAnd2;
        int length = bArr.length;
        int i3 = 0;
        while (i3 < length) {
            int i4 = (i3 + length) / 2;
            while (i4 > -1 && bArr[i4] != 10) {
                i4--;
            }
            int i5 = i4 + 1;
            int i6 = 1;
            while (true) {
                i2 = i5 + i6;
                if (bArr[i2] == 10) {
                    break;
                }
                i6++;
            }
            int i7 = i2 - i5;
            int i8 = i;
            boolean z2 = false;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                if (z2) {
                    iAnd = 46;
                    z = false;
                } else {
                    boolean z3 = z2;
                    iAnd = Util.and(bArr2[i8][i9], DnsRecord.CLASS_ANY);
                    z = z3;
                }
                iAnd2 = iAnd - Util.and(bArr[i5 + i10], DnsRecord.CLASS_ANY);
                if (iAnd2 != 0) {
                    break;
                }
                i10++;
                i9++;
                if (i10 == i7) {
                    break;
                }
                if (bArr2[i8].length != i9) {
                    z2 = z;
                } else {
                    if (i8 == bArr2.length - 1) {
                        break;
                    }
                    i8++;
                    z2 = true;
                    i9 = -1;
                }
            }
            if (iAnd2 >= 0) {
                if (iAnd2 <= 0) {
                    int i11 = i7 - i10;
                    int length2 = bArr2[i8].length - i9;
                    int length3 = bArr2.length;
                    for (int i12 = i8 + 1; i12 < length3; i12++) {
                        length2 += bArr2[i12].length;
                    }
                    if (length2 >= i11) {
                        if (length2 <= i11) {
                            Charset charset = StandardCharsets.UTF_8;
                            charset.getClass();
                            return new String(bArr, i5, i7, charset);
                        }
                    }
                }
                i3 = i2 + 1;
            }
            length = i4;
        }
        return null;
    }

    public final PublicSuffixDatabase get() {
        return PublicSuffixDatabase.access$getInstance$cp();
    }

    private PublicSuffixDatabase$Companion() {
    }
}
