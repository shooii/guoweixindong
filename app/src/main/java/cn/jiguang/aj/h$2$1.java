package cn.jiguang.aj;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h$2$1 implements FilenameFilter {
    final /* synthetic */ h$2 a;

    public h$2$1(h$2 h_2) {
        this.a = h_2;
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return str.endsWith(".envelope");
    }
}
