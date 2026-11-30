package androidx.room;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import defpackage.ai4;
import defpackage.ci;
import defpackage.cs4;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map$Entry;
import java.util.Set;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$a implements Runnable {
    public final /* synthetic */ c a;

    public c$a(c cVar) {
        this.a = cVar;
    }

    public final Set a() {
        HashSet hashSet = new HashSet();
        Cursor cursorQuery = this.a.e.query(new ai4("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"));
        while (cursorQuery.moveToNext()) {
            try {
                hashSet.add(Integer.valueOf(cursorQuery.getInt(0)));
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        if (!hashSet.isEmpty()) {
            this.a.h.u();
        }
        return hashSet;
    }

    @Override // java.lang.Runnable
    public void run() {
        ci ciVar;
        Lock closeLock = this.a.e.getCloseLock();
        closeLock.lock();
        Set setA = null;
        try {
            try {
                if (!this.a.f()) {
                    closeLock.unlock();
                    ci ciVar2 = this.a.d;
                    if (ciVar2 != null) {
                        ciVar2.b();
                        return;
                    }
                    return;
                }
                if (!this.a.f.compareAndSet(true, false)) {
                    closeLock.unlock();
                    ci ciVar3 = this.a.d;
                    if (ciVar3 != null) {
                        ciVar3.b();
                        return;
                    }
                    return;
                }
                if (this.a.e.inTransaction()) {
                    closeLock.unlock();
                    ci ciVar4 = this.a.d;
                    if (ciVar4 != null) {
                        ciVar4.b();
                        return;
                    }
                    return;
                }
                cs4 writableDatabase = this.a.e.getOpenHelper().getWritableDatabase();
                writableDatabase.x();
                try {
                    setA = a();
                    writableDatabase.w();
                    writableDatabase.y();
                    closeLock.unlock();
                    ciVar = this.a.d;
                    if (ciVar != null) {
                        ciVar.b();
                    }
                    if (setA == null || setA.isEmpty()) {
                        return;
                    }
                    synchronized (this.a.k) {
                        try {
                            Iterator it = this.a.k.iterator();
                            while (it.hasNext()) {
                                ((c$d) ((Map$Entry) it.next()).getValue()).a(setA);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    writableDatabase.y();
                    throw th2;
                }
            } catch (SQLiteException | IllegalStateException e) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
                closeLock.unlock();
                ciVar = this.a.d;
                if (ciVar != null) {
                }
            }
        } catch (Throwable th3) {
            closeLock.unlock();
            ci ciVar5 = this.a.d;
            if (ciVar5 != null) {
                ciVar5.b();
            }
            throw th3;
        }
    }
}
