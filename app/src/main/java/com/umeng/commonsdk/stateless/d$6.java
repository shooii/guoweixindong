package com.umeng.commonsdk.stateless;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class d$6 implements Comparator<File> {
    public int a(File file, File file2) {
        if (file == null || file2 == null || file.lastModified() >= file2.lastModified()) {
            return (file == null || file2 == null || file.lastModified() != file2.lastModified()) ? 1 : 0;
        }
        return -1;
    }

    @Override // java.util.Comparator
    public /* synthetic */ int compare(File file, File file2) {
        return a(file, file2);
    }
}
