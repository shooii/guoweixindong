package cn.jiguang.commons.r;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import cn.jiguang.commons.L.ad;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private Context a;

    public a(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005a A[Catch: all -> 0x006b, Exception -> 0x0070, TRY_ENTER, TryCatch #8 {Exception -> 0x0070, all -> 0x006b, blocks: (B:20:0x005a, B:22:0x0060, B:27:0x0076), top: B:57:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0060 A[Catch: all -> 0x006b, Exception -> 0x0070, TryCatch #8 {Exception -> 0x0070, all -> 0x006b, blocks: (B:20:0x005a, B:22:0x0060, B:27:0x0076), top: B:57:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0076 A[Catch: all -> 0x006b, Exception -> 0x0070, TRY_LEAVE, TryCatch #8 {Exception -> 0x0070, all -> 0x006b, blocks: (B:20:0x005a, B:22:0x0060, B:27:0x0076), top: B:57:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:? A[SYNTHETIC] */
    public String a(int i, String str) throws Throwable {
        Throwable th;
        Exception exc;
        Cursor cursor;
        Exception exc2;
        StringBuilder sb;
        String strD;
        Uri uri;
        Cursor cursorQuery;
        StringBuilder sb2;
        Cursor cursor2 = null;
        string = null;
        string = null;
        string = null;
        String string = null;
        try {
            try {
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            uri = null;
                        } else {
                            String strD2 = ad.d("HDjJBOCwNx0aZi+Z7p83oR6X29bt13JSzReihhERik1FXRr9EgPkoDQnyVgIu2tARnCHNUAAn6DU1ZkzxwPHKA==");
                            sb2 = new StringBuilder();
                            sb2.append(strD2);
                        }
                        cursorQuery = this.a.getContentResolver().query(uri, null, null, null, null);
                        if (cursorQuery != null) {
                            cn.jiguang.commons.w.a.a("VivoDB", "return cursor is null,return");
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
                                cn.jiguang.commons.w.a.a("VivoDB", sb.toString());
                            }
                        }
                        return string;
                    }
                    String strD3 = ad.d("HDjJBOCwNx0aZi+Z7p83oR6X29bt13JSzReihhERik1mRRRjMzvkebo9eb3zqoVhCi2GjcOItUY/+C68T3lxGg==");
                    sb2 = new StringBuilder();
                    sb2.append(strD3);
                    sb2.append(str);
                    strD = sb2.toString();
                } else {
                    strD = ad.d("HDjJBOCwNx0aZi+Z7p83oR6X29bt13JSzReihhERik1zTqeaHqknpahXd0Fww8QTTjy7MHX7/1f2JKNuxQ9omA==");
                }
                if (cursorQuery != null) {
                    cn.jiguang.commons.w.a.a("VivoDB", "return cursor is null,return");
                } else if (cursorQuery.moveToNext()) {
                    string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e2) {
                cursor = cursorQuery;
                exc = e2;
                try {
                    cn.jiguang.commons.w.a.f("VivoDB", "get id error: " + exc.getMessage());
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Exception e3) {
                            exc2 = e3;
                            sb = new StringBuilder("close cursor error: ");
                            sb.append(exc2.getMessage());
                            cn.jiguang.commons.w.a.a("VivoDB", sb.toString());
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        throw th;
                    }
                    try {
                        cursor2.close();
                        throw th;
                    } catch (Exception e4) {
                        cn.jiguang.commons.w.a.a("VivoDB", "close cursor error: " + e4.getMessage());
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                cursor2 = cursorQuery;
                th = th3;
                if (cursor2 != null) {
                    throw th;
                }
                cursor2.close();
                throw th;
            }
            uri = Uri.parse(strD);
            cursorQuery = this.a.getContentResolver().query(uri, null, null, null, null);
        } catch (Exception e5) {
            exc = e5;
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
        }
        return string;
    }
}
