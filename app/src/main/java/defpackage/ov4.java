package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ov4 {
    public final String a;
    public final Map b;
    public final Set c;
    public final Set d;

    public ov4(String str, Map map, Set set, Set set2) {
        this.a = str;
        this.b = Collections.unmodifiableMap(map);
        this.c = Collections.unmodifiableSet(set);
        this.d = set2 == null ? null : Collections.unmodifiableSet(set2);
    }

    public static ov4 a(cs4 cs4Var, String str) {
        return new ov4(str, b(cs4Var, str), d(cs4Var, str), f(cs4Var, str));
    }

    public static Map b(cs4 cs4Var, String str) {
        Cursor cursorK = cs4Var.K("PRAGMA table_info(`" + str + "`)");
        HashMap map = new HashMap();
        try {
            if (cursorK.getColumnCount() > 0) {
                int columnIndex = cursorK.getColumnIndex("name");
                int columnIndex2 = cursorK.getColumnIndex("type");
                int columnIndex3 = cursorK.getColumnIndex("notnull");
                int columnIndex4 = cursorK.getColumnIndex("pk");
                int columnIndex5 = cursorK.getColumnIndex("dflt_value");
                while (cursorK.moveToNext()) {
                    String string = cursorK.getString(columnIndex);
                    map.put(string, new ov4$a(string, cursorK.getString(columnIndex2), cursorK.getInt(columnIndex3) != 0, cursorK.getInt(columnIndex4), cursorK.getString(columnIndex5), 2));
                }
            }
            return map;
        } finally {
            cursorK.close();
        }
    }

    public static List c(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < count; i++) {
            cursor.moveToPosition(i);
            arrayList.add(new ov4$c(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static Set d(cs4 cs4Var, String str) {
        HashSet hashSet = new HashSet();
        Cursor cursorK = cs4Var.K("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = cursorK.getColumnIndex("id");
            int columnIndex2 = cursorK.getColumnIndex("seq");
            int columnIndex3 = cursorK.getColumnIndex("table");
            int columnIndex4 = cursorK.getColumnIndex("on_delete");
            int columnIndex5 = cursorK.getColumnIndex("on_update");
            List<ov4$c> listC = c(cursorK);
            int count = cursorK.getCount();
            for (int i = 0; i < count; i++) {
                cursorK.moveToPosition(i);
                if (cursorK.getInt(columnIndex2) == 0) {
                    int i2 = cursorK.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (ov4$c ov4_c : listC) {
                        if (ov4_c.a == i2) {
                            arrayList.add(ov4_c.c);
                            arrayList2.add(ov4_c.d);
                        }
                    }
                    hashSet.add(new ov4$b(cursorK.getString(columnIndex3), cursorK.getString(columnIndex4), cursorK.getString(columnIndex5), arrayList, arrayList2));
                }
            }
            return hashSet;
        } finally {
            cursorK.close();
        }
    }

    public static ov4$d e(cs4 cs4Var, String str, boolean z) {
        Cursor cursorK = cs4Var.K("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorK.getColumnIndex("seqno");
            int columnIndex2 = cursorK.getColumnIndex("cid");
            int columnIndex3 = cursorK.getColumnIndex("name");
            int columnIndex4 = cursorK.getColumnIndex("desc");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (cursorK.moveToNext()) {
                    if (cursorK.getInt(columnIndex2) >= 0) {
                        int i = cursorK.getInt(columnIndex);
                        String string = cursorK.getString(columnIndex3);
                        String str2 = cursorK.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        treeMap.put(Integer.valueOf(i), string);
                        treeMap2.put(Integer.valueOf(i), str2);
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                ArrayList arrayList2 = new ArrayList(treeMap2.size());
                arrayList2.addAll(treeMap2.values());
                return new ov4$d(str, z, arrayList, arrayList2);
            }
            return null;
        } finally {
            cursorK.close();
        }
    }

    public static Set f(cs4 cs4Var, String str) {
        Cursor cursorK = cs4Var.K("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = cursorK.getColumnIndex("name");
            int columnIndex2 = cursorK.getColumnIndex("origin");
            int columnIndex3 = cursorK.getColumnIndex("unique");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                HashSet hashSet = new HashSet();
                while (cursorK.moveToNext()) {
                    if ("c".equals(cursorK.getString(columnIndex2))) {
                        String string = cursorK.getString(columnIndex);
                        boolean z = true;
                        if (cursorK.getInt(columnIndex3) != 1) {
                            z = false;
                        }
                        ov4$d ov4_dE = e(cs4Var, string, z);
                        if (ov4_dE == null) {
                            cursorK.close();
                            return null;
                        }
                        hashSet.add(ov4_dE);
                    }
                }
                cursorK.close();
                return hashSet;
            }
            cursorK.close();
            return null;
        } catch (Throwable th) {
            cursorK.close();
            throw th;
        }
    }

    public boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ov4)) {
            return false;
        }
        ov4 ov4Var = (ov4) obj;
        String str = this.a;
        String str2 = ov4Var.a;
        if (str == null ? str2 != null : !str.equals(str2)) {
            return false;
        }
        Map map = this.b;
        Map map2 = ov4Var.b;
        if (map == null ? map2 != null : !map.equals(map2)) {
            return false;
        }
        Set set2 = this.c;
        Set set3 = ov4Var.c;
        if (set2 == null ? set3 != null : !set2.equals(set3)) {
            return false;
        }
        Set set4 = this.d;
        if (set4 == null || (set = ov4Var.d) == null) {
            return true;
        }
        return set4.equals(set);
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Map map = this.b;
        int iHashCode2 = (iHashCode + (map != null ? map.hashCode() : 0)) * 31;
        Set set = this.c;
        return iHashCode2 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        return "TableInfo{name='" + this.a + "', columns=" + this.b + ", foreignKeys=" + this.c + ", indices=" + this.d + '}';
    }
}
