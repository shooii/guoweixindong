package cn.jiguang.y;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$1 implements FileFilter {
    @Override // java.io.FileFilter
    public boolean accept(File file) {
        return (file.getName().length() == 24 || file.getName().equals("0")) ? false : true;
    }
}
