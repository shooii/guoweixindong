package cn.jiguang.av;

import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$1 extends ThreadLocal<SimpleDateFormat> {
    public SimpleDateFormat a() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.ROOT);
        simpleDateFormat.setTimeZone(e.d());
        return simpleDateFormat;
    }

    @Override // java.lang.ThreadLocal
    public /* synthetic */ SimpleDateFormat initialValue() {
        return a();
    }
}
