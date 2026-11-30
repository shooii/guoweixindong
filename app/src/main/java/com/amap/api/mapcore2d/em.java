package com.amap.api.mapcore2d;

import android.content.res.AssetFileDescriptor;
import cn.jpush.android.service.WakedResultReceiver;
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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class em implements Closeable {
    static final Pattern a = Pattern.compile("[a-z0-9_-]{1,120}");
    static ThreadPoolExecutor b;
    private static final ThreadFactory q;
    private static final OutputStream s;
    private final File c;
    private final File d;
    private final File e;
    private final File f;
    private final int g;
    private long h;
    private final int i;
    private Writer k;
    private int n;
    private en o;
    private long j = 0;
    private int l = 1000;
    private final LinkedHashMap<String, em$c> m = new LinkedHashMap<>(0, 0.75f, true);
    private long p = 0;
    private final Callable<Void> r = new em$2(this);

    static {
        em$1 em_1 = new em$1();
        q = em_1;
        b = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), em_1);
        s = new em$3();
    }

    private em(File file, int i, int i2, long j) {
        this.c = file;
        this.g = i;
        this.d = new File(file, "journal");
        this.e = new File(file, "journal.tmp");
        this.f = new File(file, "journal.bkp");
        this.i = i2;
        this.h = j;
    }

    private synchronized void a(em$a em_a, boolean z) throws IOException {
        em$c em_cA = em$a.a(em_a);
        if (em$c.a(em_cA) != em_a) {
            throw new IllegalStateException();
        }
        if (z && !em$c.d(em_cA)) {
            for (int i = 0; i < this.i; i++) {
                if (!em$a.b(em_a)[i]) {
                    em_a.b();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!em_cA.b(i).exists()) {
                    em_a.b();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.i; i2++) {
            File fileB = em_cA.b(i2);
            if (!z) {
                a(fileB);
            } else if (fileB.exists()) {
                File fileA = em_cA.a(i2);
                fileB.renameTo(fileA);
                long j = em$c.b(em_cA)[i2];
                long length = fileA.length();
                em$c.b(em_cA)[i2] = length;
                this.j = (this.j - j) + length;
            }
        }
        this.n++;
        em$c.a(em_cA, (em$a) null);
        if (em$c.d(em_cA) || z) {
            em$c.a(em_cA, true);
            this.k.write("CLEAN " + em$c.c(em_cA) + em_cA.a() + '\n');
            if (z) {
                long j2 = this.p;
                this.p = 1 + j2;
                em$c.a(em_cA, j2);
            }
        } else {
            this.m.remove(em$c.c(em_cA));
            this.k.write("REMOVE " + em$c.c(em_cA) + '\n');
        }
        this.k.flush();
        if (this.j > this.h || j()) {
            b().submit(this.r);
        }
    }

    public static ThreadPoolExecutor b() {
        try {
            ThreadPoolExecutor threadPoolExecutor = b;
            if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
                b = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(256), q);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return b;
    }

    private void d(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            sk5.a("unexpected journal line: ".concat(str));
            return;
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.m.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        em$c em_c = this.m.get(strSubstring);
        if (em_c == null) {
            em_c = new em$c(this, strSubstring, null);
            this.m.put(strSubstring, em_c);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            em$c.a(em_c, true);
            em$c.a(em_c, (em$a) null);
            em$c.a(em_c, strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            em$c.a(em_c, new em$a(this, em_c, null));
        } else {
            if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
                return;
            }
            sk5.a("unexpected journal line: ".concat(str));
        }
    }

    private void e(String str) {
        if (a.matcher(str).matches()) {
            return;
        }
        tk5.a("keys must match regex [a-z0-9_-]{1,120}: \"", str, "\"");
    }

    public static /* synthetic */ File f(em emVar) {
        return emVar.c;
    }

    private void g() throws IOException {
        eo eoVar = new eo(new FileInputStream(this.d), ep.a);
        try {
            String strA = eoVar.a();
            String strA2 = eoVar.a();
            String strA3 = eoVar.a();
            String strA4 = eoVar.a();
            String strA5 = eoVar.a();
            if (!"libcore.io.DiskLruCache".equals(strA) || !WakedResultReceiver.CONTEXT_KEY.equals(strA2) || !Integer.toString(this.g).equals(strA3) || !Integer.toString(this.i).equals(strA4) || !"".equals(strA5)) {
                throw new IOException("unexpected journal header: [" + strA + ", " + strA2 + ", " + strA4 + ", " + strA5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    d(eoVar.a());
                    i++;
                } catch (EOFException unused) {
                    this.n = i - this.m.size();
                    ep.a(eoVar);
                    return;
                }
            }
        } catch (Throwable th) {
            ep.a(eoVar);
            throw th;
        }
    }

    private void h() throws IOException {
        a(this.e);
        Iterator<em$c> it = this.m.values().iterator();
        while (it.hasNext()) {
            em$c next = it.next();
            int i = 0;
            if (em$c.a(next) == null) {
                while (i < this.i) {
                    this.j += em$c.b(next)[i];
                    i++;
                }
            } else {
                em$c.a(next, (em$a) null);
                while (i < this.i) {
                    a(next.a(i));
                    a(next.b(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    private synchronized void i() throws IOException {
        try {
            Writer writer = this.k;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.e), ep.a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write(WakedResultReceiver.CONTEXT_KEY);
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.g));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.i));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (em$c em_c : this.m.values()) {
                    if (em$c.a(em_c) != null) {
                        bufferedWriter.write("DIRTY " + em$c.c(em_c) + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + em$c.c(em_c) + em_c.a() + '\n');
                    }
                }
                bufferedWriter.close();
                if (this.d.exists()) {
                    a(this.d, this.f, true);
                }
                a(this.e, this.d, false);
                this.f.delete();
                this.k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.d, true), ep.a));
            } catch (Throwable th) {
                bufferedWriter.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private boolean j() {
        int i = this.n;
        return i >= 2000 && i >= this.m.size();
    }

    private void k() {
        if (this.k != null) {
            return;
        }
        uk5.a("cache is closed");
    }

    private void l() throws IOException {
        while (true) {
            if (this.j <= this.h && this.m.size() <= this.l) {
                return;
            }
            String key = this.m.entrySet().iterator().next().getKey();
            c(key);
            en enVar = this.o;
            if (enVar != null) {
                enVar.a(key);
            }
        }
    }

    public synchronized boolean c(String str) throws IOException {
        try {
            k();
            e(str);
            em$c em_c = this.m.get(str);
            if (em_c != null && em$c.a(em_c) == null) {
                for (int i = 0; i < this.i; i++) {
                    File fileA = em_c.a(i);
                    if (fileA.exists() && !fileA.delete()) {
                        throw new IOException("failed to delete " + fileA);
                    }
                    this.j -= em$c.b(em_c)[i];
                    em$c.b(em_c)[i] = 0;
                }
                this.n++;
                this.k.append((CharSequence) ("REMOVE " + str + '\n'));
                this.m.remove(str);
                if (j()) {
                    b().submit(this.r);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.k == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.m.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                em$c em_c = (em$c) obj;
                if (em$c.a(em_c) != null) {
                    em$c.a(em_c).b();
                }
            }
            l();
            this.k.close();
            this.k = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static /* synthetic */ OutputStream f() {
        return s;
    }

    public void e() throws IOException {
        close();
        ep.a(this.c);
    }

    public static /* synthetic */ int e(em emVar) {
        return emVar.i;
    }

    public static /* synthetic */ void b(em emVar) throws IOException {
        emVar.l();
    }

    public em$a b(String str) throws IOException {
        return a(str, -1L);
    }

    public static /* synthetic */ void d(em emVar) throws IOException {
        emVar.i();
    }

    public synchronized void d() throws IOException {
        k();
        l();
        this.k.flush();
    }

    public File c() {
        return this.c;
    }

    public static /* synthetic */ boolean c(em emVar) {
        return emVar.j();
    }

    public static /* synthetic */ Writer a(em emVar) {
        return emVar.k;
    }

    public static /* synthetic */ void a(em emVar, em$a em_a, boolean z) throws IOException {
        emVar.a(em_a, z);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0004 A[PHI: r0
  0x0004: PHI (r0v2 int) = (r0v0 int), (r0v1 int) binds: [B:3:0x0002, B:6:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    public void a(int i) {
        int i2 = 10;
        if (i < 10) {
            i = i2;
        } else {
            i2 = 10000;
            if (i > 10000) {
                i = i2;
            }
        }
        this.l = i;
    }

    public static void a() {
        ThreadPoolExecutor threadPoolExecutor = b;
        if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
            return;
        }
        b.shutdown();
    }

    public static em a(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            xm5.a("maxSize <= 0");
            return null;
        }
        if (i2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    a(file2, file3, false);
                }
            }
            em emVar = new em(file, i, i2, j);
            if (emVar.d.exists()) {
                try {
                    emVar.g();
                    emVar.h();
                    emVar.k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(emVar.d, true), ep.a));
                    return emVar;
                } catch (Throwable unused) {
                    emVar.e();
                }
            }
            file.mkdirs();
            em emVar2 = new em(file, i, i2, j);
            emVar2.i();
            return emVar2;
        }
        xm5.a("valueCount <= 0");
        return null;
    }

    private static void a(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private static void a(File file, File file2, boolean z) throws IOException {
        if (z) {
            a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized em$b a(String str) throws Throwable {
        Closeable fileInputStream;
        Throwable th;
        AssetFileDescriptor assetFileDescriptor;
        try {
            k();
            e(str);
            em$c em_c = this.m.get(str);
            if (em_c == null) {
                return null;
            }
            if (!em$c.d(em_c)) {
                return null;
            }
            InputStream[] inputStreamArr = new InputStream[this.i];
            for (int i = 0; i < this.i; i++) {
                try {
                    try {
                        try {
                            fileInputStream = new FileInputStream(em_c.a(i));
                            inputStreamArr[i] = fileInputStream;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = this;
                        }
                    } catch (FileNotFoundException unused) {
                        for (int i2 = 0; i2 < this.i && (assetFileDescriptor = inputStreamArr[i2]) != 0; i2++) {
                            ep.a(assetFileDescriptor);
                        }
                        return null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                }
            }
            this.n++;
            this.k.append((CharSequence) ("READ " + str + '\n'));
            if (j()) {
                b().submit(this.r);
            }
            return new em$b(this, str, em$c.e(em_c), inputStreamArr, em$c.b(em_c), null);
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = this;
        }
        th = th;
        throw th;
    }

    private synchronized em$a a(String str, long j) throws IOException {
        k();
        e(str);
        em$c em_c = this.m.get(str);
        if (j != -1 && (em_c == null || em$c.e(em_c) != j)) {
            return null;
        }
        if (em_c == null) {
            em_c = new em$c(this, str, null);
            this.m.put(str, em_c);
        } else if (em$c.a(em_c) != null) {
            return null;
        }
        em$a em_a = new em$a(this, em_c, null);
        em$c.a(em_c, em_a);
        this.k.write("DIRTY " + str + '\n');
        this.k.flush();
        return em_a;
    }

    public static /* synthetic */ int a(em emVar, int i) {
        emVar.n = i;
        return i;
    }
}
