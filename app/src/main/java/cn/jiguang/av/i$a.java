package cn.jiguang.av;

import android.text.TextUtils;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i$a implements FileFilter {
    public static final i$a a = new i$a(true, false);
    public static final i$a b = new i$a(false, true);
    private final boolean c;
    private final boolean d;
    private final String e;
    private final int f;

    public i$a(boolean z, boolean z2) {
        this.c = z;
        this.d = z2;
        this.e = null;
        this.f = 0;
    }

    public static i$a a(String str) {
        return new i$a(false, true, str, 3);
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        if (this.c && !file.isFile()) {
            return false;
        }
        if (this.d && !file.isDirectory()) {
            return false;
        }
        if (TextUtils.isEmpty(this.e)) {
            return true;
        }
        int i = this.f;
        if (i == 1) {
            return file.getName().startsWith(this.e);
        }
        if (i == 2) {
            return file.getName().endsWith(this.e);
        }
        if (i == 3) {
            return file.getName().equals(this.e);
        }
        if (i != 4) {
            return false;
        }
        return file.getName().contains(this.e);
    }

    public i$a(boolean z, boolean z2, String str, int i) {
        this.e = str;
        this.f = i;
        this.c = z;
        this.d = z2;
    }
}
