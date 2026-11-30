package defpackage;

import android.os.StrictMode;
import android.os.StrictMode$ThreadPolicy;
import android.os.StrictMode$ThreadPolicy$Builder;
import cn.jpush.android.service.WakedResultReceiver;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map$Entry;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i21 implements Closeable {
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public final int e;
    public long f;
    public final int g;
    public Writer i;
    public int k;
    public long h = 0;
    public final LinkedHashMap j = new LinkedHashMap(0, 0.75f, true);
    public long l = 0;
    public final ThreadPoolExecutor m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new i21$b(null));
    public final Callable n = new i21$a(this);

    public i21(File file, int i, int i2, long j) {
        this.a = file;
        this.e = i;
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
        this.d = new File(file, "journal.bkp");
        this.g = i2;
        this.f = j;
    }

    public static /* synthetic */ int R(i21 i21Var, int i) {
        i21Var.k = i;
        return i;
    }

    public static void T(Writer writer) {
        StrictMode$ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode$ThreadPolicy$Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void W(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void Z(Writer writer) {
        StrictMode$ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode$ThreadPolicy$Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static /* synthetic */ Writer a(i21 i21Var) {
        return i21Var.i;
    }

    public static /* synthetic */ int b(i21 i21Var) {
        return i21Var.g;
    }

    public static i21 c0(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            xm5.a("maxSize <= 0");
            return null;
        }
        if (i2 <= 0) {
            xm5.a("valueCount <= 0");
            return null;
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                i0(file2, file3, false);
            }
        }
        i21 i21Var = new i21(file, i, i2, j);
        if (i21Var.b.exists()) {
            try {
                i21Var.e0();
                i21Var.d0();
                return i21Var;
            } catch (IOException e) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                i21Var.V();
            }
        }
        file.mkdirs();
        i21 i21Var2 = new i21(file, i, i2, j);
        i21Var2.g0();
        return i21Var2;
    }

    public static /* synthetic */ void e(i21 i21Var) {
        i21Var.j0();
    }

    public static /* synthetic */ File i(i21 i21Var) {
        return i21Var.a;
    }

    public static void i0(File file, File file2, boolean z) throws IOException {
        if (z) {
            W(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public static /* synthetic */ void j(i21 i21Var, i21$c i21_c, boolean z) {
        i21Var.U(i21_c, z);
    }

    public static /* synthetic */ boolean k(i21 i21Var) {
        return i21Var.b0();
    }

    public static /* synthetic */ void l(i21 i21Var) {
        i21Var.g0();
    }

    public final void S() {
        if (this.i != null) {
            return;
        }
        uk5.a("cache is closed");
    }

    public final synchronized void U(i21$c i21_c, boolean z) {
        i21$d i21_dC = i21$c.c(i21_c);
        if (i21$d.g(i21_dC) != i21_c) {
            throw new IllegalStateException();
        }
        if (z && !i21$d.e(i21_dC)) {
            for (int i = 0; i < this.g; i++) {
                if (!i21$c.d(i21_c)[i]) {
                    i21_c.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!i21_dC.k(i).exists()) {
                    i21_c.a();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.g; i2++) {
            File fileK = i21_dC.k(i2);
            if (!z) {
                W(fileK);
            } else if (fileK.exists()) {
                File fileJ = i21_dC.j(i2);
                fileK.renameTo(fileJ);
                long j = i21$d.a(i21_dC)[i2];
                long length = fileJ.length();
                i21$d.a(i21_dC)[i2] = length;
                this.h = (this.h - j) + length;
            }
        }
        this.k++;
        i21$d.h(i21_dC, null);
        if (i21$d.e(i21_dC) || z) {
            i21$d.f(i21_dC, true);
            this.i.append((CharSequence) "CLEAN");
            this.i.append(' ');
            this.i.append((CharSequence) i21$d.b(i21_dC));
            this.i.append((CharSequence) i21_dC.l());
            this.i.append('\n');
            if (z) {
                long j2 = this.l;
                this.l = 1 + j2;
                i21$d.d(i21_dC, j2);
            }
        } else {
            this.j.remove(i21$d.b(i21_dC));
            this.i.append((CharSequence) "REMOVE");
            this.i.append(' ');
            this.i.append((CharSequence) i21$d.b(i21_dC));
            this.i.append('\n');
        }
        Z(this.i);
        if (this.h > this.f || b0()) {
            this.m.submit(this.n);
        }
    }

    public void V() {
        close();
        a85.b(this.a);
    }

    public i21$c X(String str) {
        return Y(str, -1L);
    }

    public final synchronized i21$c Y(String str, long j) {
        S();
        i21$d i21_d = (i21$d) this.j.get(str);
        if (j != -1 && (i21_d == null || i21$d.c(i21_d) != j)) {
            return null;
        }
        if (i21_d == null) {
            i21_d = new i21$d(this, str, null);
            this.j.put(str, i21_d);
        } else if (i21$d.g(i21_d) != null) {
            return null;
        }
        i21$c i21_c = new i21$c(this, i21_d, null);
        i21$d.h(i21_d, i21_c);
        this.i.append((CharSequence) "DIRTY");
        this.i.append(' ');
        this.i.append((CharSequence) str);
        this.i.append('\n');
        Z(this.i);
        return i21_c;
    }

    public synchronized i21$e a0(String str) throws Throwable {
        Throwable th;
        try {
            try {
                S();
                i21$d i21_d = (i21$d) this.j.get(str);
                if (i21_d == null) {
                    return null;
                }
                if (!i21$d.e(i21_d)) {
                    return null;
                }
                for (File file : i21_d.c) {
                    try {
                        if (!file.exists()) {
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                this.k++;
                this.i.append((CharSequence) "READ");
                this.i.append(' ');
                this.i.append((CharSequence) str);
                this.i.append('\n');
                if (b0()) {
                    this.m.submit(this.n);
                }
                return new i21$e(this, str, i21$d.c(i21_d), i21_d.c, i21$d.a(i21_d), null);
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
        }
        throw th;
    }

    public final boolean b0() {
        int i = this.k;
        return i >= 2000 && i >= this.j.size();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.i == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.j.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                i21$d i21_d = (i21$d) obj;
                if (i21$d.g(i21_d) != null) {
                    i21$d.g(i21_d).a();
                }
            }
            j0();
            T(this.i);
            this.i = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void d0() throws IOException {
        W(this.c);
        Iterator it = this.j.values().iterator();
        while (it.hasNext()) {
            i21$d i21_d = (i21$d) it.next();
            int i = 0;
            if (i21$d.g(i21_d) == null) {
                while (i < this.g) {
                    this.h += i21$d.a(i21_d)[i];
                    i++;
                }
            } else {
                i21$d.h(i21_d, null);
                while (i < this.g) {
                    W(i21_d.j(i));
                    W(i21_d.k(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    public final void e0() {
        zn4 zn4Var = new zn4(new FileInputStream(this.b), a85.a);
        try {
            String strI = zn4Var.i();
            String strI2 = zn4Var.i();
            String strI3 = zn4Var.i();
            String strI4 = zn4Var.i();
            String strI5 = zn4Var.i();
            if (!"libcore.io.DiskLruCache".equals(strI) || !WakedResultReceiver.CONTEXT_KEY.equals(strI2) || !Integer.toString(this.e).equals(strI3) || !Integer.toString(this.g).equals(strI4) || !"".equals(strI5)) {
                throw new IOException("unexpected journal header: [" + strI + ", " + strI2 + ", " + strI4 + ", " + strI5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    f0(zn4Var.i());
                    i++;
                } catch (EOFException unused) {
                    this.k = i - this.j.size();
                    if (zn4Var.e()) {
                        g0();
                    } else {
                        this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), a85.a));
                    }
                    a85.a(zn4Var);
                    return;
                }
            }
        } catch (Throwable th) {
            a85.a(zn4Var);
            throw th;
        }
    }

    public final void f0(String str) {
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
                this.j.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        i21$d i21_d = (i21$d) this.j.get(strSubstring);
        if (i21_d == null) {
            i21_d = new i21$d(this, strSubstring, null);
            this.j.put(strSubstring, i21_d);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            i21$d.f(i21_d, true);
            i21$d.h(i21_d, null);
            i21$d.i(i21_d, strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            i21$d.h(i21_d, new i21$c(this, i21_d, null));
        } else {
            if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
                return;
            }
            sk5.a("unexpected journal line: ".concat(str));
        }
    }

    public final synchronized void g0() {
        try {
            Writer writer = this.i;
            if (writer != null) {
                T(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), a85.a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write(WakedResultReceiver.CONTEXT_KEY);
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.e));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.g));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (i21$d i21_d : this.j.values()) {
                    if (i21$d.g(i21_d) != null) {
                        bufferedWriter.write("DIRTY " + i21$d.b(i21_d) + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + i21$d.b(i21_d) + i21_d.l() + '\n');
                    }
                }
                T(bufferedWriter);
                if (this.b.exists()) {
                    i0(this.b, this.d, true);
                }
                i0(this.c, this.b, false);
                this.d.delete();
                this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), a85.a));
            } catch (Throwable th) {
                T(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized boolean h0(String str) {
        try {
            S();
            i21$d i21_d = (i21$d) this.j.get(str);
            if (i21_d != null && i21$d.g(i21_d) == null) {
                for (int i = 0; i < this.g; i++) {
                    File fileJ = i21_d.j(i);
                    if (fileJ.exists() && !fileJ.delete()) {
                        throw new IOException("failed to delete " + fileJ);
                    }
                    this.h -= i21$d.a(i21_d)[i];
                    i21$d.a(i21_d)[i] = 0;
                }
                this.k++;
                this.i.append((CharSequence) "REMOVE");
                this.i.append(' ');
                this.i.append((CharSequence) str);
                this.i.append('\n');
                this.j.remove(str);
                if (b0()) {
                    this.m.submit(this.n);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void j0() {
        while (this.h > this.f) {
            h0((String) ((Map$Entry) this.j.entrySet().iterator().next()).getKey());
        }
    }
}
