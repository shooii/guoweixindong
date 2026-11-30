package com.amap.api.mapcore2d;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dt {
    private static Map<Class<? extends ds>, ds> d = new HashMap();
    private dw a;
    private SQLiteDatabase b;
    private ds c;

    public dt(Context context, ds dsVar) {
        ds dsVar2;
        try {
            dsVar2 = dsVar;
            try {
                this.a = new dw(context.getApplicationContext(), dsVar.a(), null, dsVar.b(), dsVar2);
            } catch (Throwable th) {
                th = th;
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            th = th2;
            dsVar2 = dsVar;
        }
        this.c = dsVar2;
    }

    private SQLiteDatabase b(boolean z) {
        try {
            SQLiteDatabase sQLiteDatabase = this.b;
            if (sQLiteDatabase == null || sQLiteDatabase.isReadOnly()) {
                SQLiteDatabase sQLiteDatabase2 = this.b;
                if (sQLiteDatabase2 != null) {
                    sQLiteDatabase2.close();
                }
                this.b = this.a.getWritableDatabase();
            }
        } catch (Throwable th) {
            dl.a(th, "dbs", "gwd");
        }
        return this.b;
    }

    public <T> List<T> a(String str, Class<T> cls, boolean z) {
        Throwable th;
        Cursor cursorQuery;
        Throwable th2;
        String str2;
        synchronized (this.c) {
            try {
                ArrayList arrayList = new ArrayList();
                du duVarB = b(cls);
                String strA = a(duVarB);
                SQLiteDatabase sQLiteDatabaseA = this.b;
                if (sQLiteDatabaseA == null) {
                    sQLiteDatabaseA = a(z);
                    this.b = sQLiteDatabaseA;
                }
                if (sQLiteDatabaseA == null || TextUtils.isEmpty(strA) || str == null) {
                    return arrayList;
                }
                try {
                    cursorQuery = this.b.query(strA, null, str, null, null, null, null);
                    try {
                        if (cursorQuery == null) {
                            this.b.close();
                            this.b = null;
                            if (cursorQuery != null) {
                                try {
                                    cursorQuery.close();
                                } catch (Throwable th3) {
                                    if (!z) {
                                        dl.a(th3, "dbs", "sld");
                                    }
                                }
                            }
                            try {
                                SQLiteDatabase sQLiteDatabase = this.b;
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.close();
                                    this.b = null;
                                }
                            } catch (Throwable th4) {
                                if (!z) {
                                    dl.a(th4, "dbs", "sld");
                                }
                            }
                            return arrayList;
                        }
                        while (cursorQuery.moveToNext()) {
                            arrayList.add(a(cursorQuery, cls, duVarB));
                        }
                        try {
                            cursorQuery.close();
                        } catch (Throwable th5) {
                            if (!z) {
                                dl.a(th5, "dbs", "sld");
                            }
                        }
                        try {
                            SQLiteDatabase sQLiteDatabase2 = this.b;
                            if (sQLiteDatabase2 != null) {
                                sQLiteDatabase2.close();
                                this.b = null;
                            }
                        } catch (Throwable th6) {
                            th2 = th6;
                            if (!z) {
                                str2 = "dbs";
                                dl.a(th2, str2, "sld");
                            }
                        }
                        return arrayList;
                    } catch (Throwable th7) {
                        th = th7;
                        if (!z) {
                            try {
                                dl.a(th, "dbs", "sld");
                            } catch (Throwable th8) {
                                if (cursorQuery != null) {
                                    try {
                                        cursorQuery.close();
                                    } catch (Throwable th9) {
                                        if (!z) {
                                            dl.a(th9, "dbs", "sld");
                                        }
                                    }
                                }
                                try {
                                    SQLiteDatabase sQLiteDatabase3 = this.b;
                                    if (sQLiteDatabase3 == null) {
                                        throw th8;
                                    }
                                    sQLiteDatabase3.close();
                                    this.b = null;
                                    throw th8;
                                } catch (Throwable th10) {
                                    if (z) {
                                        throw th8;
                                    }
                                    dl.a(th10, "dbs", "sld");
                                    throw th8;
                                }
                            }
                        }
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Throwable th11) {
                                if (!z) {
                                    dl.a(th11, "dbs", "sld");
                                }
                            }
                        }
                        try {
                            SQLiteDatabase sQLiteDatabase4 = this.b;
                            if (sQLiteDatabase4 != null) {
                                sQLiteDatabase4.close();
                                this.b = null;
                            }
                        } catch (Throwable th12) {
                            th2 = th12;
                            if (!z) {
                                str2 = "dbs";
                                dl.a(th2, str2, "sld");
                            }
                        }
                    }
                } catch (Throwable th13) {
                    th = th13;
                    cursorQuery = null;
                }
                throw th;
            } catch (Throwable th14) {
                throw th14;
            }
        }
    }

    public <T> List<T> b(String str, Class<T> cls) {
        return a(str, (Class) cls, false);
    }

    private <T> du b(Class<T> cls) {
        Annotation annotation = cls.getAnnotation(du.class);
        if (a(annotation)) {
            return (du) annotation;
        }
        return null;
    }

    public static synchronized ds a(Class<? extends ds> cls) throws IllegalAccessException, InstantiationException {
        try {
            if (d.get(cls) == null) {
                d.put(cls, cls.newInstance());
            }
        } catch (Throwable th) {
            throw th;
        }
        return d.get(cls);
    }

    public static String a(Map<String, String> map) {
        if (map == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (String str : map.keySet()) {
            if (z) {
                sb.append(str);
                sb.append(" = '");
                sb.append(map.get(str));
                sb.append("'");
                z = false;
            } else {
                sb.append(" and ");
                sb.append(str);
                sb.append(" = '");
                sb.append(map.get(str));
                sb.append("'");
            }
        }
        return sb.toString();
    }

    public <T> void a(String str, Class<T> cls) {
        SQLiteDatabase sQLiteDatabase;
        synchronized (this.c) {
            try {
                String strA = a(b(cls));
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
                SQLiteDatabase sQLiteDatabaseB = b(false);
                this.b = sQLiteDatabaseB;
                if (sQLiteDatabaseB == null) {
                    return;
                }
                try {
                    sQLiteDatabaseB.delete(strA, str, null);
                    sQLiteDatabase = this.b;
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.close();
                        this.b = null;
                    }
                } catch (Throwable th) {
                    try {
                        dl.a(th, "dbs", "dld");
                        sQLiteDatabase = this.b;
                        if (sQLiteDatabase != null) {
                        }
                    } catch (Throwable th2) {
                        SQLiteDatabase sQLiteDatabase2 = this.b;
                        if (sQLiteDatabase2 != null) {
                            sQLiteDatabase2.close();
                            this.b = null;
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public <T> void a(String str, Object obj, boolean z) {
        SQLiteDatabase sQLiteDatabase;
        synchronized (this.c) {
            try {
                if (obj == null) {
                    return;
                }
                du duVarB = b(obj.getClass());
                String strA = a(duVarB);
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
                ContentValues contentValuesA = a(obj, duVarB);
                if (contentValuesA == null) {
                    return;
                }
                SQLiteDatabase sQLiteDatabaseB = b(z);
                this.b = sQLiteDatabaseB;
                if (sQLiteDatabaseB == null) {
                    return;
                }
                try {
                    sQLiteDatabaseB.update(strA, contentValuesA, str, null);
                    sQLiteDatabase = this.b;
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.close();
                        this.b = null;
                    }
                } catch (Throwable th) {
                    try {
                        if (!z) {
                            dl.a(th, "dbs", "udd");
                        } else {
                            th.printStackTrace();
                        }
                        sQLiteDatabase = this.b;
                        if (sQLiteDatabase != null) {
                        }
                    } catch (Throwable th2) {
                        SQLiteDatabase sQLiteDatabase2 = this.b;
                        if (sQLiteDatabase2 != null) {
                            sQLiteDatabase2.close();
                            this.b = null;
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public <T> void a(String str, Object obj) {
        a(str, obj, false);
    }

    public void a(Object obj, String str) {
        synchronized (this.c) {
            try {
                List listB = b(str, obj.getClass());
                if (listB != null && listB.size() != 0) {
                    a(str, obj);
                } else {
                    a(obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public <T> void a(T t) {
        a((Object) t, false);
    }

    public <T> void a(T t, boolean z) {
        SQLiteDatabase sQLiteDatabase;
        synchronized (this.c) {
            SQLiteDatabase sQLiteDatabaseB = b(z);
            this.b = sQLiteDatabaseB;
            if (sQLiteDatabaseB == null) {
                return;
            }
            try {
                a(sQLiteDatabaseB, t);
                sQLiteDatabase = this.b;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.close();
                    this.b = null;
                }
            } catch (Throwable th) {
                try {
                    dl.a(th, "dbs", "itd");
                    sQLiteDatabase = this.b;
                    if (sQLiteDatabase != null) {
                    }
                } catch (Throwable th2) {
                    SQLiteDatabase sQLiteDatabase2 = this.b;
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.close();
                        this.b = null;
                    }
                    throw th2;
                }
            }
        }
    }

    private <T> void a(SQLiteDatabase sQLiteDatabase, T t) {
        ContentValues contentValuesA;
        du duVarB = b(t.getClass());
        String strA = a(duVarB);
        if (TextUtils.isEmpty(strA) || sQLiteDatabase == null || (contentValuesA = a(t, duVarB)) == null) {
            return;
        }
        sQLiteDatabase.insert(strA, null, contentValuesA);
    }

    private boolean a(Annotation annotation) {
        return annotation != null;
    }

    private <T> T a(Cursor cursor, Class<T> cls, du duVar) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Field[] fieldArrA = a((Class<?>) cls, duVar.b());
        Constructor<T> declaredConstructor = cls.getDeclaredConstructor(null);
        declaredConstructor.setAccessible(true);
        T tNewInstance = declaredConstructor.newInstance(null);
        for (Field field : fieldArrA) {
            field.setAccessible(true);
            Annotation annotation = field.getAnnotation(dv.class);
            if (annotation != null) {
                dv dvVar = (dv) annotation;
                int iB = dvVar.b();
                int columnIndex = cursor.getColumnIndex(dvVar.a());
                switch (iB) {
                    case 1:
                        field.set(tNewInstance, Short.valueOf(cursor.getShort(columnIndex)));
                        break;
                    case 2:
                        field.set(tNewInstance, Integer.valueOf(cursor.getInt(columnIndex)));
                        break;
                    case 3:
                        field.set(tNewInstance, Float.valueOf(cursor.getFloat(columnIndex)));
                        break;
                    case 4:
                        field.set(tNewInstance, Double.valueOf(cursor.getDouble(columnIndex)));
                        break;
                    case 5:
                        field.set(tNewInstance, Long.valueOf(cursor.getLong(columnIndex)));
                        break;
                    case 6:
                        field.set(tNewInstance, cursor.getString(columnIndex));
                        break;
                    case 7:
                        field.set(tNewInstance, cursor.getBlob(columnIndex));
                        break;
                }
            }
        }
        return tNewInstance;
    }

    private void a(Object obj, Field field, ContentValues contentValues) {
        Annotation annotation = field.getAnnotation(dv.class);
        if (annotation == null) {
            return;
        }
        dv dvVar = (dv) annotation;
        try {
            switch (dvVar.b()) {
                case 1:
                    contentValues.put(dvVar.a(), Short.valueOf(field.getShort(obj)));
                    break;
                case 2:
                    contentValues.put(dvVar.a(), Integer.valueOf(field.getInt(obj)));
                    break;
                case 3:
                    contentValues.put(dvVar.a(), Float.valueOf(field.getFloat(obj)));
                    break;
                case 4:
                    contentValues.put(dvVar.a(), Double.valueOf(field.getDouble(obj)));
                    break;
                case 5:
                    contentValues.put(dvVar.a(), Long.valueOf(field.getLong(obj)));
                    break;
                case 6:
                    contentValues.put(dvVar.a(), (String) field.get(obj));
                    break;
                case 7:
                    contentValues.put(dvVar.a(), (byte[]) field.get(obj));
                    break;
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    private ContentValues a(Object obj, du duVar) {
        ContentValues contentValues = new ContentValues();
        for (Field field : a(obj.getClass(), duVar.b())) {
            field.setAccessible(true);
            a(obj, field, contentValues);
        }
        return contentValues;
    }

    private Field[] a(Class<?> cls, boolean z) {
        if (cls == null) {
            return null;
        }
        if (z) {
            return cls.getSuperclass().getDeclaredFields();
        }
        return cls.getDeclaredFields();
    }

    private SQLiteDatabase a(boolean z) {
        try {
            if (this.b == null) {
                this.b = this.a.getReadableDatabase();
            }
        } catch (Throwable th) {
            if (!z) {
                dl.a(th, "dbs", "grd");
            } else {
                th.printStackTrace();
            }
        }
        return this.b;
    }

    private <T> String a(du duVar) {
        if (duVar == null) {
            return null;
        }
        return duVar.a();
    }
}
