package defpackage;

import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class nz3 {
    public static byte[] a(UUID uuid, byte[] bArr) {
        return b(uuid, null, bArr);
    }

    public static byte[] b(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            byteBufferAllocate.putInt(0);
        } else {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    public static boolean c(byte[] bArr) {
        return d(bArr) != null;
    }

    public static nz3$a d(byte[] bArr) {
        UUID[] uuidArr;
        op3 op3Var = new op3(bArr);
        if (op3Var.j() < 32) {
            return null;
        }
        op3Var.f0(0);
        int iA = op3Var.a();
        int iZ = op3Var.z();
        if (iZ != iA) {
            nn2.h("PsshAtomUtil", "Advertised atom size (" + iZ + ") does not match buffer size: " + iA);
            return null;
        }
        int iZ2 = op3Var.z();
        if (iZ2 != 1886614376) {
            nn2.h("PsshAtomUtil", "Atom type is not pssh: " + iZ2);
            return null;
        }
        int iQ = st.q(op3Var.z());
        if (iQ > 1) {
            nn2.h("PsshAtomUtil", "Unsupported pssh version: " + iQ);
            return null;
        }
        UUID uuid = new UUID(op3Var.J(), op3Var.J());
        if (iQ == 1) {
            int iU = op3Var.U();
            uuidArr = new UUID[iU];
            for (int i = 0; i < iU; i++) {
                uuidArr[i] = new UUID(op3Var.J(), op3Var.J());
            }
        } else {
            uuidArr = null;
        }
        int iU2 = op3Var.U();
        int iA2 = op3Var.a();
        if (iU2 == iA2) {
            byte[] bArr2 = new byte[iU2];
            op3Var.u(bArr2, 0, iU2);
            return new nz3$a(uuid, iQ, bArr2, uuidArr);
        }
        nn2.h("PsshAtomUtil", "Atom data size (" + iU2 + ") does not match the bytes left: " + iA2);
        return null;
    }

    public static byte[] e(byte[] bArr, UUID uuid) {
        nz3$a nz3_aD = d(bArr);
        if (nz3_aD == null) {
            return null;
        }
        if (uuid.equals(nz3_aD.a)) {
            return nz3_aD.c;
        }
        nn2.h("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + nz3_aD.a + ".");
        return null;
    }

    public static UUID f(byte[] bArr) {
        nz3$a nz3_aD = d(bArr);
        if (nz3_aD == null) {
            return null;
        }
        return nz3_aD.a;
    }

    public static int g(byte[] bArr) {
        nz3$a nz3_aD = d(bArr);
        if (nz3_aD == null) {
            return -1;
        }
        return nz3_aD.b;
    }
}
