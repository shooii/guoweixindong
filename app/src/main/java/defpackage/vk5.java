package defpackage;

import android.content.res.AssetFileDescriptor$AutoCloseInputStream;
import com.umeng.analytics.pro.bc;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map$Entry;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class vk5 implements Closeable {
    public static final Pattern o = Pattern.compile("[a-z0-9_-]{1,120}");
    public static final Charset p = Charset.forName("US-ASCII");
    public static final Charset q = Charset.forName("UTF-8");
    public static final ThreadFactory r;
    public static ThreadPoolExecutor s;
    public static final OutputStream t;
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public long f;
    public Writer i;
    public int l;
    public long h = 0;
    public int j = 1000;
    public final LinkedHashMap k = new LinkedHashMap(0, 0.75f, true);
    public long m = 0;
    public final Callable n = new vk5$b(this);
    public final int e = 1;
    public final int g = 1;

    static {
        vk5$a vk5_a = new vk5$a();
        r = vk5_a;
        s = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), vk5_a);
        t = new vk5$c();
    }

    public vk5(File file, long j) {
        this.a = file;
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
        this.d = new File(file, "journal.bkp");
        this.f = j;
    }

    public static void R(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static void S(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void T(File file, File file2, boolean z) throws IOException {
        if (z) {
            S(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public static /* synthetic */ void W(vk5 vk5Var) {
        vk5Var.p0();
    }

    public static void X(File file) throws IOException {
        String strConcat;
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    X(file2);
                }
                if (!file2.delete()) {
                    strConcat = "failed to delete file: ".concat(String.valueOf(file2));
                }
            }
            return;
        }
        strConcat = "not a readable directory: ".concat(String.valueOf(file));
        sk5.a(strConcat);
    }

    public static /* synthetic */ boolean Z(vk5 vk5Var) {
        return vk5Var.n0();
    }

    public static vk5 b(File file, long j) throws IOException {
        if (j <= 0) {
            xm5.a("maxSize <= 0");
            return null;
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                T(file2, file3, false);
            }
        }
        vk5 vk5Var = new vk5(file, j);
        if (vk5Var.b.exists()) {
            try {
                vk5Var.k0();
                vk5Var.l0();
                vk5Var.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(vk5Var.b, true), p));
                return vk5Var;
            } catch (Throwable unused) {
                vk5Var.c0();
            }
        }
        file.mkdirs();
        vk5 vk5Var2 = new vk5(file, j);
        vk5Var2.m0();
        return vk5Var2;
    }

    public static /* synthetic */ void d0(vk5 vk5Var) {
        vk5Var.m0();
    }

    public static /* synthetic */ Writer e(vk5 vk5Var) {
        return vk5Var.i;
    }

    public static /* synthetic */ int e0(vk5 vk5Var) {
        vk5Var.l = 0;
        return 0;
    }

    public static /* synthetic */ OutputStream f0() {
        return t;
    }

    public static void g0(String str) {
        if (o.matcher(str).matches()) {
            return;
        }
        tk5.a("keys must match regex [a-z0-9_-]{1,120}: \"", str, "\"");
    }

    public static /* synthetic */ int h0(vk5 vk5Var) {
        return vk5Var.g;
    }

    public static void i() {
        ThreadPoolExecutor threadPoolExecutor = s;
        if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
            return;
        }
        s.shutdown();
    }

    public static ThreadPoolExecutor i0() {
        try {
            ThreadPoolExecutor threadPoolExecutor = s;
            if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
                s = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(bc.e), r);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return s;
    }

    public static /* synthetic */ File j0(vk5 vk5Var) {
        return vk5Var.a;
    }

    public static /* synthetic */ void l(vk5 vk5Var, vk5$d vk5_d, boolean z) {
        vk5Var.k(vk5_d, z);
    }

    public final vk5$d U(String str) {
        return b0(str);
    }

    public final File V() {
        return this.a;
    }

    public final synchronized void Y() {
        o0();
        p0();
        this.i.flush();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized vk5$e a(String str) throws Throwable {
        Closeable fileInputStream;
        Throwable th;
        AssetFileDescriptor$AutoCloseInputStream assetFileDescriptor$AutoCloseInputStream;
        try {
            o0();
            g0(str);
            vk5$f vk5_f = (vk5$f) this.k.get(str);
            if (vk5_f == null) {
                return null;
            }
            if (!vk5$f.l(vk5_f)) {
                return null;
            }
            InputStream[] inputStreamArr = new InputStream[this.g];
            for (int i = 0; i < this.g; i++) {
                try {
                    try {
                        try {
                            fileInputStream = new FileInputStream(vk5_f.c(i));
                            inputStreamArr[i] = fileInputStream;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = this;
                        }
                    } catch (FileNotFoundException unused) {
                        for (int i2 = 0; i2 < this.g && (assetFileDescriptor$AutoCloseInputStream = inputStreamArr[i2]) != 0; i2++) {
                            R(assetFileDescriptor$AutoCloseInputStream);
                        }
                        return null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                }
            }
            this.l++;
            this.i.append((CharSequence) ("READ " + str + '\n'));
            if (n0()) {
                i0().submit(this.n);
            }
            return new vk5$e(this, str, vk5$f.m(vk5_f), inputStreamArr, vk5$f.j(vk5_f), (byte) 0);
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = this;
        }
        th = th;
        throw th;
    }

    public final synchronized boolean a0(String str) {
        try {
            o0();
            g0(str);
            vk5$f vk5_f = (vk5$f) this.k.get(str);
            if (vk5_f != null && vk5$f.h(vk5_f) == null) {
                for (int i = 0; i < this.g; i++) {
                    File fileC = vk5_f.c(i);
                    if (fileC.exists() && !fileC.delete()) {
                        throw new IOException("failed to delete ".concat(String.valueOf(fileC)));
                    }
                    this.h -= vk5$f.j(vk5_f)[i];
                    vk5$f.j(vk5_f)[i] = 0;
                }
                this.l++;
                this.i.append((CharSequence) ("REMOVE " + str + '\n'));
                this.k.remove(str);
                if (n0()) {
                    i0().submit(this.n);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized vk5$d b0(String str) {
        try {
            o0();
            g0(str);
            vk5$f vk5_f = (vk5$f) this.k.get(str);
            if (vk5_f == null) {
                vk5_f = new vk5$f(this, str, (byte) 0);
                this.k.put(str, vk5_f);
            } else if (vk5$f.h(vk5_f) != null) {
                return null;
            }
            vk5$d vk5_d = new vk5$d(this, vk5_f, (byte) 0);
            vk5$f.b(vk5_f, vk5_d);
            this.i.write("DIRTY " + str + '\n');
            this.i.flush();
            return vk5_d;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c0() throws IOException {
        close();
        X(this.a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.i == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.k.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                vk5$f vk5_f = (vk5$f) obj;
                if (vk5$f.h(vk5_f) != null) {
                    vk5$f.h(vk5_f).e();
                }
            }
            p0();
            this.i.close();
            this.i = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0004 A[PHI: r0
  0x0004: PHI (r0v2 int) = (r0v0 int), (r0v1 int) binds: [B:3:0x0002, B:6:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    public final void j(int i) {
        int i2 = 10;
        if (i < 10) {
            i = i2;
        } else {
            i2 = 10000;
            if (i > 10000) {
                i = i2;
            }
        }
        this.j = i;
    }

    public final synchronized void k(vk5$d vk5_d, boolean z) {
        vk5$f vk5_fA = vk5$d.a(vk5_d);
        if (vk5$f.h(vk5_fA) != vk5_d) {
            throw new IllegalStateException();
        }
        if (z && !vk5$f.l(vk5_fA)) {
            for (int i = 0; i < this.g; i++) {
                if (!vk5$d.d(vk5_d)[i]) {
                    vk5_d.e();
                    throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i)));
                }
                if (!vk5_fA.i(i).exists()) {
                    vk5_d.e();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.g; i2++) {
            File fileI = vk5_fA.i(i2);
            if (!z) {
                S(fileI);
            } else if (fileI.exists()) {
                File fileC = vk5_fA.c(i2);
                fileI.renameTo(fileC);
                long j = vk5$f.j(vk5_fA)[i2];
                long length = fileC.length();
                vk5$f.j(vk5_fA)[i2] = length;
                this.h = (this.h - j) + length;
            }
        }
        this.l++;
        vk5$f.b(vk5_fA, null);
        if (vk5$f.l(vk5_fA) || z) {
            vk5$f.g(vk5_fA);
            this.i.write("CLEAN " + vk5$f.k(vk5_fA) + vk5_fA.e() + '\n');
            if (z) {
                long j2 = this.m;
                this.m = 1 + j2;
                vk5$f.a(vk5_fA, j2);
            }
        } else {
            this.k.remove(vk5$f.k(vk5_fA));
            this.i.write("REMOVE " + vk5$f.k(vk5_fA) + '\n');
        }
        this.i.flush();
        if (this.h > this.f || n0()) {
            i0().submit(this.n);
        }
    }

    public final void k0() {
        String strSubstring;
        yk5 yk5Var = new yk5(new FileInputStream(this.b), p);
        try {
            String strA = yk5Var.a();
            String strA2 = yk5Var.a();
            String strA3 = yk5Var.a();
            String strA4 = yk5Var.a();
            String strA5 = yk5Var.a();
            if (!"libcore.io.DiskLruCache".equals(strA) || !SdkVersion.MINI_VERSION.equals(strA2) || !Integer.toString(this.e).equals(strA3) || !Integer.toString(this.g).equals(strA4) || !"".equals(strA5)) {
                throw new IOException("unexpected journal header: [" + strA + ", " + strA2 + ", " + strA4 + ", " + strA5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    String strA6 = yk5Var.a();
                    int iIndexOf = strA6.indexOf(32);
                    if (iIndexOf == -1) {
                        throw new IOException("unexpected journal line: ".concat(strA6));
                    }
                    int i2 = iIndexOf + 1;
                    int iIndexOf2 = strA6.indexOf(32, i2);
                    if (iIndexOf2 == -1) {
                        strSubstring = strA6.substring(i2);
                        if (iIndexOf == 6 && strA6.startsWith("REMOVE")) {
                            this.k.remove(strSubstring);
                        }
                        i++;
                    } else {
                        strSubstring = strA6.substring(i2, iIndexOf2);
                    }
                    vk5$f vk5_f = (vk5$f) this.k.get(strSubstring);
                    if (vk5_f == null) {
                        vk5_f = new vk5$f(this, strSubstring, (byte) 0);
                        this.k.put(strSubstring, vk5_f);
                    }
                    if (iIndexOf2 != -1 && iIndexOf == 5 && strA6.startsWith("CLEAN")) {
                        String[] strArrSplit = strA6.substring(iIndexOf2 + 1).split(" ");
                        vk5$f.g(vk5_f);
                        vk5$f.b(vk5_f, null);
                        vk5$f.f(vk5_f, strArrSplit);
                    } else if (iIndexOf2 == -1 && iIndexOf == 5 && strA6.startsWith("DIRTY")) {
                        vk5$f.b(vk5_f, new vk5$d(this, vk5_f, (byte) 0));
                    } else if (iIndexOf2 != -1 || iIndexOf != 4 || !strA6.startsWith("READ")) {
                        throw new IOException("unexpected journal line: ".concat(strA6));
                    }
                    i++;
                } catch (EOFException unused) {
                    this.l = i - this.k.size();
                    R(yk5Var);
                    return;
                }
            }
        } catch (Throwable th) {
            R(yk5Var);
            throw th;
        }
    }

    public final void l0() throws IOException {
        S(this.c);
        Iterator it = this.k.values().iterator();
        while (it.hasNext()) {
            vk5$f vk5_f = (vk5$f) it.next();
            int i = 0;
            if (vk5$f.h(vk5_f) == null) {
                while (i < this.g) {
                    this.h += vk5$f.j(vk5_f)[i];
                    i++;
                }
            } else {
                vk5$f.b(vk5_f, null);
                while (i < this.g) {
                    S(vk5_f.c(i));
                    S(vk5_f.i(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    public final synchronized void m0() {
        StringBuilder sb;
        try {
            Writer writer = this.i;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), p));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write(SdkVersion.MINI_VERSION);
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.e));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.g));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (vk5$f vk5_f : this.k.values()) {
                    if (vk5$f.h(vk5_f) != null) {
                        sb = new StringBuilder("DIRTY ");
                        sb.append(vk5$f.k(vk5_f));
                        sb.append('\n');
                    } else {
                        sb = new StringBuilder("CLEAN ");
                        sb.append(vk5$f.k(vk5_f));
                        sb.append(vk5_f.e());
                        sb.append('\n');
                    }
                    bufferedWriter.write(sb.toString());
                }
                bufferedWriter.close();
                if (this.b.exists()) {
                    T(this.b, this.d, true);
                }
                T(this.c, this.b, false);
                this.d.delete();
                this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), p));
            } catch (Throwable th) {
                bufferedWriter.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final boolean n0() {
        int i = this.l;
        return i >= 2000 && i >= this.k.size();
    }

    public final void o0() {
        if (this.i != null) {
            return;
        }
        uk5.a("cache is closed");
    }

    public final void p0() {
        while (true) {
            if (this.h <= this.f && this.k.size() <= this.j) {
                return;
            } else {
                a0((String) ((Map$Entry) this.k.entrySet().iterator().next()).getKey());
            }
        }
    }
}
