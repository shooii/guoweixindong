package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map$Entry;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ny3 {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static void A(byte[] bArr, int i, int i2, g11 g11Var) {
        int iM = m(i, i2, g11Var.g);
        int i3 = iM / 8;
        bArr[i3] = (byte) ((1 << (iM % 8)) | bArr[i3]);
    }

    public static void B(InputStream inputStream) {
        j81.h(inputStream);
        int iJ = j81.j(inputStream);
        if (iJ == 6 || iJ == 7) {
            return;
        }
        while (iJ > 0) {
            j81.j(inputStream);
            for (int iJ2 = j81.j(inputStream); iJ2 > 0; iJ2--) {
                j81.h(inputStream);
            }
            iJ--;
        }
    }

    public static boolean C(OutputStream outputStream, byte[] bArr, g11[] g11VarArr) throws IOException {
        if (Arrays.equals(bArr, oy3.a)) {
            P(outputStream, g11VarArr);
            return true;
        }
        if (Arrays.equals(bArr, oy3.b)) {
            O(outputStream, g11VarArr);
            return true;
        }
        if (Arrays.equals(bArr, oy3.d)) {
            M(outputStream, g11VarArr);
            return true;
        }
        if (Arrays.equals(bArr, oy3.c)) {
            N(outputStream, g11VarArr);
            return true;
        }
        if (!Arrays.equals(bArr, oy3.e)) {
            return false;
        }
        L(outputStream, g11VarArr);
        return true;
    }

    public static void D(OutputStream outputStream, g11 g11Var) throws IOException {
        int[] iArr = g11Var.h;
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = iArr[i];
            j81.p(outputStream, i3 - i2);
            i++;
            i2 = i3;
        }
    }

    public static sh5 E(g11[] g11VarArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            j81.p(byteArrayOutputStream, g11VarArr.length);
            int i = 2;
            for (g11 g11Var : g11VarArr) {
                j81.q(byteArrayOutputStream, g11Var.c);
                j81.q(byteArrayOutputStream, g11Var.d);
                j81.q(byteArrayOutputStream, g11Var.g);
                String strJ = j(g11Var.a, g11Var.b, oy3.a);
                int iK = j81.k(strJ);
                j81.p(byteArrayOutputStream, iK);
                i = i + 14 + iK;
                j81.n(byteArrayOutputStream, strJ);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i == byteArray.length) {
                sh5 sh5Var = new sh5(jp1.DEX_FILES, i, byteArray, false);
                byteArrayOutputStream.close();
                return sh5Var;
            }
            throw j81.c("Expected size " + i + ", does not match actual size " + byteArray.length);
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void F(OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(a);
        outputStream.write(bArr);
    }

    public static void G(OutputStream outputStream, g11 g11Var) throws IOException {
        K(outputStream, g11Var);
        D(outputStream, g11Var);
        I(outputStream, g11Var);
    }

    public static void H(OutputStream outputStream, g11 g11Var, String str) throws IOException {
        j81.p(outputStream, j81.k(str));
        j81.p(outputStream, g11Var.e);
        j81.q(outputStream, g11Var.f);
        j81.q(outputStream, g11Var.c);
        j81.q(outputStream, g11Var.g);
        j81.n(outputStream, str);
    }

    public static void I(OutputStream outputStream, g11 g11Var) throws IOException {
        byte[] bArr = new byte[k(g11Var.g)];
        for (Map$Entry map$Entry : g11Var.i.entrySet()) {
            int iIntValue = ((Integer) map$Entry.getKey()).intValue();
            int iIntValue2 = ((Integer) map$Entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                A(bArr, 2, iIntValue, g11Var);
            }
            if ((iIntValue2 & 4) != 0) {
                A(bArr, 4, iIntValue, g11Var);
            }
        }
        outputStream.write(bArr);
    }

    public static void J(OutputStream outputStream, int i, g11 g11Var) throws IOException {
        byte[] bArr = new byte[l(i, g11Var.g)];
        for (Map$Entry map$Entry : g11Var.i.entrySet()) {
            int iIntValue = ((Integer) map$Entry.getKey()).intValue();
            int iIntValue2 = ((Integer) map$Entry.getValue()).intValue();
            int i2 = 0;
            for (int i3 = 1; i3 <= 4; i3 <<= 1) {
                if (i3 != 1 && (i3 & i) != 0) {
                    if ((i3 & iIntValue2) == i3) {
                        int i4 = (g11Var.g * i2) + iIntValue;
                        int i5 = i4 / 8;
                        bArr[i5] = (byte) ((1 << (i4 % 8)) | bArr[i5]);
                    }
                    i2++;
                }
            }
        }
        outputStream.write(bArr);
    }

    public static void K(OutputStream outputStream, g11 g11Var) throws IOException {
        int i = 0;
        for (Map$Entry map$Entry : g11Var.i.entrySet()) {
            int iIntValue = ((Integer) map$Entry.getKey()).intValue();
            if ((((Integer) map$Entry.getValue()).intValue() & 1) != 0) {
                j81.p(outputStream, iIntValue - i);
                j81.p(outputStream, 0);
                i = iIntValue;
            }
        }
    }

    public static void L(OutputStream outputStream, g11[] g11VarArr) throws IOException {
        j81.p(outputStream, g11VarArr.length);
        for (g11 g11Var : g11VarArr) {
            String strJ = j(g11Var.a, g11Var.b, oy3.e);
            j81.p(outputStream, j81.k(strJ));
            j81.p(outputStream, g11Var.i.size());
            j81.p(outputStream, g11Var.h.length);
            j81.q(outputStream, g11Var.c);
            j81.n(outputStream, strJ);
            Iterator it = g11Var.i.keySet().iterator();
            while (it.hasNext()) {
                j81.p(outputStream, ((Integer) it.next()).intValue());
            }
            for (int i : g11Var.h) {
                j81.p(outputStream, i);
            }
        }
    }

    public static void M(OutputStream outputStream, g11[] g11VarArr) throws IOException {
        j81.r(outputStream, g11VarArr.length);
        for (g11 g11Var : g11VarArr) {
            int size = g11Var.i.size() * 4;
            String strJ = j(g11Var.a, g11Var.b, oy3.d);
            j81.p(outputStream, j81.k(strJ));
            j81.p(outputStream, g11Var.h.length);
            j81.q(outputStream, size);
            j81.q(outputStream, g11Var.c);
            j81.n(outputStream, strJ);
            Iterator it = g11Var.i.keySet().iterator();
            while (it.hasNext()) {
                j81.p(outputStream, ((Integer) it.next()).intValue());
                j81.p(outputStream, 0);
            }
            for (int i : g11Var.h) {
                j81.p(outputStream, i);
            }
        }
    }

    public static void N(OutputStream outputStream, g11[] g11VarArr) throws IOException {
        byte[] bArrB = b(g11VarArr, oy3.c);
        j81.r(outputStream, g11VarArr.length);
        j81.m(outputStream, bArrB);
    }

    public static void O(OutputStream outputStream, g11[] g11VarArr) throws IOException {
        byte[] bArrB = b(g11VarArr, oy3.b);
        j81.r(outputStream, g11VarArr.length);
        j81.m(outputStream, bArrB);
    }

    public static void P(OutputStream outputStream, g11[] g11VarArr) throws IOException {
        Q(outputStream, g11VarArr);
    }

    public static void Q(OutputStream outputStream, g11[] g11VarArr) throws IOException {
        int length;
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList.add(E(g11VarArr));
        arrayList.add(c(g11VarArr));
        arrayList.add(d(g11VarArr));
        long length2 = ((long) oy3.a.length) + ((long) a.length) + 4 + ((long) (arrayList.size() * 16));
        j81.q(outputStream, arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            sh5 sh5Var = (sh5) arrayList.get(i);
            j81.q(outputStream, sh5Var.a.getValue());
            j81.q(outputStream, length2);
            boolean z = sh5Var.d;
            byte[] bArr = sh5Var.c;
            if (z) {
                long length3 = bArr.length;
                byte[] bArrB = j81.b(bArr);
                arrayList2.add(bArrB);
                j81.q(outputStream, bArrB.length);
                j81.q(outputStream, length3);
                length = bArrB.length;
            } else {
                arrayList2.add(bArr);
                j81.q(outputStream, sh5Var.c.length);
                j81.q(outputStream, 0L);
                length = sh5Var.c.length;
            }
            length2 += (long) length;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            outputStream.write((byte[]) arrayList2.get(i2));
        }
    }

    public static int a(g11 g11Var) {
        Iterator it = g11Var.i.entrySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue |= ((Integer) ((Map$Entry) it.next()).getValue()).intValue();
        }
        return iIntValue;
    }

    public static byte[] b(g11[] g11VarArr, byte[] bArr) throws IOException {
        int i = 0;
        int iK = 0;
        for (g11 g11Var : g11VarArr) {
            iK += j81.k(j(g11Var.a, g11Var.b, bArr)) + 16 + (g11Var.e * 2) + g11Var.f + k(g11Var.g);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(iK);
        if (Arrays.equals(bArr, oy3.c)) {
            int length = g11VarArr.length;
            while (i < length) {
                g11 g11Var2 = g11VarArr[i];
                H(byteArrayOutputStream, g11Var2, j(g11Var2.a, g11Var2.b, bArr));
                G(byteArrayOutputStream, g11Var2);
                i++;
            }
        } else {
            for (g11 g11Var3 : g11VarArr) {
                H(byteArrayOutputStream, g11Var3, j(g11Var3.a, g11Var3.b, bArr));
            }
            int length2 = g11VarArr.length;
            while (i < length2) {
                G(byteArrayOutputStream, g11VarArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == iK) {
            return byteArrayOutputStream.toByteArray();
        }
        throw j81.c("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + iK);
    }

    public static sh5 c(g11[] g11VarArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        for (int i2 = 0; i2 < g11VarArr.length; i2++) {
            try {
                g11 g11Var = g11VarArr[i2];
                j81.p(byteArrayOutputStream, i2);
                j81.p(byteArrayOutputStream, g11Var.e);
                i = i + 4 + (g11Var.e * 2);
                D(byteArrayOutputStream, g11Var);
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i == byteArray.length) {
            sh5 sh5Var = new sh5(jp1.CLASSES, i, byteArray, true);
            byteArrayOutputStream.close();
            return sh5Var;
        }
        throw j81.c("Expected size " + i + ", does not match actual size " + byteArray.length);
    }

    public static sh5 d(g11[] g11VarArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        for (int i2 = 0; i2 < g11VarArr.length; i2++) {
            try {
                g11 g11Var = g11VarArr[i2];
                int iA = a(g11Var);
                byte[] bArrE = e(iA, g11Var);
                byte[] bArrF = f(g11Var);
                j81.p(byteArrayOutputStream, i2);
                int length = bArrE.length + 2 + bArrF.length;
                j81.q(byteArrayOutputStream, length);
                j81.p(byteArrayOutputStream, iA);
                byteArrayOutputStream.write(bArrE);
                byteArrayOutputStream.write(bArrF);
                i = i + 6 + length;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i == byteArray.length) {
            sh5 sh5Var = new sh5(jp1.METHODS, i, byteArray, true);
            byteArrayOutputStream.close();
            return sh5Var;
        }
        throw j81.c("Expected size " + i + ", does not match actual size " + byteArray.length);
    }

    public static byte[] e(int i, g11 g11Var) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            J(byteArrayOutputStream, i, g11Var);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static byte[] f(g11 g11Var) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            K(byteArrayOutputStream, g11Var);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static String g(String str, String str2) {
        if ("!".equals(str2)) {
            return str.replace(":", "!");
        }
        return ":".equals(str2) ? str.replace("!", ":") : str;
    }

    public static String h(String str) {
        int iIndexOf = str.indexOf("!");
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(":");
        }
        return iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
    }

    public static g11 i(g11[] g11VarArr, String str) {
        if (g11VarArr.length <= 0) {
            return null;
        }
        String strH = h(str);
        for (int i = 0; i < g11VarArr.length; i++) {
            if (g11VarArr[i].b.equals(strH)) {
                return g11VarArr[i];
            }
        }
        return null;
    }

    public static String j(String str, String str2, byte[] bArr) {
        String strA = oy3.a(bArr);
        if (str.length() <= 0) {
            return g(str2, strA);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            return g(str2, strA);
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        return str + oy3.a(bArr) + str2;
    }

    public static int k(int i) {
        return z(i * 2) / 8;
    }

    public static int l(int i, int i2) {
        return z(Integer.bitCount(i & (-2)) * i2) / 8;
    }

    public static int m(int i, int i2, int i3) {
        if (i == 1) {
            throw j81.c("HOT methods are not stored in the bitmap");
        }
        if (i == 2) {
            return i2;
        }
        if (i == 4) {
            return i2 + i3;
        }
        throw j81.c("Unexpected flag: " + i);
    }

    public static int[] n(InputStream inputStream, int i) {
        int[] iArr = new int[i];
        int iH = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iH += j81.h(inputStream);
            iArr[i2] = iH;
        }
        return iArr;
    }

    public static int o(BitSet bitSet, int i, int i2) {
        int i3 = bitSet.get(m(2, i, i2)) ? 2 : 0;
        return bitSet.get(m(4, i, i2)) ? i3 | 4 : i3;
    }

    public static byte[] p(InputStream inputStream, byte[] bArr) {
        if (Arrays.equals(bArr, j81.d(inputStream, bArr.length))) {
            return j81.d(inputStream, oy3.b.length);
        }
        throw j81.c("Invalid magic");
    }

    public static void q(InputStream inputStream, g11 g11Var) {
        int iAvailable = inputStream.available() - g11Var.f;
        int iH = 0;
        while (inputStream.available() > iAvailable) {
            iH += j81.h(inputStream);
            g11Var.i.put(Integer.valueOf(iH), 1);
            for (int iH2 = j81.h(inputStream); iH2 > 0; iH2--) {
                B(inputStream);
            }
        }
        if (inputStream.available() != iAvailable) {
            throw j81.c("Read too much data during profile line parse");
        }
    }

    public static g11[] r(InputStream inputStream, byte[] bArr, byte[] bArr2, g11[] g11VarArr) {
        if (Arrays.equals(bArr, oy3.f)) {
            if (Arrays.equals(oy3.a, bArr2)) {
                throw j81.c("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            return s(inputStream, bArr, g11VarArr);
        }
        if (Arrays.equals(bArr, oy3.g)) {
            return u(inputStream, bArr2, g11VarArr);
        }
        throw j81.c("Unsupported meta version");
    }

    public static g11[] s(InputStream inputStream, byte[] bArr, g11[] g11VarArr) throws IOException {
        if (!Arrays.equals(bArr, oy3.f)) {
            throw j81.c("Unsupported meta version");
        }
        int iJ = j81.j(inputStream);
        byte[] bArrE = j81.e(inputStream, (int) j81.i(inputStream), (int) j81.i(inputStream));
        if (inputStream.read() > 0) {
            throw j81.c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            g11[] g11VarArrT = t(byteArrayInputStream, iJ, g11VarArr);
            byteArrayInputStream.close();
            return g11VarArrT;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static g11[] t(InputStream inputStream, int i, g11[] g11VarArr) {
        if (inputStream.available() == 0) {
            return new g11[0];
        }
        if (i != g11VarArr.length) {
            throw j81.c("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iH = j81.h(inputStream);
            iArr[i2] = j81.h(inputStream);
            strArr[i2] = j81.f(inputStream, iH);
        }
        for (int i3 = 0; i3 < i; i3++) {
            g11 g11Var = g11VarArr[i3];
            if (!g11Var.b.equals(strArr[i3])) {
                throw j81.c("Order of dexfiles in metadata did not match baseline");
            }
            int i4 = iArr[i3];
            g11Var.e = i4;
            g11Var.h = n(inputStream, i4);
        }
        return g11VarArr;
    }

    public static g11[] u(InputStream inputStream, byte[] bArr, g11[] g11VarArr) throws IOException {
        int iH = j81.h(inputStream);
        byte[] bArrE = j81.e(inputStream, (int) j81.i(inputStream), (int) j81.i(inputStream));
        if (inputStream.read() > 0) {
            throw j81.c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            g11[] g11VarArrV = v(byteArrayInputStream, bArr, iH, g11VarArr);
            byteArrayInputStream.close();
            return g11VarArrV;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static g11[] v(InputStream inputStream, byte[] bArr, int i, g11[] g11VarArr) {
        if (inputStream.available() == 0) {
            return new g11[0];
        }
        if (i != g11VarArr.length) {
            throw j81.c("Mismatched number of dex files found in metadata");
        }
        for (int i2 = 0; i2 < i; i2++) {
            j81.h(inputStream);
            String strF = j81.f(inputStream, j81.h(inputStream));
            long jI = j81.i(inputStream);
            int iH = j81.h(inputStream);
            g11 g11VarI = i(g11VarArr, strF);
            if (g11VarI == null) {
                throw j81.c("Missing profile key: " + strF);
            }
            g11VarI.d = jI;
            int[] iArrN = n(inputStream, iH);
            if (Arrays.equals(bArr, oy3.e)) {
                g11VarI.e = iH;
                g11VarI.h = iArrN;
            }
        }
        return g11VarArr;
    }

    public static void w(InputStream inputStream, g11 g11Var) {
        BitSet bitSetValueOf = BitSet.valueOf(j81.d(inputStream, j81.a(g11Var.g * 2)));
        int i = 0;
        while (true) {
            int i2 = g11Var.g;
            if (i >= i2) {
                return;
            }
            int iO = o(bitSetValueOf, i, i2);
            if (iO != 0) {
                Integer num = (Integer) g11Var.i.get(Integer.valueOf(i));
                if (num == null) {
                    num = 0;
                }
                g11Var.i.put(Integer.valueOf(i), Integer.valueOf(iO | num.intValue()));
            }
            i++;
        }
    }

    public static g11[] x(InputStream inputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, oy3.b)) {
            throw j81.c("Unsupported version");
        }
        int iJ = j81.j(inputStream);
        byte[] bArrE = j81.e(inputStream, (int) j81.i(inputStream), (int) j81.i(inputStream));
        if (inputStream.read() > 0) {
            throw j81.c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            g11[] g11VarArrY = y(byteArrayInputStream, str, iJ);
            byteArrayInputStream.close();
            return g11VarArrY;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static g11[] y(InputStream inputStream, String str, int i) {
        if (inputStream.available() == 0) {
            return new g11[0];
        }
        g11[] g11VarArr = new g11[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iH = j81.h(inputStream);
            int iH2 = j81.h(inputStream);
            g11VarArr[i2] = new g11(str, j81.f(inputStream, iH), j81.i(inputStream), 0L, iH2, (int) j81.i(inputStream), (int) j81.i(inputStream), new int[iH2], new TreeMap());
        }
        for (int i3 = 0; i3 < i; i3++) {
            g11 g11Var = g11VarArr[i3];
            q(inputStream, g11Var);
            g11Var.h = n(inputStream, g11Var.e);
            w(inputStream, g11Var);
        }
        return g11VarArr;
    }

    public static int z(int i) {
        return (i + 7) & (-8);
    }
}
