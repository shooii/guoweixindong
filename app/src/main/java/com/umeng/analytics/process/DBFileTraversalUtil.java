package com.umeng.analytics.process;

import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DBFileTraversalUtil {
    private static ExecutorService a = Executors.newSingleThreadExecutor();
    private static FileLockUtil b = new FileLockUtil();

    public static /* synthetic */ FileLockUtil a() {
        return b;
    }

    public static void traverseDBFiles(String str, FileLockCallback fileLockCallback, DBFileTraversalUtil$a dBFileTraversalUtil$a) {
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            a.execute(new DBFileTraversalUtil$1(file, fileLockCallback, dBFileTraversalUtil$a));
        }
    }
}
