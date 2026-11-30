package com.tencent.bugly.crashreport.crash.jni;

import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.proguard.al;
import com.tencent.bugly.proguard.ap;
import com.tencent.bugly.proguard.at;
import com.tencent.bugly.proguard.be;
import java.io.File;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class NativeCrashHandler$1 implements Runnable {
    final /* synthetic */ NativeCrashHandler a;

    public NativeCrashHandler$1(NativeCrashHandler nativeCrashHandler) {
        this.a = nativeCrashHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!ap.a(NativeCrashHandler.a(this.a), "native_record_lock")) {
            al.a("[Native] Failed to lock file for handling native crash record.", new Object[0]);
            return;
        }
        if (!NativeCrashHandler.a()) {
            NativeCrashHandler.a(this.a, "false");
        }
        CrashDetailBean crashDetailBeanA = be.a(NativeCrashHandler.a(this.a), NativeCrashHandler.b(), NativeCrashHandler.b(this.a));
        if (crashDetailBeanA != null) {
            al.a("[Native] Get crash from native record.", new Object[0]);
            if (!NativeCrashHandler.c(this.a).a(crashDetailBeanA, true)) {
                NativeCrashHandler.c(this.a).b(crashDetailBeanA, false);
            }
            be.a(false, NativeCrashHandler.b());
        }
        NativeCrashHandler nativeCrashHandler = this.a;
        long jB = ap.b() - at.j;
        long jB2 = ap.b() + 86400000;
        File file = new File(NativeCrashHandler.a);
        if (file.exists() && file.isDirectory()) {
            try {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                    Arrays.sort(fileArrListFiles, new NativeCrashHandler$2(nativeCrashHandler));
                    long length = 0;
                    int i = 0;
                    int i2 = 0;
                    for (File file2 : fileArrListFiles) {
                        long jLastModified = file2.lastModified();
                        length += file2.length();
                        if (jLastModified < jB || jLastModified >= jB2 || length >= at.i) {
                            al.a("[Native] Delete record file: %s", file2.getAbsolutePath());
                            i++;
                            if (file2.delete()) {
                                i2++;
                            }
                        }
                    }
                    al.c("[Native] Number of record files overdue: %d, has deleted: %d", Integer.valueOf(i), Integer.valueOf(i2));
                }
            } catch (Throwable th) {
                al.a(th);
            }
        }
        ap.b(NativeCrashHandler.a(this.a), "native_record_lock");
    }
}
