package com.huawei.hms.aaid.utils;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences$Editor;
import com.huawei.hms.support.log.HMSLog;
import defpackage.lj5;
import java.io.File;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class PushPreferences {
    public static final String TAG = "PushPreferences";
    protected SharedPreferences a;

    public PushPreferences(Context context, String str) {
        if (context == null) {
            lj5.a("context is null!");
            throw null;
        }
        Context contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
        SharedPreferences sharedPreferences = contextCreateDeviceProtectedStorageContext.getSharedPreferences("move_to_de_records", 0);
        if (sharedPreferences.getBoolean(str, false)) {
            context = contextCreateDeviceProtectedStorageContext;
        } else if (contextCreateDeviceProtectedStorageContext.moveSharedPreferencesFrom(context, str)) {
            SharedPreferences$Editor sharedPreferences$EditorEdit = sharedPreferences.edit();
            sharedPreferences$EditorEdit.putBoolean(str, true);
            sharedPreferences$EditorEdit.apply();
            context = contextCreateDeviceProtectedStorageContext;
        }
        SharedPreferences sharedPreferencesB = b(context, str);
        this.a = sharedPreferencesB;
        if (sharedPreferencesB == null) {
            HMSLog.w(TAG, "get new sharedPreferences failed,start to get from context. ");
            this.a = context.getSharedPreferences(str, 0);
        }
    }

    private File a(Context context, String str) {
        try {
            File file = new File(context.getDataDir() + "/shared_prefs", str + ".xml");
            if (file.exists()) {
                return file;
            }
            return null;
        } catch (Exception e) {
            HMSLog.e(TAG, "get failed error." + e.getMessage());
            return null;
        }
    }

    private SharedPreferences b(Context context, String str) {
        File fileA = a(context, str);
        if (fileA == null) {
            return null;
        }
        try {
            Constructor<?> declaredConstructor = Class.forName("android.app.SharedPreferencesImpl").getDeclaredConstructor(File.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            return (SharedPreferences) declaredConstructor.newInstance(fileA, 0);
        } catch (Exception e) {
            HMSLog.e(TAG, "get SharedPreferences error." + e.getMessage());
            return null;
        }
    }

    public boolean clear() {
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences != null) {
            return sharedPreferences.edit().clear().commit();
        }
        return false;
    }

    public boolean containsKey(String str) {
        SharedPreferences sharedPreferences = this.a;
        return sharedPreferences != null && sharedPreferences.contains(str);
    }

    public Map<String, ?> getAll() {
        SharedPreferences sharedPreferences = this.a;
        return sharedPreferences != null ? sharedPreferences.getAll() : new HashMap();
    }

    public boolean getBoolean(String str) {
        SharedPreferences sharedPreferences = this.a;
        return sharedPreferences != null && sharedPreferences.getBoolean(str, false);
    }

    public int getInt(String str) {
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences != null) {
            return sharedPreferences.getInt(str, 0);
        }
        return 0;
    }

    public long getLong(String str) {
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences != null) {
            return sharedPreferences.getLong(str, 0L);
        }
        return 0L;
    }

    public String getString(String str) {
        SharedPreferences sharedPreferences = this.a;
        return sharedPreferences != null ? sharedPreferences.getString(str, "") : "";
    }

    public ContentValues read() {
        Map<String, ?> all;
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences == null || (all = sharedPreferences.getAll()) == null) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        for (Map$Entry<String, ?> map$Entry : all.entrySet()) {
            String key = map$Entry.getKey();
            Object value = map$Entry.getValue();
            if (value instanceof String) {
                contentValues.put(key, String.valueOf(value));
            } else if ((value instanceof Integer) || (value instanceof Short) || (value instanceof Byte)) {
                contentValues.put(key, (Integer) value);
            } else if (value instanceof Long) {
                contentValues.put(key, (Long) value);
            } else if (value instanceof Float) {
                contentValues.put(key, (Float) value);
            } else if (value instanceof Double) {
                contentValues.put(key, Float.valueOf((float) ((Double) value).doubleValue()));
            } else if (value instanceof Boolean) {
                contentValues.put(key, (Boolean) value);
            }
        }
        return contentValues;
    }

    public boolean removeKey(String[] strArr) {
        if (this.a == null) {
            return false;
        }
        for (String str : strArr) {
            if (this.a.contains(str)) {
                this.a.edit().remove(str);
            }
        }
        this.a.edit().commit();
        return true;
    }

    public boolean save(String str, Object obj) {
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences == null) {
            return false;
        }
        SharedPreferences$Editor sharedPreferences$EditorEdit = sharedPreferences.edit();
        if (obj instanceof String) {
            sharedPreferences$EditorEdit.putString(str, String.valueOf(obj));
        } else if (obj instanceof Integer) {
            sharedPreferences$EditorEdit.putInt(str, ((Integer) obj).intValue());
        } else if (obj instanceof Short) {
            sharedPreferences$EditorEdit.putInt(str, ((Short) obj).shortValue());
        } else if (obj instanceof Byte) {
            sharedPreferences$EditorEdit.putInt(str, ((Byte) obj).byteValue());
        } else if (obj instanceof Long) {
            sharedPreferences$EditorEdit.putLong(str, ((Long) obj).longValue());
        } else if (obj instanceof Float) {
            sharedPreferences$EditorEdit.putFloat(str, ((Float) obj).floatValue());
        } else if (obj instanceof Double) {
            sharedPreferences$EditorEdit.putFloat(str, (float) ((Double) obj).doubleValue());
        } else if (obj instanceof Boolean) {
            sharedPreferences$EditorEdit.putBoolean(str, ((Boolean) obj).booleanValue());
        }
        return sharedPreferences$EditorEdit.commit();
    }

    public void saveBoolean(String str, boolean z) {
        SharedPreferences$Editor sharedPreferences$EditorEdit;
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences == null || (sharedPreferences$EditorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        sharedPreferences$EditorEdit.putBoolean(str, z).commit();
    }

    public void saveInt(String str, Integer num) {
        SharedPreferences$Editor sharedPreferences$EditorEdit;
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences == null || (sharedPreferences$EditorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        sharedPreferences$EditorEdit.putInt(str, num.intValue()).commit();
    }

    public void saveLong(String str, Long l) {
        SharedPreferences$Editor sharedPreferences$EditorEdit;
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences == null || (sharedPreferences$EditorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        sharedPreferences$EditorEdit.putLong(str, l.longValue()).commit();
    }

    public void saveMap(Map<String, Object> map) {
        for (Map$Entry<String, Object> map$Entry : map.entrySet()) {
            save(map$Entry.getKey(), map$Entry.getValue());
        }
    }

    public boolean saveString(String str, String str2) {
        SharedPreferences$Editor sharedPreferences$EditorEdit;
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences == null || (sharedPreferences$EditorEdit = sharedPreferences.edit()) == null) {
            return false;
        }
        return sharedPreferences$EditorEdit.putString(str, str2).commit();
    }

    public boolean write(ContentValues contentValues) {
        if (this.a == null || contentValues == null) {
            return false;
        }
        boolean z = true;
        for (Map$Entry<String, Object> map$Entry : contentValues.valueSet()) {
            if (!save(map$Entry.getKey(), map$Entry.getValue())) {
                z = false;
            }
        }
        return z;
    }

    public boolean removeKey(String str) {
        SharedPreferences$Editor sharedPreferences$EditorEdit;
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences == null || !sharedPreferences.contains(str) || (sharedPreferences$EditorEdit = this.a.edit()) == null) {
            return false;
        }
        return sharedPreferences$EditorEdit.remove(str).commit();
    }
}
