package com.tencent.bugly.proguard;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.umeng.analytics.pro.bz;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class w {
    public static boolean a = false;
    private static w b;
    private static x c;

    private w(Context context, List<o> list) {
        c = new x(context, list);
    }

    private synchronized boolean b(y yVar) {
        ContentValues contentValuesD;
        SQLiteDatabase writableDatabase = null;
        try {
            writableDatabase = c.getWritableDatabase();
            if (writableDatabase == null || (contentValuesD = d(yVar)) == null) {
                if (a && writableDatabase != null) {
                    writableDatabase.close();
                }
                return false;
            }
            long jReplace = writableDatabase.replace("t_pf", bz.d, contentValuesD);
            if (jReplace < 0) {
                if (a) {
                    writableDatabase.close();
                }
                return false;
            }
            al.c("[Database] insert %s success.", "t_pf");
            yVar.a = jReplace;
            if (a) {
                writableDatabase.close();
            }
            return true;
        } catch (Throwable th) {
            try {
                if (!al.a(th)) {
                    th.printStackTrace();
                }
                return false;
            } finally {
                if (a && writableDatabase != null) {
                    writableDatabase.close();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00c8 A[Catch: all -> 0x0027, PHI: r2
  0x00c8: PHI (r2v2 android.database.sqlite.SQLiteDatabase) = (r2v1 android.database.sqlite.SQLiteDatabase), (r2v3 android.database.sqlite.SQLiteDatabase) binds: [B:55:0x00c6, B:41:0x00a9] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {all -> 0x0027, blocks: (B:9:0x0023, B:12:0x002b, B:14:0x002f, B:32:0x0095, B:34:0x009c, B:52:0x00bf, B:53:0x00c2, B:56:0x00c8, B:60:0x00cf, B:61:0x00d2, B:64:0x00d8, B:65:0x00db, B:39:0x00a5, B:45:0x00b0, B:47:0x00b6), top: B:72:0x0002, inners: #3 }] */
    private synchronized List<y> c(int i) {
        Throwable th;
        SQLiteDatabase writableDatabase;
        Cursor cursorQuery;
        try {
            try {
                writableDatabase = c.getWritableDatabase();
                if (writableDatabase == null) {
                    if (a && writableDatabase != null) {
                        writableDatabase.close();
                    }
                    return null;
                }
                try {
                    String strConcat = "_id = ".concat(String.valueOf(i));
                    cursorQuery = writableDatabase.query("t_pf", null, strConcat, null, null, null, null);
                    if (cursorQuery == null) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (a) {
                            writableDatabase.close();
                        }
                        return null;
                    }
                    try {
                        StringBuilder sb = new StringBuilder();
                        ArrayList arrayList = new ArrayList();
                        while (cursorQuery.moveToNext()) {
                            y yVarB = b(cursorQuery);
                            if (yVarB != null) {
                                arrayList.add(yVarB);
                            } else {
                                try {
                                    String string = cursorQuery.getString(cursorQuery.getColumnIndex(bz.e));
                                    sb.append(" or _tp = ");
                                    sb.append(string);
                                } catch (Throwable unused) {
                                    al.d("[Database] unknown id.", new Object[0]);
                                }
                            }
                        }
                        if (sb.length() > 0) {
                            sb.append(" and _id = ");
                            sb.append(i);
                            al.d("[Database] deleted %s illegal data %d.", "t_pf", Integer.valueOf(writableDatabase.delete("t_pf", strConcat.substring(4), null)));
                        }
                        cursorQuery.close();
                        if (a) {
                            writableDatabase.close();
                        }
                        return arrayList;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            if (!al.a(th)) {
                                th.printStackTrace();
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            if (a && writableDatabase != null) {
                                writableDatabase.close();
                            }
                            return null;
                        } catch (Throwable th3) {
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            if (!a || writableDatabase == null) {
                                throw th3;
                            }
                            writableDatabase.close();
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    cursorQuery = null;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        } catch (Throwable th6) {
            th = th6;
            writableDatabase = null;
            cursorQuery = null;
        }
    }

    private static ContentValues d(y yVar) {
        if (yVar != null && !ap.b(yVar.f)) {
            try {
                ContentValues contentValues = new ContentValues();
                long j = yVar.a;
                if (j > 0) {
                    contentValues.put(bz.d, Long.valueOf(j));
                }
                contentValues.put(bz.e, yVar.f);
                contentValues.put("_tm", Long.valueOf(yVar.e));
                byte[] bArr = yVar.g;
                if (bArr != null) {
                    contentValues.put("_dt", bArr);
                }
                return contentValues;
            } catch (Throwable th) {
                if (!al.a(th)) {
                    th.printStackTrace();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ae A[Catch: all -> 0x00b2, TRY_LEAVE, TryCatch #1 {all -> 0x00b2, blocks: (B:42:0x00a8, B:44:0x00ae), top: B:64:0x00a8, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b7 A[Catch: all -> 0x0031, TRY_ENTER, TryCatch #0 {all -> 0x0031, blocks: (B:3:0x0001, B:14:0x002d, B:17:0x0035, B:19:0x0039, B:37:0x009c, B:39:0x00a3, B:49:0x00b7, B:50:0x00ba, B:52:0x00be, B:54:0x00c4, B:55:0x00c7, B:57:0x00cb, B:58:0x00ce, B:42:0x00a8, B:44:0x00ae), top: B:63:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00be A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:3:0x0001, B:14:0x002d, B:17:0x0035, B:19:0x0039, B:37:0x009c, B:39:0x00a3, B:49:0x00b7, B:50:0x00ba, B:52:0x00be, B:54:0x00c4, B:55:0x00c7, B:57:0x00cb, B:58:0x00ce, B:42:0x00a8, B:44:0x00ae), top: B:63:0x0001, inners: #1 }] */
    public final synchronized List<y> a(int i) {
        String strConcat;
        Throwable th;
        Cursor cursor;
        try {
            SQLiteDatabase writableDatabase = c.getWritableDatabase();
            if (writableDatabase != null) {
                if (i >= 0) {
                    try {
                        strConcat = "_tp = ".concat(String.valueOf(i));
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = null;
                        try {
                            if (!al.a(th)) {
                                th.printStackTrace();
                            }
                            if (cursor != null) {
                                cursor.close();
                            }
                            if (a) {
                                writableDatabase.close();
                            }
                            return null;
                        } catch (Throwable th3) {
                            if (cursor != null) {
                                cursor.close();
                            }
                            if (!a) {
                                throw th3;
                            }
                            writableDatabase.close();
                            throw th3;
                        }
                    }
                } else {
                    strConcat = null;
                }
                Cursor cursorQuery = writableDatabase.query("t_lr", null, strConcat, null, null, null, null);
                if (cursorQuery == null) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (a) {
                        writableDatabase.close();
                    }
                    return null;
                }
                try {
                    StringBuilder sb = new StringBuilder();
                    ArrayList arrayList = new ArrayList();
                    while (cursorQuery.moveToNext()) {
                        y yVarA = a(cursorQuery);
                        if (yVarA != null) {
                            arrayList.add(yVarA);
                        } else {
                            try {
                                long j = cursorQuery.getLong(cursorQuery.getColumnIndex(bz.d));
                                sb.append(" or _id = ");
                                sb.append(j);
                            } catch (Throwable unused) {
                                al.d("[Database] unknown id.", new Object[0]);
                            }
                        }
                    }
                    String string = sb.toString();
                    if (string.length() > 0) {
                        al.d("[Database] deleted %s illegal data %d", "t_lr", Integer.valueOf(writableDatabase.delete("t_lr", string.substring(4), null)));
                    }
                    cursorQuery.close();
                    if (a) {
                        writableDatabase.close();
                    }
                    return arrayList;
                } catch (Throwable th4) {
                    cursor = cursorQuery;
                    th = th4;
                    if (!al.a(th)) {
                        th.printStackTrace();
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (a) {
                        writableDatabase.close();
                    }
                    return null;
                }
            }
            return null;
        } catch (Throwable th5) {
            throw th5;
        }
    }

    public final synchronized void b(int i) {
        String strConcat;
        SQLiteDatabase writableDatabase = c.getWritableDatabase();
        if (writableDatabase != null) {
            if (i >= 0) {
                try {
                    strConcat = "_tp = ".concat(String.valueOf(i));
                } catch (Throwable th) {
                    try {
                        if (!al.a(th)) {
                            th.printStackTrace();
                        }
                        if (a) {
                            return;
                        }
                    } finally {
                        if (a) {
                            writableDatabase.close();
                        }
                    }
                }
            } else {
                strConcat = null;
            }
            al.c("[Database] deleted %s data %d", "t_lr", Integer.valueOf(writableDatabase.delete("t_lr", strConcat, null)));
            if (a) {
                writableDatabase.close();
            }
        }
    }

    private static y b(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            y yVar = new y();
            yVar.a = cursor.getLong(cursor.getColumnIndex(bz.d));
            yVar.e = cursor.getLong(cursor.getColumnIndex("_tm"));
            yVar.f = cursor.getString(cursor.getColumnIndex(bz.e));
            yVar.g = cursor.getBlob(cursor.getColumnIndex("_dt"));
            return yVar;
        } catch (Throwable th) {
            if (!al.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    public static /* synthetic */ long a(w wVar, String str, ContentValues contentValues, v vVar) {
        return wVar.a(str, contentValues, vVar);
    }

    public static /* synthetic */ Cursor a(w wVar, boolean z, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6, v vVar) {
        return wVar.a(z, str, strArr, str2, strArr2, str3, str4, str5, str6, vVar);
    }

    public static /* synthetic */ Map a(w wVar, int i, v vVar) {
        return wVar.a(i, vVar);
    }

    public static /* synthetic */ boolean a(w wVar, int i, String str, v vVar) {
        return wVar.a(i, str, vVar);
    }

    public static /* synthetic */ boolean a(w wVar, int i, String str, byte[] bArr, v vVar) {
        return wVar.a(i, str, bArr, vVar);
    }

    public static synchronized w a(Context context, List<o> list) {
        w wVar;
        wVar = b;
        if (wVar == null) {
            wVar = new w(context, list);
            b = wVar;
        }
        return wVar;
    }

    public static synchronized w a() {
        return b;
    }

    public final Cursor a(String str, String[] strArr, String str2) {
        return a(str, strArr, str2, (String) null, (String) null);
    }

    public final Cursor a(String str, String[] strArr, String str2, String str3, String str4) {
        return a(false, str, strArr, str2, null, null, null, str3, str4, null);
    }

    private static ContentValues c(y yVar) {
        if (yVar == null) {
            return null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            long j = yVar.a;
            if (j > 0) {
                contentValues.put(bz.d, Long.valueOf(j));
            }
            contentValues.put(bz.e, Integer.valueOf(yVar.b));
            contentValues.put("_pc", yVar.c);
            contentValues.put("_th", yVar.d);
            contentValues.put("_tm", Long.valueOf(yVar.e));
            byte[] bArr = yVar.g;
            if (bArr != null) {
                contentValues.put("_dt", bArr);
            }
            return contentValues;
        } catch (Throwable th) {
            if (!al.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    public final int a(String str, String str2) {
        return a(str, str2, (String[]) null, (v) null);
    }

    public final synchronized long a(String str, ContentValues contentValues, v vVar) {
        long j;
        j = -1;
        SQLiteDatabase writableDatabase = null;
        try {
            writableDatabase = c.getWritableDatabase();
            if (writableDatabase != null && contentValues != null) {
                long jReplace = writableDatabase.replace(str, bz.d, contentValues);
                if (jReplace >= 0) {
                    al.c("[Database] insert %s success.", str);
                } else {
                    al.d("[Database] replace %s error.", str);
                }
                j = jReplace;
            }
            if (a && writableDatabase != null) {
                writableDatabase.close();
            }
        } catch (Throwable th) {
            try {
                if (!al.a(th)) {
                    th.printStackTrace();
                }
                if (a && 0 != 0) {
                }
            } catch (Throwable th2) {
                if (a && 0 != 0) {
                    writableDatabase.close();
                }
                throw th2;
            }
        }
        return j;
    }

    private synchronized Cursor a(boolean z, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6, v vVar) {
        Cursor cursorQuery;
        cursorQuery = null;
        try {
            SQLiteDatabase writableDatabase = c.getWritableDatabase();
            if (writableDatabase != null) {
                cursorQuery = writableDatabase.query(z, str, strArr, str2, strArr2, str3, str4, str5, str6);
            }
        } catch (Throwable th) {
            if (!al.a(th)) {
                th.printStackTrace();
            }
        }
        return cursorQuery;
    }

    private synchronized int a(String str, String str2, String[] strArr, v vVar) {
        int iDelete;
        iDelete = 0;
        SQLiteDatabase writableDatabase = null;
        try {
            writableDatabase = c.getWritableDatabase();
            iDelete = writableDatabase != null ? writableDatabase.delete(str, str2, strArr) : 0;
            if (a && writableDatabase != null) {
                writableDatabase.close();
            }
        } catch (Throwable th) {
            try {
                if (!al.a(th)) {
                    th.printStackTrace();
                }
                if (a && writableDatabase != null) {
                }
            } catch (Throwable th2) {
                if (a && writableDatabase != null) {
                    writableDatabase.close();
                }
                throw th2;
            }
        }
        return iDelete;
    }

    public final boolean a(int i, String str, byte[] bArr, boolean z) {
        if (!z) {
            w$a w_a = new w$a(this);
            w_a.a(i, str, bArr);
            ak.a().a(w_a);
            return true;
        }
        return a(i, str, bArr, (v) null);
    }

    private boolean a(int i, String str, byte[] bArr, v vVar) {
        try {
            y yVar = new y();
            yVar.a = i;
            yVar.f = str;
            yVar.e = System.currentTimeMillis();
            yVar.g = bArr;
            return b(yVar);
        } catch (Throwable th) {
            if (al.a(th)) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    public final Map<String, byte[]> a(int i, v vVar) {
        HashMap map = null;
        try {
            List<y> listC = c(i);
            if (listC == null) {
                return null;
            }
            HashMap map2 = new HashMap();
            try {
                for (y yVar : listC) {
                    byte[] bArr = yVar.g;
                    if (bArr != null) {
                        map2.put(yVar.f, bArr);
                    }
                }
                return map2;
            } catch (Throwable th) {
                th = th;
                map = map2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (!al.a(th)) {
            th.printStackTrace();
        }
        return map;
    }

    public final synchronized boolean a(y yVar) {
        ContentValues contentValuesC;
        SQLiteDatabase writableDatabase = null;
        try {
            writableDatabase = c.getWritableDatabase();
            if (writableDatabase != null && (contentValuesC = c(yVar)) != null) {
                long jReplace = writableDatabase.replace("t_lr", bz.d, contentValuesC);
                if (jReplace >= 0) {
                    al.c("[Database] insert %s success.", "t_lr");
                    yVar.a = jReplace;
                    if (a) {
                        writableDatabase.close();
                    }
                    return true;
                }
                if (a) {
                    writableDatabase.close();
                }
                return false;
            }
            if (a && writableDatabase != null) {
                writableDatabase.close();
            }
            return false;
        } catch (Throwable th) {
            try {
                if (!al.a(th)) {
                    th.printStackTrace();
                }
                return false;
            } finally {
                if (a && writableDatabase != null) {
                    writableDatabase.close();
                }
            }
        }
    }

    public static /* synthetic */ int a(w wVar, String str, String str2, String[] strArr, v vVar) {
        return wVar.a(str, str2, strArr, vVar);
    }

    public final synchronized void a(List<y> list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    SQLiteDatabase writableDatabase = c.getWritableDatabase();
                    if (writableDatabase != null) {
                        StringBuilder sb = new StringBuilder();
                        for (y yVar : list) {
                            sb.append(" or _id = ");
                            sb.append(yVar.a);
                        }
                        String string = sb.toString();
                        if (string.length() > 0) {
                            string = string.substring(4);
                        }
                        sb.setLength(0);
                        try {
                            al.c("[Database] deleted %s data %d", "t_lr", Integer.valueOf(writableDatabase.delete("t_lr", string, null)));
                            if (a) {
                                writableDatabase.close();
                            }
                        } catch (Throwable th) {
                            try {
                                if (!al.a(th)) {
                                    th.printStackTrace();
                                }
                                if (a) {
                                }
                            } finally {
                                if (a) {
                                    writableDatabase.close();
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static y a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            y yVar = new y();
            yVar.a = cursor.getLong(cursor.getColumnIndex(bz.d));
            yVar.b = cursor.getInt(cursor.getColumnIndex(bz.e));
            yVar.c = cursor.getString(cursor.getColumnIndex("_pc"));
            yVar.d = cursor.getString(cursor.getColumnIndex("_th"));
            yVar.e = cursor.getLong(cursor.getColumnIndex("_tm"));
            yVar.g = cursor.getBlob(cursor.getColumnIndex("_dt"));
            return yVar;
        } catch (Throwable th) {
            if (!al.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    private synchronized boolean a(int i, String str, v vVar) {
        boolean z;
        String strConcat;
        z = false;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase writableDatabase = c.getWritableDatabase();
            if (writableDatabase != null) {
                try {
                    if (ap.b(str)) {
                        strConcat = "_id = ".concat(String.valueOf(i));
                    } else {
                        strConcat = "_id = " + i + " and _tp = \"" + str + "\"";
                    }
                    int iDelete = writableDatabase.delete("t_pf", strConcat, null);
                    al.c("[Database] deleted %s data %d", "t_pf", Integer.valueOf(iDelete));
                    if (iDelete > 0) {
                        z = true;
                    }
                } catch (Throwable th) {
                    th = th;
                    sQLiteDatabase = writableDatabase;
                    try {
                        if (!al.a(th)) {
                            th.printStackTrace();
                        }
                        if (a && sQLiteDatabase != null) {
                            sQLiteDatabase.close();
                        }
                    } catch (Throwable th2) {
                        if (a && sQLiteDatabase != null) {
                            sQLiteDatabase.close();
                        }
                        throw th2;
                    }
                }
            }
            if (a && writableDatabase != null) {
                writableDatabase.close();
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return z;
    }
}
