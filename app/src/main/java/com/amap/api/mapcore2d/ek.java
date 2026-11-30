package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.util.Date;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class ek extends ei {
    private PublicKey i;

    public ek(Context context, da daVar, boolean z) throws Exception {
        super(context, daVar, z);
        this.i = null;
        String strB = eb.b(context, daVar.a(), daVar.b());
        String strA = eb.a(context);
        b(strB, strA);
        File file = new File(strB);
        if (eg.b().a(this.e).b) {
            throw new Exception("file is downloading");
        }
        if (z) {
            a(strB, strA + File.separator + eb.a(file.getName()));
            b(context, strB, strA);
        }
    }

    private void b(dt dtVar, File file) {
        this.d = false;
        eb.a(this.a, dtVar, file.getName());
        String strA = eb.a(this.a, dtVar, this.e);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        this.f = strA;
        eb.a(this.a, this.e);
    }

    private void c() {
        if (this.i != null) {
            return;
        }
        this.i = eh.a();
    }

    public void a(Context context, String str, String str2) throws Exception {
        new Date().getTime();
        try {
            dt dtVar = new dt(context, ed.c());
            File file = new File(str);
            a(dtVar, file);
            if (!a(dtVar, this.e, file.getAbsolutePath())) {
                b(dtVar, file);
            }
            if (!file.exists()) {
                return;
            }
            if (new File(str2 + File.separator + eb.a(file.getName())).exists() && !a(dtVar, eb.a(file.getName()), this.f)) {
                eb.a(this.a, this.e);
            }
        } catch (Throwable th) {
            eh.a(th, "dLoader", "verifyD()");
        }
        new Date().getTime();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0029  */
    /* JADX WARN: Code duplicated, block: B:25:0x002c A[Catch: all -> 0x005e, ClassNotFoundException -> 0x0060, TRY_ENTER, TryCatch #6 {ClassNotFoundException -> 0x0060, blocks: (B:3:0x0001, B:25:0x002c, B:27:0x0030, B:28:0x003b, B:31:0x0042, B:49:0x0062, B:50:0x0067, B:42:0x0054, B:53:0x006a, B:54:0x006b, B:55:0x0070, B:21:0x0020, B:56:0x0071, B:57:0x0076), top: B:70:0x0001, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0030 A[Catch: all -> 0x005e, ClassNotFoundException -> 0x0060, TryCatch #6 {ClassNotFoundException -> 0x0060, blocks: (B:3:0x0001, B:25:0x002c, B:27:0x0030, B:28:0x003b, B:31:0x0042, B:49:0x0062, B:50:0x0067, B:42:0x0054, B:53:0x006a, B:54:0x006b, B:55:0x0070, B:21:0x0020, B:56:0x0071, B:57:0x0076), top: B:70:0x0001, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0062 A[Catch: all -> 0x005e, ClassNotFoundException -> 0x0060, TRY_ENTER, TryCatch #6 {ClassNotFoundException -> 0x0060, blocks: (B:3:0x0001, B:25:0x002c, B:27:0x0030, B:28:0x003b, B:31:0x0042, B:49:0x0062, B:50:0x0067, B:42:0x0054, B:53:0x006a, B:54:0x006b, B:55:0x0070, B:21:0x0020, B:56:0x0071, B:57:0x0076), top: B:70:0x0001, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x006b A[Catch: all -> 0x005e, ClassNotFoundException -> 0x0060, TryCatch #6 {ClassNotFoundException -> 0x0060, blocks: (B:3:0x0001, B:25:0x002c, B:27:0x0030, B:28:0x003b, B:31:0x0042, B:49:0x0062, B:50:0x0067, B:42:0x0054, B:53:0x006a, B:54:0x006b, B:55:0x0070, B:21:0x0020, B:56:0x0071, B:57:0x0076), top: B:70:0x0001, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.ClassLoader
    public Class<?> findClass(String str) throws ClassNotFoundException {
        Throwable th;
        Class<?> clsLoadClass;
        try {
            try {
                try {
                    if (this.c == null) {
                        throw new ClassNotFoundException(str);
                    }
                    Class<?> cls = null;
                    try {
                        try {
                            synchronized (this.b) {
                                try {
                                    cls = this.b.get(str);
                                    if (cls != null) {
                                        this.h = false;
                                        return cls;
                                    }
                                    if (!this.g) {
                                        throw new ClassNotFoundException(str);
                                    }
                                    this.h = true;
                                    clsLoadClass = this.c.loadClass(str, this);
                                    synchronized (this.c) {
                                        this.c.notify();
                                    }
                                    this.h = false;
                                    if (clsLoadClass != null) {
                                        throw new ClassNotFoundException(str);
                                    }
                                    try {
                                        synchronized (this.b) {
                                            this.b.put(str, clsLoadClass);
                                        }
                                    } catch (Throwable th2) {
                                        eh.a(th2, "dLoader", "findCl");
                                    }
                                    this.h = false;
                                    return clsLoadClass;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        throw th;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        eh.a(th, "dLoader", "findCl");
                                        if (cls != null) {
                                            this.h = false;
                                            return cls;
                                        }
                                        if (!this.g) {
                                            throw new ClassNotFoundException(str);
                                        }
                                        this.h = true;
                                        clsLoadClass = this.c.loadClass(str, this);
                                        synchronized (this.c) {
                                            this.c.notify();
                                            this.h = false;
                                            if (clsLoadClass != null) {
                                                throw new ClassNotFoundException(str);
                                            }
                                            synchronized (this.b) {
                                                this.b.put(str, clsLoadClass);
                                                this.h = false;
                                                return clsLoadClass;
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Throwable th7) {
                    this.h = false;
                    throw th7;
                }
            } catch (ClassNotFoundException e) {
                throw e;
            }
        } catch (Throwable th8) {
            eh.a(th8, "dLoader", "findCl");
            throw new ClassNotFoundException(str);
        }
    }

    private void b(Context context, String str, String str2) {
        try {
            eg.b().a().submit(new ek$1(this, context, str, str2));
        } catch (Throwable unused) {
        }
    }

    private void b(String str, String str2) throws Exception {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            throw new Exception("dexPath or dexOutputDir is null.");
        }
    }

    private void a(JarFile jarFile, JarEntry jarEntry) throws IOException {
        InputStream inputStream;
        try {
            try {
                inputStream = jarFile.getInputStream(jarEntry);
                try {
                    do {
                    } while (inputStream.read(new byte[8192]) > 0);
                    eh.a(inputStream);
                } catch (Throwable th) {
                    th = th;
                    try {
                        eh.a(th, "DyLoader", "loadJa");
                        eh.a(inputStream);
                    } catch (Throwable th2) {
                        try {
                            eh.a(inputStream);
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th4.printStackTrace();
            }
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
        }
    }

    private boolean a(File file, Certificate[] certificateArr) {
        int length;
        try {
            if (certificateArr.length <= 0 || (length = certificateArr.length - 1) < 0) {
                return false;
            }
            certificateArr[length].verify(this.i);
            return true;
        } catch (Exception e) {
            eh.a(e, "DyLoader", "check");
            return false;
        }
    }

    private boolean a(File file) {
        JarFile jarFile = null;
        try {
            c();
            JarFile jarFile2 = new JarFile(file);
            try {
                JarEntry jarEntry = jarFile2.getJarEntry("classes.dex");
                if (jarEntry == null) {
                    try {
                        jarFile2.close();
                    } catch (Throwable unused) {
                    }
                    return false;
                }
                a(jarFile2, jarEntry);
                Certificate[] certificates = jarEntry.getCertificates();
                if (certificates == null) {
                    try {
                        jarFile2.close();
                    } catch (Throwable unused2) {
                    }
                    return false;
                }
                boolean zA = a(file, certificates);
                try {
                    jarFile2.close();
                } catch (Throwable unused3) {
                }
                return zA;
            } catch (Throwable th) {
                th = th;
                jarFile = jarFile2;
                try {
                    eh.a(th, "DyLoader", "verify");
                    return false;
                } finally {
                    if (jarFile != null) {
                        try {
                            jarFile.close();
                        } catch (Throwable unused4) {
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private boolean a(dt dtVar, da daVar, String str) {
        if (a(new File(str))) {
            return eh.a(dtVar, eb.a(this.a, daVar.a(), daVar.b()), str, daVar);
        }
        return false;
    }

    private boolean a(dt dtVar, String str, String str2) {
        String strA = eb.a(this.a, str);
        if (eh.a(dtVar, str, strA, this.e)) {
            return true;
        }
        if (eb$a.a(dtVar, str) != null) {
            return false;
        }
        if (!TextUtils.isEmpty(this.f)) {
            eb$a.a(dtVar, new ee$a(str, cx.a(strA), this.e.a(), this.e.b(), str2).a("useod").a(), ee.b(str));
        }
        return true;
    }

    private void a(dt dtVar, File file) {
        ee eeVarA = eb$a.a(dtVar, file.getName());
        if (eeVarA != null) {
            this.f = eeVarA.e();
        }
    }

    public void a(String str, String str2) throws Exception {
        eg$a eg_a = null;
        try {
            if (this.c != null) {
                return;
            }
            eg$a eg_aA = eg.b().a(this.e);
            if (eg_aA != null) {
                eg_aA.a = true;
            }
            b();
            if (!eg_aA.b) {
                this.c = DexFile.loadDex(str, str2, 0);
                try {
                    eg_aA.a = false;
                    synchronized (eg_aA) {
                        eg_aA.notify();
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            throw new Exception("file is downloading");
        } catch (Throwable th) {
            try {
                eh.a(th, "dLoader", "loadFile");
                throw new Exception("load file fail");
            } catch (Throwable th2) {
                if (0 != 0) {
                    try {
                        eg_a.a = false;
                        synchronized (eg_a) {
                            try {
                                eg_a.notify();
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                }
                throw th2;
            }
        }
    }
}
