package cn.jiguang.y;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$5 implements Comparator<File> {
    public int a(File file, File file2) {
        long jLastModified = file.lastModified() - file2.lastModified();
        if (jLastModified < 0) {
            return 1;
        }
        return jLastModified == 0 ? 0 : -1;
    }

    @Override // java.util.Comparator
    public /* synthetic */ int compare(File file, File file2) {
        return a(file, file2);
    }
}
