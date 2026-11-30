package cn.jiguang.av;

import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$a extends ThreadLocal<SimpleDateFormat> {
    private String a;

    public e$a(String str) {
        this.a = str;
    }

    public SimpleDateFormat a() {
        return new SimpleDateFormat(this.a, Locale.ENGLISH);
    }

    @Override // java.lang.ThreadLocal
    public /* synthetic */ SimpleDateFormat initialValue() {
        return a();
    }
}
