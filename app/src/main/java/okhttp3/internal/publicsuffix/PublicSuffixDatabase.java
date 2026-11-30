package okhttp3.internal.publicsuffix;

import defpackage.cp4;
import defpackage.gf0;
import defpackage.hf0;
import defpackage.mc0;
import defpackage.nc2;
import defpackage.p44;
import defpackage.pf0;
import defpackage.qe4;
import defpackage.y55;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.platform.Platform;
import okio.BufferedSource;
import okio.GzipSource;
import okio.Okio;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class PublicSuffixDatabase {
    private static final char EXCEPTION_MARKER = '!';
    public static final String PUBLIC_SUFFIX_RESOURCE = "publicsuffixes.gz";
    private byte[] publicSuffixExceptionListBytes;
    private byte[] publicSuffixListBytes;
    public static final PublicSuffixDatabase$Companion Companion = new PublicSuffixDatabase$Companion(null);
    private static final byte[] WILDCARD_LABEL = {42};
    private static final List<String> PREVAILING_RULE = gf0.e("*");
    private static final PublicSuffixDatabase instance = new PublicSuffixDatabase();
    private final AtomicBoolean listRead = new AtomicBoolean(false);
    private final CountDownLatch readCompleteLatch = new CountDownLatch(1);

    public static final /* synthetic */ PublicSuffixDatabase access$getInstance$cp() {
        return instance;
    }

    private final List<String> findMatchingRule(List<String> list) {
        String strAccess$binarySearch;
        String str;
        List<String> listK;
        List<String> listK2;
        if (this.listRead.get() || !this.listRead.compareAndSet(false, true)) {
            try {
                this.readCompleteLatch.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            readTheListUninterruptibly();
        }
        String str2 = null;
        if (this.publicSuffixListBytes == null) {
            uk5.a("Unable to load publicsuffixes.gz resource from the classpath.");
            return null;
        }
        int size = list.size();
        byte[][] bArr = new byte[size][];
        for (int i = 0; i < size; i++) {
            String str3 = list.get(i);
            Charset charset = StandardCharsets.UTF_8;
            charset.getClass();
            byte[] bytes = str3.getBytes(charset);
            bytes.getClass();
            bArr[i] = bytes;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                strAccess$binarySearch = null;
                break;
            }
            PublicSuffixDatabase$Companion publicSuffixDatabase$Companion = Companion;
            byte[] bArr2 = this.publicSuffixListBytes;
            if (bArr2 == null) {
                nc2.f("publicSuffixListBytes");
                bArr2 = null;
            }
            strAccess$binarySearch = PublicSuffixDatabase$Companion.access$binarySearch(publicSuffixDatabase$Companion, bArr2, bArr, i2);
            if (strAccess$binarySearch != null) {
                break;
            }
            i2++;
        }
        if (size <= 1) {
            str = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                str = null;
                break;
            }
            bArr3[i3] = WILDCARD_LABEL;
            PublicSuffixDatabase$Companion publicSuffixDatabase$Companion2 = Companion;
            byte[] bArr4 = this.publicSuffixListBytes;
            if (bArr4 == null) {
                nc2.f("publicSuffixListBytes");
                bArr4 = null;
            }
            String strAccess$binarySearch2 = PublicSuffixDatabase$Companion.access$binarySearch(publicSuffixDatabase$Companion2, bArr4, bArr3, i3);
            if (strAccess$binarySearch2 != null) {
                str = strAccess$binarySearch2;
                break;
            }
            i3++;
        }
        if (str != null) {
            int i4 = size - 1;
            for (int i5 = 0; i5 < i4; i5++) {
                PublicSuffixDatabase$Companion publicSuffixDatabase$Companion3 = Companion;
                byte[] bArr5 = this.publicSuffixExceptionListBytes;
                if (bArr5 == null) {
                    nc2.f("publicSuffixExceptionListBytes");
                    bArr5 = null;
                }
                String strAccess$binarySearch3 = PublicSuffixDatabase$Companion.access$binarySearch(publicSuffixDatabase$Companion3, bArr5, bArr, i5);
                if (strAccess$binarySearch3 != null) {
                    str2 = strAccess$binarySearch3;
                    break;
                }
            }
        }
        if (str2 != null) {
            return cp4.k0("!".concat(str2), new char[]{'.'}, false, 0, 6, null);
        }
        if (strAccess$binarySearch == null && str == null) {
            return PREVAILING_RULE;
        }
        if (strAccess$binarySearch == null || (listK = cp4.k0(strAccess$binarySearch, new char[]{'.'}, false, 0, 6, null)) == null) {
            listK = hf0.k();
        }
        if (str == null || (listK2 = cp4.k0(str, new char[]{'.'}, false, 0, 6, null)) == null) {
            listK2 = hf0.k();
        }
        return listK.size() > listK2.size() ? listK : listK2;
    }

    private final void readTheList() throws IOException {
        try {
            p44 p44Var = new p44();
            p44 p44Var2 = new p44();
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream(PUBLIC_SUFFIX_RESOURCE);
            if (resourceAsStream != null) {
                BufferedSource bufferedSourceBuffer = Okio.buffer(new GzipSource(Okio.source(resourceAsStream)));
                try {
                    p44Var.element = bufferedSourceBuffer.readByteArray(bufferedSourceBuffer.readInt());
                    p44Var2.element = bufferedSourceBuffer.readByteArray(bufferedSourceBuffer.readInt());
                    y55 y55Var = y55.a;
                    mc0.a(bufferedSourceBuffer, null);
                    synchronized (this) {
                        Object obj = p44Var.element;
                        obj.getClass();
                        this.publicSuffixListBytes = (byte[]) obj;
                        Object obj2 = p44Var2.element;
                        obj2.getClass();
                        this.publicSuffixExceptionListBytes = (byte[]) obj2;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        mc0.a(bufferedSourceBuffer, th);
                        throw th2;
                    }
                }
            }
            this.readCompleteLatch.countDown();
        } catch (Throwable th3) {
            this.readCompleteLatch.countDown();
            throw th3;
        }
    }

    private final void readTheListUninterruptibly() {
        boolean z = false;
        while (true) {
            try {
                try {
                    readTheList();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z = true;
                } catch (IOException e) {
                    Platform.Companion.get().log("Failed to read public suffix list", 5, e);
                    if (!z) {
                        return;
                    }
                }
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (!z) {
            return;
        }
        Thread.currentThread().interrupt();
    }

    private final List<String> splitDomain(String str) {
        List<String> listK0 = cp4.k0(str, new char[]{'.'}, false, 0, 6, null);
        return nc2.a(pf0.d0(listK0), "") ? pf0.R(listK0, 1) : listK0;
    }

    public final String getEffectiveTldPlusOne(String str) {
        int size;
        int size2;
        str.getClass();
        String unicode = IDN.toUnicode(str);
        unicode.getClass();
        List<String> listSplitDomain = splitDomain(unicode);
        List<String> listFindMatchingRule = findMatchingRule(listSplitDomain);
        if (listSplitDomain.size() == listFindMatchingRule.size() && listFindMatchingRule.get(0).charAt(0) != '!') {
            return null;
        }
        if (listFindMatchingRule.get(0).charAt(0) == '!') {
            size = listSplitDomain.size();
            size2 = listFindMatchingRule.size();
        } else {
            size = listSplitDomain.size();
            size2 = listFindMatchingRule.size() + 1;
        }
        return qe4.l(qe4.i(pf0.N(splitDomain(str)), size - size2), ".", null, null, 0, null, null, 62, null);
    }

    public final void setListBytes(byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        bArr2.getClass();
        this.publicSuffixListBytes = bArr;
        this.publicSuffixExceptionListBytes = bArr2;
        this.listRead.set(true);
        this.readCompleteLatch.countDown();
    }
}
