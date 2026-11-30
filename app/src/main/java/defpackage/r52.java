package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import com.google.common.collect.p;
import com.google.common.collect.p$a;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class r52 extends xh4 {
    public static final r52$a b = new q52();
    public final r52$a a;

    public r52(r52$a r52_a) {
        this.a = r52_a;
    }

    public static int A(op3 op3Var, int i) {
        byte[] bArrF = op3Var.f();
        int iG = op3Var.g();
        int i2 = iG;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= iG + i) {
                return i;
            }
            if ((bArrF[i2] & Command.INFO_MAX_PACKET_SIZE) == 255 && bArrF[i3] == 0) {
                System.arraycopy(bArrF, i2 + 2, bArrF, i3, (i - (i2 - iG)) - 2);
                i--;
            }
            i2 = i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c A[PHI: r3
  0x007c: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0089, B:33:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    public static boolean B(op3 op3Var, int i, int i2, boolean z) {
        int iT;
        long jT;
        int iY;
        int i3;
        int iG = op3Var.g();
        while (true) {
            try {
                boolean z2 = true;
                if (op3Var.a() < i2) {
                    op3Var.f0(iG);
                    return true;
                }
                if (i >= 3) {
                    iT = op3Var.z();
                    jT = op3Var.S();
                    iY = op3Var.Y();
                } else {
                    iT = op3Var.T();
                    jT = op3Var.T();
                    iY = 0;
                }
                if (iT == 0 && jT == 0 && iY == 0) {
                    op3Var.f0(iG);
                    return true;
                }
                if (i == 4 && !z) {
                    if ((8421504 & jT) != 0) {
                        op3Var.f0(iG);
                        return false;
                    }
                    jT = (((jT >> 24) & 255) << 21) | (jT & 255) | (((jT >> 8) & 255) << 7) | (((jT >> 16) & 255) << 14);
                }
                if (i == 4) {
                    i3 = (iY & 64) != 0 ? 1 : 0;
                    if ((iY & 1) == 0) {
                        z2 = false;
                    }
                } else if (i == 3) {
                    i3 = (iY & 32) != 0 ? 1 : 0;
                    if ((iY & 128) == 0) {
                        z2 = false;
                    }
                } else {
                    i3 = 0;
                    z2 = false;
                }
                if (z2) {
                    i3 += 4;
                }
                if (jT < i3) {
                    op3Var.f0(iG);
                    return false;
                }
                if (op3Var.a() < jT) {
                    op3Var.f0(iG);
                    return false;
                }
                op3Var.g0((int) jT);
            } catch (Throwable th) {
                op3Var.f0(iG);
                throw th;
            }
        }
    }

    public static /* synthetic */ boolean c(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    public static byte[] d(byte[] bArr, int i, int i2) {
        return i2 <= i ? f85.f : Arrays.copyOfRange(bArr, i, i2);
    }

    public static ab f(op3 op3Var, int i, int i2) {
        int iZ;
        String strConcat;
        int iQ = op3Var.Q();
        Charset charsetW = w(iQ);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        op3Var.u(bArr, 0, i3);
        if (i2 == 2) {
            strConcat = "image/" + de.f(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(strConcat)) {
                strConcat = "image/jpeg";
            }
            iZ = 2;
        } else {
            iZ = z(bArr, 0);
            String strF = de.f(new String(bArr, 0, iZ, StandardCharsets.ISO_8859_1));
            strConcat = strF.indexOf(47) == -1 ? "image/".concat(strF) : strF;
        }
        int i4 = bArr[iZ + 1] & Command.INFO_MAX_PACKET_SIZE;
        int i5 = iZ + 2;
        int iY = y(bArr, i5, iQ);
        return new ab(strConcat, new String(bArr, i5, iY - i5, charsetW), i4, d(bArr, iY + v(iQ), i3));
    }

    public static iq g(op3 op3Var, int i, String str) {
        byte[] bArr = new byte[i];
        op3Var.u(bArr, 0, i);
        return new iq(str, bArr);
    }

    public static r90 h(op3 op3Var, int i, int i2, boolean z, int i3, r52$a r52_a) throws Throwable {
        int iG = op3Var.g();
        int iZ = z(op3Var.f(), iG);
        String str = new String(op3Var.f(), iG, iZ - iG, StandardCharsets.ISO_8859_1);
        op3Var.f0(iZ + 1);
        int iZ2 = op3Var.z();
        int iZ3 = op3Var.z();
        long jS = op3Var.S();
        if (jS == 4294967295L) {
            jS = -1;
        }
        long jS2 = op3Var.S();
        long j = jS2 == 4294967295L ? -1L : jS2;
        ArrayList arrayList = new ArrayList();
        int i4 = iG + i;
        while (op3Var.g() < i4) {
            s52 s52VarK = k(i2, op3Var, z, i3, r52_a);
            if (s52VarK != null) {
                arrayList.add(s52VarK);
            }
        }
        return new r90(str, iZ2, iZ3, jS, j, (s52[]) arrayList.toArray(new s52[0]));
    }

    public static s90 i(op3 op3Var, int i, int i2, boolean z, int i3, r52$a r52_a) throws Throwable {
        int iG = op3Var.g();
        int iZ = z(op3Var.f(), iG);
        String str = new String(op3Var.f(), iG, iZ - iG, StandardCharsets.ISO_8859_1);
        op3Var.f0(iZ + 1);
        int iQ = op3Var.Q();
        boolean z2 = (iQ & 2) != 0;
        boolean z3 = (iQ & 1) != 0;
        int iQ2 = op3Var.Q();
        String[] strArr = new String[iQ2];
        for (int i4 = 0; i4 < iQ2; i4++) {
            int iG2 = op3Var.g();
            int iZ2 = z(op3Var.f(), iG2);
            strArr[i4] = new String(op3Var.f(), iG2, iZ2 - iG2, StandardCharsets.ISO_8859_1);
            op3Var.f0(iZ2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = iG + i;
        while (op3Var.g() < i5) {
            s52 s52VarK = k(i2, op3Var, z, i3, r52_a);
            if (s52VarK != null) {
                arrayList.add(s52VarK);
            }
        }
        return new s90(str, z2, z3, strArr, (s52[]) arrayList.toArray(new s52[0]));
    }

    public static xf0 j(op3 op3Var, int i) {
        if (i < 4) {
            return null;
        }
        int iQ = op3Var.Q();
        Charset charsetW = w(iQ);
        byte[] bArr = new byte[3];
        op3Var.u(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        op3Var.u(bArr2, 0, i2);
        int iY = y(bArr2, 0, iQ);
        String str2 = new String(bArr2, 0, iY, charsetW);
        int iV = iY + v(iQ);
        return new xf0(str, str2, p(bArr2, iV, y(bArr2, iV, iQ), charsetW));
    }

    /* JADX WARN: Code duplicated, block: B:184:0x0237  */
    /* JADX WARN: Instruction removed from duplicated block: B:184:0x0237, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [s52] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24, types: [op3] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8, types: [op3] */
    /* JADX WARN: Type inference failed for: r1v9, types: [op3] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [int] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [int] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static s52 k(int i, op3 op3Var, boolean z, int i2, r52$a r52_a) throws Throwable {
        int iU;
        ?? r1;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ?? r8;
        Throwable th;
        ?? r2;
        int i3;
        ?? r9;
        ?? r3;
        ?? r12;
        ?? r10;
        s52 s52VarG;
        int i4 = i;
        op3 op3Var2 = op3Var;
        int iQ = op3Var2.Q();
        int iQ2 = op3Var2.Q();
        int iQ3 = op3Var2.Q();
        boolean z6 = false;
        int iQ4 = i4 >= 3 ? op3Var2.Q() : 0;
        if (i4 == 4) {
            iU = op3Var2.U();
            if (!z) {
                iU = (((iU >> 24) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) << 21) | (iU & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) | (((iU >> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) << 7) | (((iU >> 16) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) << 14);
            }
        } else {
            iU = i4 == 3 ? op3Var2.U() : op3Var2.T();
        }
        int iA = iU;
        int iY = i4 >= 3 ? op3Var2.Y() : 0;
        if (iQ == 0 && iQ2 == 0 && iQ3 == 0 && iQ4 == 0 && iA == 0 && iY == 0) {
            op3Var2.f0(op3Var2.j());
            return null;
        }
        int iG = op3Var2.g() + iA;
        if (iG > op3Var2.j()) {
            nn2.h("Id3Decoder", "Frame size exceeds remaining tag data");
            op3Var2.f0(op3Var2.j());
            return null;
        }
        if (r52_a != null) {
            boolean zA = r52_a.a(i4, iQ, iQ2, iQ3, iQ4);
            i4 = i4;
            r1 = iQ;
            iA = iQ2;
            if (!zA) {
                op3Var2.f0(iG);
                return null;
            }
        } else {
            iA = iQ2;
            r1 = iQ;
        }
        if (i4 == 3) {
            z2 = (iY & 128) != 0;
            z4 = (iY & 64) != 0;
            z3 = (iY & 32) != 0;
            z5 = false;
            z6 = z2;
        } else if (i4 == 4) {
            boolean z7 = (iY & 64) != 0;
            boolean z8 = (iY & 8) != 0;
            boolean z9 = (iY & 4) != 0;
            z5 = (iY & 2) != 0;
            z6 = (iY & 1) != 0;
            z3 = z7;
            z2 = z6;
            z6 = z8;
            z4 = z9;
        } else {
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
        }
        if (z6 || z4) {
            nn2.h("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            op3Var2.f0(iG);
            return null;
        }
        if (z3) {
            iA--;
            op3Var2.g0(1);
        }
        if (z2) {
            iA -= 4;
            op3Var2.g0(4);
        }
        if (z5) {
            iA = A(op3Var2, iA);
        }
        try {
            try {
                if (r1 == 84 && iA == 88 && iQ3 == 88 && (i4 == 2 || iQ4 == 88)) {
                    s52VarG = s(op3Var2, iA);
                } else if (r1 == 84) {
                    s52VarG = q(op3Var2, iA, x(i4, r1, iA, iQ3, iQ4));
                } else if (r1 == 87 && iA == 88 && iQ3 == 88 && (i4 == 2 || iQ4 == 88)) {
                    s52VarG = u(op3Var2, iA);
                } else if (r1 == 87) {
                    s52VarG = t(op3Var2, iA, x(i4, r1, iA, iQ3, iQ4));
                } else {
                    if (r1 != 80 || iA != 82 || iQ3 != 73 || iQ4 != 86) {
                        if (r1 == 71 && iA == 69 && iQ3 == 79 && (iQ4 == 66 || i4 == 2)) {
                            s52VarG = l(op3Var2, iA);
                        } else {
                            th = null;
                            try {
                                if (i4 != 2 ? r1 == 65 && iA == 80 && iQ3 == 73 && iQ4 == 67 : r1 == 80 && iA == 73 && iQ3 == 67) {
                                    s52VarG = f(op3Var2, iA, i4);
                                } else {
                                    if (r1 != 67 || iA != 79 || iQ3 != 77 || (iQ4 != 77 && i4 != 2)) {
                                        if (r1 == 67 && iA == 72 && iQ3 == 65 && iQ4 == 80) {
                                            r1 = r1;
                                            iA = iA;
                                            iQ4 = iQ4;
                                            iA = iA;
                                            i3 = iQ3;
                                            try {
                                                s52VarG = h(op3Var2, iA, i4, z, i2, r52_a);
                                                i4 = i;
                                                r1 = op3Var;
                                            } catch (Exception | OutOfMemoryError e) {
                                                e = e;
                                                i4 = i;
                                                r3 = op3Var;
                                                r9 = r1;
                                                r3.f0(iG);
                                                r12 = th;
                                                r10 = r9;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                r2 = op3Var;
                                                r2.f0(iG);
                                                throw th;
                                            }
                                        } else {
                                            r1 = r1;
                                            iA = iA;
                                            iQ4 = iQ4;
                                            iA = iA;
                                            i3 = iQ3;
                                            try {
                                                if (r1 == 67 && iA == 84 && i3 == 79 && iQ4 == 67) {
                                                    i4 = i;
                                                    op3 op3Var3 = op3Var;
                                                    s52VarG = i(op3Var3, iA, i4, z, i2, r52_a);
                                                    r1 = op3Var3;
                                                } else {
                                                    i4 = i;
                                                    op3 op3Var4 = op3Var;
                                                    if (r1 == 77 && iA == 76 && i3 == 76 && iQ4 == 84) {
                                                        s52VarG = n(op3Var4, iA);
                                                        r1 = op3Var4;
                                                    } else {
                                                        s52VarG = g(op3Var4, iA, x(i4, r1, iA, i3, iQ4));
                                                        r1 = op3Var4;
                                                    }
                                                }
                                            } catch (Exception | OutOfMemoryError e2) {
                                                e = e2;
                                                r3 = r1;
                                                r9 = r1;
                                                r3.f0(iG);
                                                r12 = th;
                                                r10 = r9;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                r2 = r1;
                                                r2.f0(iG);
                                                throw th;
                                            }
                                        }
                                        if (r12 == 0) {
                                            nn2.i("Id3Decoder", "Failed to decode frame: id=" + x(i4, r10, iA, i3, iQ4) + ", frameSize=" + iA, e);
                                        }
                                        return r12;
                                    }
                                    s52VarG = j(op3Var2, iA);
                                }
                                r1 = op3Var2;
                                iA = iA;
                                r1 = r1;
                                i3 = iQ3;
                            } catch (Exception | OutOfMemoryError e3) {
                                e = e3;
                                r8 = r1;
                                iA = iA;
                                i3 = iQ3;
                                r3 = op3Var2;
                                r9 = r8;
                                r3.f0(iG);
                                r12 = th;
                                r10 = r9;
                                if (r12 == 0) {
                                    nn2.i("Id3Decoder", "Failed to decode frame: id=" + x(i4, r10, iA, i3, iQ4) + ", frameSize=" + iA, e);
                                }
                                return r12;
                            }
                        }
                        r1.f0(iG);
                        r12 = s52VarG;
                        e = th;
                        r10 = r1;
                        if (r12 == 0) {
                            nn2.i("Id3Decoder", "Failed to decode frame: id=" + x(i4, r10, iA, i3, iQ4) + ", frameSize=" + iA, e);
                        }
                        return r12;
                    }
                    s52VarG = o(op3Var2, iA);
                }
                r1 = op3Var2;
                iA = iA;
                th = null;
                r1 = r1;
                i3 = iQ3;
                r1.f0(iG);
                r12 = s52VarG;
                e = th;
                r10 = r1;
            } catch (Throwable th4) {
                th = th4;
                r2 = op3Var2;
            }
        } catch (Exception | OutOfMemoryError e4) {
            e = e4;
            r8 = r1;
            iA = iA;
            th = null;
        }
        if (r12 == 0) {
            nn2.i("Id3Decoder", "Failed to decode frame: id=" + x(i4, r10, iA, i3, iQ4) + ", frameSize=" + iA, e);
        }
        return r12;
    }

    public static gx1 l(op3 op3Var, int i) {
        int iQ = op3Var.Q();
        Charset charsetW = w(iQ);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        op3Var.u(bArr, 0, i2);
        int iZ = z(bArr, 0);
        String strP = vz2.p(new String(bArr, 0, iZ, StandardCharsets.ISO_8859_1));
        int i3 = iZ + 1;
        int iY = y(bArr, i3, iQ);
        String strP2 = p(bArr, i3, iY, charsetW);
        int iV = iY + v(iQ);
        int iY2 = y(bArr, iV, iQ);
        return new gx1(strP, strP2, p(bArr, iV, iY2, charsetW), d(bArr, iY2 + v(iQ), i2));
    }

    public static r52$b m(op3 op3Var) {
        if (op3Var.a() < 10) {
            nn2.h("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iT = op3Var.T();
        if (iT != 4801587) {
            nn2.h("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(iT))));
            return null;
        }
        int iQ = op3Var.Q();
        op3Var.g0(1);
        int iQ2 = op3Var.Q();
        int iP = op3Var.P();
        if (iQ == 2) {
            if ((iQ2 & 64) != 0) {
                nn2.h("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iQ == 3) {
            if ((iQ2 & 64) != 0) {
                int iZ = op3Var.z();
                op3Var.g0(iZ);
                iP -= iZ + 4;
            }
        } else {
            if (iQ != 4) {
                nn2.h("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iQ);
                return null;
            }
            if ((iQ2 & 64) != 0) {
                int iP2 = op3Var.P();
                op3Var.g0(iP2 - 4);
                iP -= iP2;
            }
            if ((iQ2 & 16) != 0) {
                iP -= 10;
            }
        }
        return new r52$b(iQ, iQ < 4 && (iQ2 & 128) != 0, iP);
    }

    public static b03 n(op3 op3Var, int i) {
        int iY = op3Var.Y();
        int iT = op3Var.T();
        int iT2 = op3Var.T();
        int iQ = op3Var.Q();
        int iQ2 = op3Var.Q();
        np3 np3Var = new np3();
        np3Var.m(op3Var);
        int i2 = ((i - 10) * 8) / (iQ + iQ2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int iH = np3Var.h(iQ);
            int iH2 = np3Var.h(iQ2);
            iArr[i3] = iH;
            iArr2[i3] = iH2;
        }
        return new b03(iY, iT, iT2, iArr, iArr2);
    }

    public static qx3 o(op3 op3Var, int i) {
        byte[] bArr = new byte[i];
        op3Var.u(bArr, 0, i);
        int iZ = z(bArr, 0);
        return new qx3(new String(bArr, 0, iZ, StandardCharsets.ISO_8859_1), d(bArr, iZ + 1, i));
    }

    public static String p(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    public static mx4 q(op3 op3Var, int i, String str) {
        if (i < 1) {
            return null;
        }
        int iQ = op3Var.Q();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        op3Var.u(bArr, 0, i2);
        return new mx4(str, null, r(bArr, iQ, 0));
    }

    public static p r(byte[] bArr, int i, int i2) {
        if (i2 >= bArr.length) {
            return p.of("");
        }
        p$a p_aBuilder = p.builder();
        int iY = y(bArr, i2, i);
        while (i2 < iY) {
            p_aBuilder.j(new String(bArr, i2, iY - i2, w(i)));
            i2 = v(i) + iY;
            iY = y(bArr, i2, i);
        }
        p pVarN = p_aBuilder.n();
        return pVarN.isEmpty() ? p.of("") : pVarN;
    }

    public static mx4 s(op3 op3Var, int i) {
        if (i < 1) {
            return null;
        }
        int iQ = op3Var.Q();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        op3Var.u(bArr, 0, i2);
        int iY = y(bArr, 0, iQ);
        return new mx4("TXXX", new String(bArr, 0, iY, w(iQ)), r(bArr, iQ, iY + v(iQ)));
    }

    public static y65 t(op3 op3Var, int i, String str) {
        byte[] bArr = new byte[i];
        op3Var.u(bArr, 0, i);
        return new y65(str, null, new String(bArr, 0, z(bArr, 0), StandardCharsets.ISO_8859_1));
    }

    public static y65 u(op3 op3Var, int i) {
        if (i < 1) {
            return null;
        }
        int iQ = op3Var.Q();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        op3Var.u(bArr, 0, i2);
        int iY = y(bArr, 0, iQ);
        String str = new String(bArr, 0, iY, w(iQ));
        int iV = iY + v(iQ);
        return new y65("WXXX", str, p(bArr, iV, z(bArr, iV), StandardCharsets.ISO_8859_1));
    }

    public static int v(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    public static Charset w(int i) {
        if (i == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i != 2) {
            return i != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8;
        }
        return StandardCharsets.UTF_16BE;
    }

    public static String x(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    public static int y(byte[] bArr, int i, int i2) {
        int iZ = z(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return iZ;
        }
        while (iZ < bArr.length - 1) {
            if ((iZ - i) % 2 == 0 && bArr[iZ + 1] == 0) {
                return iZ;
            }
            iZ = z(bArr, iZ + 1);
        }
        return bArr.length;
    }

    public static int z(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    @Override // defpackage.xh4
    public wx2 b(ey2 ey2Var, ByteBuffer byteBuffer) {
        return e(byteBuffer.array(), byteBuffer.limit());
    }

    public wx2 e(byte[] bArr, int i) throws Throwable {
        ArrayList arrayList = new ArrayList();
        op3 op3Var = new op3(bArr, i);
        r52$b r52_bM = m(op3Var);
        if (r52_bM == null) {
            return null;
        }
        int iG = op3Var.g();
        int i2 = r52$b.a(r52_bM) == 2 ? 6 : 10;
        int iB = r52$b.b(r52_bM);
        if (r52$b.c(r52_bM)) {
            iB = A(op3Var, r52$b.b(r52_bM));
        }
        op3Var.e0(iG + iB);
        boolean z = false;
        if (!B(op3Var, r52$b.a(r52_bM), i2, false)) {
            if (r52$b.a(r52_bM) != 4 || !B(op3Var, 4, i2, true)) {
                nn2.h("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + r52$b.a(r52_bM));
                return null;
            }
            z = true;
        }
        while (op3Var.a() >= i2) {
            s52 s52VarK = k(r52$b.a(r52_bM), op3Var, z, i2, this.a);
            if (s52VarK != null) {
                arrayList.add(s52VarK);
            }
        }
        return new wx2(arrayList);
    }

    public r52() {
        this(null);
    }
}
