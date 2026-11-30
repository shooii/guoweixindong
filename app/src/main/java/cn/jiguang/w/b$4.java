package cn.jiguang.w;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$4 implements Comparator<File> {
    public int a(File file, File file2) {
        return Long.compare(file.lastModified(), file2.lastModified());
    }

    @Override // java.util.Comparator
    public /* synthetic */ int compare(File file, File file2) {
        return a(file, file2);
    }
}
