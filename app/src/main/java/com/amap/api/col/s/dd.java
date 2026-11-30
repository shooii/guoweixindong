package com.amap.api.col.s;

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
import java.nio.charset.Charset;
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
public final class dd implements Closeable {
    static final Pattern a = Pattern.compile("[a-z0-9_-]{1,120}");
    public static final Charset b = Charset.forName("US-ASCII");
    static final Charset c = Charset.forName("UTF-8");
    static ThreadPoolExecutor d;
    private static final ThreadFactory r;
    private static final OutputStream t;
    private final File e;
    private final File f;
    private final File g;
    private final File h;
    private long j;
    private Writer m;
    private int p;
    private long l = 0;
    private int n = 1000;
    private final LinkedHashMap<String, dd$c> o = new LinkedHashMap<>(0, 0.75f, true);
    private long q = 0;
    private final Callable<Void> s = new dd$2(this);
    private final int i = 1;
    private final int k = 1;

    static {
        dd$1 dd_1 = new dd$1();
        r = dd_1;
        d = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), dd_1);
        t = new dd$3();
    }

    private dd(File file, long j) {
        this.e = file;
        this.f = new File(file, "journal");
        this.g = new File(file, "journal.tmp");
        this.h = new File(file, "journal.bkp");
        this.j = j;
    }

    private synchronized void a(dd$a dd_a, boolean z) throws IOException {
        dd$c dd_cA = dd$a.a(dd_a);
        if (dd$c.b(dd_cA) != dd_a) {
            throw new IllegalStateException();
        }
        if (z && !dd$c.e(dd_cA)) {
            for (int i = 0; i < this.k; i++) {
                if (!dd$a.b(dd_a)[i]) {
                    dd_a.c();
                    throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i)));
                }
                if (!dd_cA.b(i).exists()) {
                    dd_a.c();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.k; i2++) {
            File fileB = dd_cA.b(i2);
            if (!z) {
                a(fileB);
            } else if (fileB.exists()) {
                File fileA = dd_cA.a(i2);
                fileB.renameTo(fileA);
                long j = dd$c.c(dd_cA)[i2];
                long length = fileA.length();
                dd$c.c(dd_cA)[i2] = length;
                this.l = (this.l - j) + length;
            }
        }
        this.p++;
        dd$c.a(dd_cA, (dd$a) null);
        if (dd$c.e(dd_cA) || z) {
            dd$c.a(dd_cA);
            this.m.write("CLEAN " + dd$c.d(dd_cA) + dd_cA.a() + '\n');
            if (z) {
                long j2 = this.q;
                this.q = 1 + j2;
                dd$c.a(dd_cA, j2);
            }
        } else {
            this.o.remove(dd$c.d(dd_cA));
            this.m.write("REMOVE " + dd$c.d(dd_cA) + '\n');
        }
        this.m.flush();
        if (this.l > this.j || i()) {
            e().submit(this.s);
        }
    }

    private static void b(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            sk5.a("not a readable directory: ".concat(String.valueOf(file)));
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                b(file2);
            }
            if (!file2.delete()) {
                sk5.a("failed to delete file: ".concat(String.valueOf(file2)));
                return;
            }
        }
    }

    private synchronized dd$a d(String str) throws IOException {
        try {
            j();
            e(str);
            dd$c dd_c = this.o.get(str);
            if (dd_c == null) {
                dd_c = new dd$c(this, str, (byte) 0);
                this.o.put(str, dd_c);
            } else if (dd$c.b(dd_c) != null) {
                return null;
            }
            dd$a dd_a = new dd$a(this, dd_c, (byte) 0);
            dd$c.a(dd_c, dd_a);
            this.m.write("DIRTY " + str + '\n');
            this.m.flush();
            return dd_a;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static ThreadPoolExecutor e() {
        try {
            ThreadPoolExecutor threadPoolExecutor = d;
            if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
                d = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(256), r);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return d;
    }

    private void f() throws IOException {
        String strSubstring;
        de deVar = new de(new FileInputStream(this.f), b);
        try {
            String strA = deVar.a();
            String strA2 = deVar.a();
            String strA3 = deVar.a();
            String strA4 = deVar.a();
            String strA5 = deVar.a();
            if (!"libcore.io.DiskLruCache".equals(strA) || !WakedResultReceiver.CONTEXT_KEY.equals(strA2) || !Integer.toString(this.i).equals(strA3) || !Integer.toString(this.k).equals(strA4) || !"".equals(strA5)) {
                throw new IOException("unexpected journal header: [" + strA + ", " + strA2 + ", " + strA4 + ", " + strA5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    String strA6 = deVar.a();
                    int iIndexOf = strA6.indexOf(32);
                    if (iIndexOf == -1) {
                        throw new IOException("unexpected journal line: ".concat(strA6));
                    }
                    int i2 = iIndexOf + 1;
                    int iIndexOf2 = strA6.indexOf(32, i2);
                    if (iIndexOf2 == -1) {
                        strSubstring = strA6.substring(i2);
                        if (iIndexOf == 6 && strA6.startsWith("REMOVE")) {
                            this.o.remove(strSubstring);
                        }
                        i++;
                    } else {
                        strSubstring = strA6.substring(i2, iIndexOf2);
                    }
                    dd$c dd_c = this.o.get(strSubstring);
                    if (dd_c == null) {
                        dd_c = new dd$c(this, strSubstring, (byte) 0);
                        this.o.put(strSubstring, dd_c);
                    }
                    if (iIndexOf2 != -1 && iIndexOf == 5 && strA6.startsWith("CLEAN")) {
                        String[] strArrSplit = strA6.substring(iIndexOf2 + 1).split(" ");
                        dd$c.a(dd_c);
                        dd$c.a(dd_c, (dd$a) null);
                        dd$c.a(dd_c, strArrSplit);
                    } else if (iIndexOf2 == -1 && iIndexOf == 5 && strA6.startsWith("DIRTY")) {
                        dd$c.a(dd_c, new dd$a(this, dd_c, (byte) 0));
                    } else if (iIndexOf2 != -1 || iIndexOf != 4 || !strA6.startsWith("READ")) {
                        throw new IOException("unexpected journal line: ".concat(strA6));
                    }
                    i++;
                } catch (EOFException unused) {
                    this.p = i - this.o.size();
                    a(deVar);
                    return;
                }
            }
        } catch (Throwable th) {
            a(deVar);
            throw th;
        }
    }

    private void g() throws IOException {
        a(this.g);
        Iterator<dd$c> it = this.o.values().iterator();
        while (it.hasNext()) {
            dd$c next = it.next();
            int i = 0;
            if (dd$c.b(next) == null) {
                while (i < this.k) {
                    this.l += dd$c.c(next)[i];
                    i++;
                }
            } else {
                dd$c.a(next, (dd$a) null);
                while (i < this.k) {
                    a(next.a(i));
                    a(next.b(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    private synchronized void h() throws IOException {
        try {
            Writer writer = this.m;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.g), b));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write(WakedResultReceiver.CONTEXT_KEY);
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.i));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.k));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (dd$c dd_c : this.o.values()) {
                    if (dd$c.b(dd_c) != null) {
                        bufferedWriter.write("DIRTY " + dd$c.d(dd_c) + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dd$c.d(dd_c) + dd_c.a() + '\n');
                    }
                }
                bufferedWriter.close();
                if (this.f.exists()) {
                    a(this.f, this.h, true);
                }
                a(this.g, this.f, false);
                this.h.delete();
                this.m = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f, true), b));
            } catch (Throwable th) {
                bufferedWriter.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private boolean i() {
        int i = this.p;
        return i >= 2000 && i >= this.o.size();
    }

    private void j() {
        if (this.m != null) {
            return;
        }
        uk5.a("cache is closed");
    }

    private void k() throws IOException {
        while (true) {
            if (this.l <= this.j && this.o.size() <= this.n) {
                return;
            } else {
                c(this.o.entrySet().iterator().next().getKey());
            }
        }
    }

    public final synchronized boolean c(String str) throws IOException {
        try {
            j();
            e(str);
            dd$c dd_c = this.o.get(str);
            if (dd_c != null && dd$c.b(dd_c) == null) {
                for (int i = 0; i < this.k; i++) {
                    File fileA = dd_c.a(i);
                    if (fileA.exists() && !fileA.delete()) {
                        throw new IOException("failed to delete ".concat(String.valueOf(fileA)));
                    }
                    this.l -= dd$c.c(dd_c)[i];
                    dd$c.c(dd_c)[i] = 0;
                }
                this.p++;
                this.m.append((CharSequence) ("REMOVE " + str + '\n'));
                this.o.remove(str);
                if (i()) {
                    e().submit(this.s);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        try {
            if (this.m == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.o.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                dd$c dd_c = (dd$c) obj;
                if (dd$c.b(dd_c) != null) {
                    dd$c.b(dd_c).c();
                }
            }
            k();
            this.m.close();
            this.m = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static /* synthetic */ int e(dd ddVar) {
        ddVar.p = 0;
        return 0;
    }

    private static void e(String str) {
        if (a.matcher(str).matches()) {
            return;
        }
        tk5.a("keys must match regex [a-z0-9_-]{1,120}: \"", str, "\"");
    }

    public final dd$a b(String str) throws IOException {
        return d(str);
    }

    public final synchronized void b() throws IOException {
        j();
        k();
        this.m.flush();
    }

    public static /* synthetic */ void b(dd ddVar) throws IOException {
        ddVar.k();
    }

    public static /* synthetic */ void d(dd ddVar) throws IOException {
        ddVar.h();
    }

    public static /* synthetic */ OutputStream d() {
        return t;
    }

    public static /* synthetic */ File g(dd ddVar) {
        return ddVar.e;
    }

    public static /* synthetic */ boolean c(dd ddVar) {
        return ddVar.i();
    }

    public final void c() throws IOException {
        close();
        b(this.e);
    }

    public static /* synthetic */ void a(dd ddVar, dd$a dd_a, boolean z) throws IOException {
        ddVar.a(dd_a, z);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0004 A[PHI: r0
  0x0004: PHI (r0v2 int) = (r0v0 int), (r0v1 int) binds: [B:3:0x0002, B:6:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    public final void a(int i) {
        int i2 = 10;
        if (i < 10) {
            i = i2;
        } else {
            i2 = 10000;
            if (i > 10000) {
                i = i2;
            }
        }
        this.n = i;
    }

    public static dd a(File file, long j) throws IOException {
        if (j > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    a(file2, file3, false);
                }
            }
            dd ddVar = new dd(file, j);
            if (ddVar.f.exists()) {
                try {
                    ddVar.f();
                    ddVar.g();
                    ddVar.m = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(ddVar.f, true), b));
                    return ddVar;
                } catch (Throwable unused) {
                    ddVar.c();
                }
            }
            file.mkdirs();
            dd ddVar2 = new dd(file, j);
            ddVar2.h();
            return ddVar2;
        }
        xm5.a("maxSize <= 0");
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
    public final synchronized dd$b a(String str) throws Throwable {
        Closeable fileInputStream;
        Throwable th;
        AssetFileDescriptor assetFileDescriptor;
        try {
            j();
            e(str);
            dd$c dd_c = this.o.get(str);
            if (dd_c == null) {
                return null;
            }
            if (!dd$c.e(dd_c)) {
                return null;
            }
            InputStream[] inputStreamArr = new InputStream[this.k];
            for (int i = 0; i < this.k; i++) {
                try {
                    try {
                        try {
                            fileInputStream = new FileInputStream(dd_c.a(i));
                            inputStreamArr[i] = fileInputStream;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = this;
                        }
                    } catch (FileNotFoundException unused) {
                        for (int i2 = 0; i2 < this.k && (assetFileDescriptor = inputStreamArr[i2]) != 0; i2++) {
                            a(assetFileDescriptor);
                        }
                        return null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                }
            }
            this.p++;
            this.m.append((CharSequence) ("READ " + str + '\n'));
            if (i()) {
                e().submit(this.s);
            }
            return new dd$b(this, str, dd$c.f(dd_c), inputStreamArr, dd$c.c(dd_c), (byte) 0);
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = this;
        }
        th = th;
        throw th;
    }

    public final File a() {
        return this.e;
    }

    public static /* synthetic */ Writer a(dd ddVar) {
        return ddVar.m;
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static /* synthetic */ int f(dd ddVar) {
        return ddVar.k;
    }
}
