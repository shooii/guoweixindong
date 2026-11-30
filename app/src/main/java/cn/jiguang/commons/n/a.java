package cn.jiguang.commons.n;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import cn.jiguang.commons.L.ad;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private Context a;
    private String c;

    public a(Context context) {
        this.c = "";
        this.a = context;
        this.c = ad.d("SyfFpc71r1BITMlIo0m1Vt2cR3sdiPGnMd0WMSsF4yU8+J95KN/jHVtZShu2ONYO");
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [cn.jiguang.commons.n.a] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public String a(String str) throws Throwable {
        Throwable th;
        Exception exc;
        Exception exc2;
        StringBuilder sb;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        ?? r4 = 0;
        string = null;
        string = null;
        string = null;
        String string = null;
        try {
            try {
                Cursor cursorQuery = this.a.getContentResolver().query(Uri.parse(this.c), null, null, new String[]{str}, null);
                try {
                    if (cursorQuery == null) {
                        cn.jiguang.commons.w.a.a("MeizuDB", "return cursor is null,return");
                    } else if (cursorQuery.moveToNext()) {
                        string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                    }
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Exception e) {
                            exc2 = e;
                            sb = new StringBuilder("close cursor error: ");
                            sb.append(exc2.getMessage());
                            cn.jiguang.commons.w.a.a("MeizuDB", sb.toString());
                        }
                    }
                } catch (Exception e2) {
                    exc = e2;
                    this = cursorQuery;
                    cn.jiguang.commons.w.a.f("MeizuDB", "getId error: " + exc.getMessage());
                    if (this != 0) {
                        try {
                            this.close();
                        } catch (Exception e3) {
                            exc2 = e3;
                            sb = new StringBuilder("close cursor error: ");
                            sb.append(exc2.getMessage());
                            cn.jiguang.commons.w.a.a("MeizuDB", sb.toString());
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                r4 = this;
                if (r4 != 0) {
                    throw th;
                }
                try {
                    r4.close();
                    throw th;
                } catch (Exception e4) {
                    cn.jiguang.commons.w.a.a("MeizuDB", "close cursor error: " + e4.getMessage());
                    throw th;
                }
            }
        } catch (Exception e5) {
            exc = e5;
            this = 0;
        } catch (Throwable th3) {
            th = th3;
            if (r4 != 0) {
                throw th;
            }
            r4.close();
            throw th;
        }
        return string;
    }
}
