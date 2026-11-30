package defpackage;

import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrm$KeyRequest;
import android.media.MediaDrm$ProvisionRequest;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.os.Build;
import android.os.Build$VERSION;
import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vu1 implements va1 {
    public static final va1$c d = new su1();
    public final UUID a;
    public final MediaDrm b;
    public int c;

    public vu1(UUID uuid) {
        fw3.n(uuid);
        fw3.e(!ev.b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.a = uuid;
        MediaDrm mediaDrm = new MediaDrm(u(uuid));
        this.b = mediaDrm;
        this.c = 1;
        if (ev.d.equals(uuid) && B()) {
            x(mediaDrm);
        }
    }

    public static boolean B() {
        return "ASUS_Z00AD".equals(Build.MODEL);
    }

    public static vu1 C(UUID uuid) throws o65 {
        try {
            return new vu1(uuid);
        } catch (UnsupportedSchemeException e) {
            throw new o65(1, e);
        } catch (Exception e2) {
            throw new o65(2, e2);
        }
    }

    public static /* synthetic */ va1 n(UUID uuid) {
        try {
            return C(uuid);
        } catch (o65 unused) {
            nn2.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new e51();
        }
    }

    public static /* synthetic */ void o(vu1 vu1Var, va1$b va1_b, MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
        vu1Var.getClass();
        va1_b.a(vu1Var, bArr, i, i2, bArr2);
    }

    public static byte[] p(byte[] bArr) {
        op3 op3Var = new op3(bArr);
        int iD = op3Var.D();
        short sF = op3Var.F();
        short sF2 = op3Var.F();
        if (sF != 1 || sF2 != 1) {
            nn2.f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sF3 = op3Var.F();
        Charset charset = StandardCharsets.UTF_16LE;
        String strO = op3Var.O(sF3, charset);
        if (strO.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strO.indexOf("</DATA>");
        if (iIndexOf == -1) {
            nn2.h("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = strO.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strO.substring(iIndexOf);
        int i = iD + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i);
        byteBufferAllocate.putShort(sF);
        byteBufferAllocate.putShort(sF2);
        byteBufferAllocate.putShort((short) (str.length() * 2));
        byteBufferAllocate.put(str.getBytes(charset));
        return byteBufferAllocate.array();
    }

    public static byte[] r(UUID uuid, byte[] bArr) {
        return ev.c.equals(uuid) ? ab0.a(bArr) : bArr;
    }

    public static byte[] s(UUID uuid, byte[] bArr) {
        byte[] bArrE;
        nz3$a nz3_aD;
        UUID uuid2 = ev.e;
        if (uuid2.equals(uuid)) {
            byte[] bArrE2 = nz3.e(bArr, uuid);
            if (bArrE2 != null) {
                bArr = bArrE2;
            }
            bArr = nz3.a(uuid2, p(bArr));
        }
        if (v(uuid) && (nz3_aD = nz3.d(bArr)) != null) {
            bArr = nz3.b(ev.b, nz3_aD.d, nz3_aD.c);
        }
        if (uuid2.equals(uuid) && "Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            if (("AFTB".equals(str) || "AFTS".equals(str) || "AFTM".equals(str) || "AFTT".equals(str)) && (bArrE = nz3.e(bArr, uuid)) != null) {
                return bArrE;
            }
        }
        return bArr;
    }

    public static UUID u(UUID uuid) {
        return v(uuid) ? ev.b : uuid;
    }

    public static boolean v(UUID uuid) {
        return false;
    }

    public static void x(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    public static w31$b z(UUID uuid, List list) {
        if (!ev.d.equals(uuid)) {
            return (w31$b) list.get(0);
        }
        if (list.size() > 1) {
            w31$b w31_b = (w31$b) list.get(0);
            int i = 0;
            int length = 0;
            while (true) {
                if (i >= list.size()) {
                    byte[] bArr = new byte[length];
                    int i2 = 0;
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        byte[] bArr2 = (byte[]) fw3.n(((w31$b) list.get(i3)).e);
                        int length2 = bArr2.length;
                        System.arraycopy(bArr2, 0, bArr, i2, length2);
                        i2 += length2;
                    }
                    return w31_b.a(bArr);
                }
                w31$b w31_b2 = (w31$b) list.get(i);
                byte[] bArr3 = (byte[]) fw3.n(w31_b2.e);
                if (!Objects.equals(w31_b2.d, w31_b.d) || !Objects.equals(w31_b2.c, w31_b.c) || !nz3.c(bArr3)) {
                    break;
                }
                length += bArr3.length;
                i++;
            }
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            w31$b w31_b3 = (w31$b) list.get(i4);
            if (nz3.g((byte[]) fw3.n(w31_b3.e)) == 1) {
                return w31_b3;
            }
        }
        return (w31$b) list.get(0);
    }

    public final boolean A() {
        if (!this.a.equals(ev.d)) {
            return this.a.equals(ev.c);
        }
        String strY = y("version");
        return (strY.startsWith("v5.") || strY.startsWith("14.") || strY.startsWith("15.") || strY.startsWith("16.0")) ? false : true;
    }

    @Override // defpackage.va1
    public Map a(byte[] bArr) {
        return this.b.queryKeyStatus(bArr);
    }

    @Override // defpackage.va1
    public va1$d b() {
        MediaDrm$ProvisionRequest provisionRequest = this.b.getProvisionRequest();
        return new va1$d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // defpackage.va1
    public byte[] c() {
        return this.b.openSession();
    }

    @Override // defpackage.va1
    public void d(byte[] bArr, byte[] bArr2) {
        this.b.restoreKeys(bArr, bArr2);
    }

    @Override // defpackage.va1
    public void e(byte[] bArr) throws DeniedByServerException {
        this.b.provideProvisionResponse(bArr);
    }

    @Override // defpackage.va1
    public int f() {
        return 2;
    }

    @Override // defpackage.va1
    public void g(byte[] bArr, dv3 dv3Var) {
        if (Build$VERSION.SDK_INT >= 31) {
            try {
                vu1$a.b(this.b, bArr, dv3Var);
            } catch (UnsupportedOperationException unused) {
                nn2.h("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // defpackage.va1
    public /* bridge */ /* synthetic */ tl0 h(byte[] bArr) {
        return w(bArr);
    }

    @Override // defpackage.va1
    public boolean i(byte[] bArr, String str) throws Throwable {
        if (Build$VERSION.SDK_INT >= 31 && A()) {
            MediaDrm mediaDrm = this.b;
            return vu1$a.a(mediaDrm, str, mediaDrm.getSecurityLevel(bArr));
        }
        MediaCrypto mediaCrypto = null;
        try {
            try {
                MediaCrypto mediaCrypto2 = new MediaCrypto(u(this.a), bArr);
                try {
                    boolean zRequiresSecureDecoderComponent = mediaCrypto2.requiresSecureDecoderComponent(str);
                    mediaCrypto2.release();
                    return zRequiresSecureDecoderComponent;
                } catch (MediaCryptoException unused) {
                    mediaCrypto = mediaCrypto2;
                    boolean z = !this.a.equals(ev.c);
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    return z;
                } catch (Throwable th) {
                    th = th;
                    mediaCrypto = mediaCrypto2;
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (MediaCryptoException unused2) {
        }
    }

    @Override // defpackage.va1
    public void j(byte[] bArr) {
        this.b.closeSession(bArr);
    }

    @Override // defpackage.va1
    public byte[] k(byte[] bArr, byte[] bArr2) {
        if (ev.c.equals(this.a)) {
            bArr2 = ab0.b(bArr2);
        }
        return this.b.provideKeyResponse(bArr, bArr2);
    }

    @Override // defpackage.va1
    public void l(va1$b va1_b) {
        this.b.setOnEventListener(va1_b == null ? null : new tu1(this, va1_b));
    }

    @Override // defpackage.va1
    public va1$a m(byte[] bArr, List list, int i, HashMap map) throws NotProvisionedException {
        w31$b w31_bZ;
        byte[] bArrS;
        String strT;
        if (list != null) {
            w31_bZ = z(this.a, list);
            bArrS = s(this.a, (byte[]) fw3.n(w31_bZ.e));
            strT = t(this.a, w31_bZ.d);
        } else {
            w31_bZ = null;
            bArrS = null;
            strT = null;
        }
        MediaDrm$KeyRequest keyRequest = this.b.getKeyRequest(bArr, bArrS, strT, i, map);
        byte[] bArrR = r(this.a, keyRequest.getData());
        String strQ = q(keyRequest.getDefaultUrl());
        if (TextUtils.isEmpty(strQ) && w31_bZ != null && !TextUtils.isEmpty(w31_bZ.c)) {
            strQ = w31_bZ.c;
        }
        return new va1$a(bArrR, strQ, keyRequest.getRequestType());
    }

    public final String q(String str) {
        if ("<LA_URL>https://x</LA_URL>".equals(str)) {
            return "";
        }
        if (Build$VERSION.SDK_INT >= 33 && "https://default.url".equals(str)) {
            String strY = y("version");
            if (Objects.equals(strY, "1.2") || Objects.equals(strY, "aidl-1")) {
                return "";
            }
        }
        return str;
    }

    @Override // defpackage.va1
    public synchronized void release() {
        int i = this.c - 1;
        this.c = i;
        if (i == 0) {
            this.b.release();
        }
    }

    public ru1 w(byte[] bArr) {
        return new ru1(u(this.a), bArr);
    }

    public String y(String str) {
        return this.b.getPropertyString(str);
    }

    public static String t(UUID uuid, String str) {
        return str;
    }
}
