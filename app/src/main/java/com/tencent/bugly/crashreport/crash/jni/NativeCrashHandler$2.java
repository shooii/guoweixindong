package com.tencent.bugly.crashreport.crash.jni;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class NativeCrashHandler$2 implements Comparator<File> {
    final /* synthetic */ NativeCrashHandler a;

    public NativeCrashHandler$2(NativeCrashHandler nativeCrashHandler) {
        this.a = nativeCrashHandler;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(File file, File file2) {
        return Long.compare(file2.lastModified(), file.lastModified());
    }
}
