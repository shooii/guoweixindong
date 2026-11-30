package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ya4 implements v91, ku4 {
    public static final i81 e = i81.b("proto");
    public final md4 a;
    public final hc0 b;
    public final hc0 c;
    public final w91 d;

    public ya4(hc0 hc0Var, hc0 hc0Var2, w91 w91Var, md4 md4Var) {
        this.a = md4Var;
        this.b = hc0Var;
        this.c = hc0Var2;
        this.d = w91Var;
    }

    public static /* synthetic */ Integer U(long j, SQLiteDatabase sQLiteDatabase) {
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", new String[]{String.valueOf(j)}));
    }

    public static /* synthetic */ Object V(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    public static /* synthetic */ Object W(Throwable th) {
        throw new ju4("Timed out while trying to acquire the lock.", th);
    }

    public static /* synthetic */ SQLiteDatabase X(Throwable th) {
        throw new ju4("Timed out while trying to open db.", th);
    }

    public static /* synthetic */ Long Y(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    public static /* synthetic */ Long Z(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    public static /* synthetic */ Boolean a0(ya4 ya4Var, q35 q35Var, SQLiteDatabase sQLiteDatabase) {
        Long l = ya4Var.l(sQLiteDatabase, q35Var);
        return l == null ? Boolean.FALSE : (Boolean) r0(ya4Var.i().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{l.toString()}), ra4.a());
    }

    public static /* synthetic */ List b0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(q35.a().b(cursor.getString(1)).d(ox3.b(cursor.getInt(2))).c(m0(cursor.getString(3))).a());
        }
        return arrayList;
    }

    public static /* synthetic */ List c0(SQLiteDatabase sQLiteDatabase) {
        return (List) r0(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), qa4.a());
    }

    public static /* synthetic */ List d0(ya4 ya4Var, q35 q35Var, SQLiteDatabase sQLiteDatabase) {
        List listK0 = ya4Var.k0(sQLiteDatabase, q35Var);
        return ya4Var.T(listK0, ya4Var.l0(sQLiteDatabase, listK0));
    }

    public static /* synthetic */ Object e0(ya4 ya4Var, List list, q35 q35Var, Cursor cursor) {
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            boolean z = cursor.getInt(7) != 0;
            q91$a q91_aK = q91.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            if (z) {
                q91_aK.h(new c81(p0(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                q91_aK.h(new c81(p0(cursor.getString(4)), ya4Var.n0(j)));
            }
            if (!cursor.isNull(6)) {
                q91_aK.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(bs3.a(j, q35Var, q91_aK.d()));
        }
        return null;
    }

    public static /* synthetic */ Object f0(Map map, Cursor cursor) {
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j), hashSet);
            }
            hashSet.add(new ya4$c(cursor.getString(1), cursor.getString(2), null));
        }
        return null;
    }

    public static /* synthetic */ Long g0(ya4 ya4Var, q35 q35Var, q91 q91Var, SQLiteDatabase sQLiteDatabase) {
        if (ya4Var.S()) {
            return -1L;
        }
        long jE = ya4Var.e(sQLiteDatabase, q35Var);
        int iE = ya4Var.d.e();
        byte[] bArrA = q91Var.e().a();
        boolean z = bArrA.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jE));
        contentValues.put("transport_name", q91Var.j());
        contentValues.put("timestamp_ms", Long.valueOf(q91Var.f()));
        contentValues.put("uptime_ms", Long.valueOf(q91Var.k()));
        contentValues.put("payload_encoding", q91Var.e().b().a());
        contentValues.put(JThirdPlatFormInterface.KEY_CODE, q91Var.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z));
        contentValues.put("payload", z ? bArrA : new byte[0]);
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z) {
            int iCeil = (int) Math.ceil(((double) bArrA.length) / ((double) iE));
            for (int i = 1; i <= iCeil; i++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, (i - 1) * iE, Math.min(i * iE, bArrA.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map$Entry map$Entry : q91Var.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", (String) map$Entry.getKey());
            contentValues3.put("value", (String) map$Entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    public static /* synthetic */ byte[] h0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            byte[] bArr2 = (byte[]) arrayList.get(i);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    public static /* synthetic */ Object i0(String str, SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement(str).execute();
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    public static /* synthetic */ Object j0(long j, q35 q35Var, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{q35Var.b(), String.valueOf(ox3.a(q35Var.d()))}) < 1) {
            contentValues.put("backend_name", q35Var.b());
            contentValues.put("priority", Integer.valueOf(ox3.a(q35Var.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    public static byte[] m0(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    public static i81 p0(String str) {
        return str == null ? e : i81.b(str);
    }

    public static String q0(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((bs3) it.next()).c());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object r0(Cursor cursor, ya4$b ya4_b) {
        try {
            return ya4_b.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    @Override // defpackage.v91
    public void A(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            R(va4.a("UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + q0(iterable)));
        }
    }

    @Override // defpackage.v91
    public long G(q35 q35Var) {
        return ((Long) r0(i().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{q35Var.b(), String.valueOf(ox3.a(q35Var.d()))}), wa4.a())).longValue();
    }

    @Override // defpackage.v91
    public bs3 N(q35 q35Var, q91 q91Var) {
        bo2.b("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", q35Var.d(), q91Var.j(), q35Var.b());
        long jLongValue = ((Long) R(ta4.a(this, q35Var, q91Var))).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return bs3.a(jLongValue, q35Var, q91Var);
    }

    @Override // defpackage.v91
    public void Q(q35 q35Var, long j) {
        R(ga4.a(j, q35Var));
    }

    public Object R(ya4$b ya4_b) {
        SQLiteDatabase sQLiteDatabaseI = i();
        sQLiteDatabaseI.beginTransaction();
        try {
            Object objApply = ya4_b.apply(sQLiteDatabaseI);
            sQLiteDatabaseI.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseI.endTransaction();
        }
    }

    public final boolean S() {
        return j() * k() >= this.d.f();
    }

    public final List T(List list, Map map) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            bs3 bs3Var = (bs3) listIterator.next();
            if (map.containsKey(Long.valueOf(bs3Var.c()))) {
                q91$a q91_aL = bs3Var.b().l();
                for (ya4$c ya4_c : (Set) map.get(Long.valueOf(bs3Var.c()))) {
                    q91_aL.c(ya4_c.a, ya4_c.b);
                }
                listIterator.set(bs3.a(bs3Var.c(), bs3Var.d(), q91_aL.d()));
            }
        }
        return list;
    }

    @Override // defpackage.ku4
    public Object a(ku4$a ku4_a) {
        SQLiteDatabase sQLiteDatabaseI = i();
        b(sQLiteDatabaseI);
        try {
            Object objExecute = ku4_a.execute();
            sQLiteDatabaseI.setTransactionSuccessful();
            return objExecute;
        } finally {
            sQLiteDatabaseI.endTransaction();
        }
    }

    public final void b(SQLiteDatabase sQLiteDatabase) {
        o0(na4.b(sQLiteDatabase), oa4.a());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    public final long e(SQLiteDatabase sQLiteDatabase, q35 q35Var) {
        Long l = l(sQLiteDatabase, q35Var);
        if (l != null) {
            return l.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", q35Var.b());
        contentValues.put("priority", Integer.valueOf(ox3.a(q35Var.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (q35Var.c() != null) {
            contentValues.put("extras", Base64.encodeToString(q35Var.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    public SQLiteDatabase i() {
        md4 md4Var = this.a;
        md4Var.getClass();
        return (SQLiteDatabase) o0(pa4.b(md4Var), sa4.a());
    }

    public final long j() {
        return i().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    public final long k() {
        return i().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    public final List k0(SQLiteDatabase sQLiteDatabase, q35 q35Var) {
        ArrayList arrayList = new ArrayList();
        Long l = l(sQLiteDatabase, q35Var);
        if (l == null) {
            return arrayList;
        }
        r0(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", JThirdPlatFormInterface.KEY_CODE, "inline"}, "context_id = ?", new String[]{l.toString()}, null, null, null, String.valueOf(this.d.d())), ka4.a(this, arrayList, q35Var));
        return arrayList;
    }

    public final Long l(SQLiteDatabase sQLiteDatabase, q35 q35Var) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(q35Var.b(), String.valueOf(ox3.a(q35Var.d()))));
        if (q35Var.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(q35Var.c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) r0(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), ua4.a());
    }

    public final Map l0(SQLiteDatabase sQLiteDatabase, List list) {
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < list.size(); i++) {
            sb.append(((bs3) list.get(i)).c());
            if (i < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        r0(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), ma4.a(map));
        return map;
    }

    public final byte[] n0(long j) {
        return (byte[]) r0(i().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num"), la4.a());
    }

    @Override // defpackage.v91
    public int o() {
        return ((Integer) R(ja4.a(this.b.a() - this.d.c()))).intValue();
    }

    public final Object o0(ya4$d ya4_d, ya4$b ya4_b) {
        long jA = this.c.a();
        while (true) {
            try {
                return ya4_d.a();
            } catch (SQLiteDatabaseLockedException e2) {
                if (this.c.a() >= ((long) this.d.b()) + jA) {
                    return ya4_b.apply(e2);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // defpackage.v91
    public void q(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            i().compileStatement("DELETE FROM events WHERE _id in " + q0(iterable)).execute();
        }
    }

    @Override // defpackage.v91
    public Iterable s(q35 q35Var) {
        return (Iterable) R(ha4.a(this, q35Var));
    }

    @Override // defpackage.v91
    public Iterable v() {
        return (Iterable) R(ia4.a());
    }

    @Override // defpackage.v91
    public boolean z(q35 q35Var) {
        return ((Boolean) R(xa4.a(this, q35Var))).booleanValue();
    }
}
