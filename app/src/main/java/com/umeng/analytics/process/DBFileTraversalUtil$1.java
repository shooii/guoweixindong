package com.umeng.analytics.process;

import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.utils.FileLockCallback;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DBFileTraversalUtil$1 implements Runnable {
    final /* synthetic */ File a;
    final /* synthetic */ FileLockCallback b;
    final /* synthetic */ DBFileTraversalUtil$a c;

    public DBFileTraversalUtil$1(File file, FileLockCallback fileLockCallback, DBFileTraversalUtil$a dBFileTraversalUtil$a) {
        this.a = file;
        this.b = fileLockCallback;
        this.c = dBFileTraversalUtil$a;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            for (File file : this.a.listFiles()) {
                if (file.getName().endsWith(a.d)) {
                    DBFileTraversalUtil.a().doFileOperateion(file, this.b);
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> file: " + file.getName());
                }
            }
            DBFileTraversalUtil$a dBFileTraversalUtil$a = this.c;
            if (dBFileTraversalUtil$a != null) {
                dBFileTraversalUtil$a.a();
            }
        } catch (Throwable unused) {
        }
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> end *** ");
    }
}
