package defpackage;

import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import androidx.room.c;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class v84 {
    private static final String DB_IMPL_SUFFIX = "_Impl";
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean mAllowMainThreadQueries;
    private ci mAutoCloser;

    @Deprecated
    protected List<Object> mCallbacks;

    @Deprecated
    protected volatile cs4 mDatabase;
    private ds4 mOpenHelper;
    private Executor mQueryExecutor;
    private Executor mTransactionExecutor;
    boolean mWriteAheadLoggingEnabled;
    private final ReentrantReadWriteLock mCloseLock = new ReentrantReadWriteLock();
    private final ThreadLocal<Integer> mSuspendingTransactionId = new ThreadLocal<>();
    private final Map<String, Object> mBackingFieldMap = Collections.synchronizedMap(new HashMap());
    private final c mInvalidationTracker = createInvalidationTracker();
    private final Map<Class<?>, Object> mTypeConverters = new HashMap();
    protected Map<Class<Object>, Object> mAutoMigrationSpecs = new HashMap();

    public static /* synthetic */ Object a(v84 v84Var, cs4 cs4Var) {
        v84Var.d();
        return null;
    }

    public static /* synthetic */ Object b(v84 v84Var, cs4 cs4Var) {
        v84Var.c();
        return null;
    }

    public static boolean e() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public void assertNotMainThread() {
        if (!this.mAllowMainThreadQueries && e()) {
            uk5.a("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void assertNotSuspendingTransaction() {
        if (inTransaction() || this.mSuspendingTransactionId.get() == null) {
            return;
        }
        uk5.a("Cannot access database on a different coroutine context inherited from a suspending transaction.");
    }

    @Deprecated
    public void beginTransaction() {
        assertNotMainThread();
        ci ciVar = this.mAutoCloser;
        if (ciVar == null) {
            c();
        } else {
            ciVar.c(new u84(this));
        }
    }

    public final void c() {
        assertNotMainThread();
        cs4 writableDatabase = this.mOpenHelper.getWritableDatabase();
        this.mInvalidationTracker.s(writableDatabase);
        if (writableDatabase.P()) {
            writableDatabase.x();
        } else {
            writableDatabase.n();
        }
    }

    public abstract void clearAllTables();

    public void close() {
        if (isOpen()) {
            ReentrantReadWriteLock$WriteLock reentrantReadWriteLock$WriteLockWriteLock = this.mCloseLock.writeLock();
            reentrantReadWriteLock$WriteLockWriteLock.lock();
            try {
                this.mInvalidationTracker.p();
                this.mOpenHelper.close();
            } finally {
                reentrantReadWriteLock$WriteLockWriteLock.unlock();
            }
        }
    }

    public gs4 compileStatement(String str) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return this.mOpenHelper.getWritableDatabase().F(str);
    }

    public abstract c createInvalidationTracker();

    public abstract ds4 createOpenHelper(wn0 wn0Var);

    public final void d() {
        this.mOpenHelper.getWritableDatabase().y();
        if (inTransaction()) {
            return;
        }
        this.mInvalidationTracker.j();
    }

    @Deprecated
    public void endTransaction() {
        ci ciVar = this.mAutoCloser;
        if (ciVar == null) {
            d();
        } else {
            ciVar.c(new t84(this));
        }
    }

    public final Object f(Class cls, ds4 ds4Var) {
        if (cls.isInstance(ds4Var)) {
            return ds4Var;
        }
        if (ds4Var instanceof ex0) {
            return f(cls, ((ex0) ds4Var).a());
        }
        return null;
    }

    public List<tz2> getAutoMigrations(Map<Class<Object>, Object> map) {
        return Collections.EMPTY_LIST;
    }

    public Map<String, Object> getBackingFieldMap() {
        return this.mBackingFieldMap;
    }

    public Lock getCloseLock() {
        return this.mCloseLock.readLock();
    }

    public c getInvalidationTracker() {
        return this.mInvalidationTracker;
    }

    public ds4 getOpenHelper() {
        return this.mOpenHelper;
    }

    public Executor getQueryExecutor() {
        return this.mQueryExecutor;
    }

    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return Collections.EMPTY_SET;
    }

    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        return Collections.EMPTY_MAP;
    }

    public ThreadLocal<Integer> getSuspendingTransactionId() {
        return this.mSuspendingTransactionId;
    }

    public Executor getTransactionExecutor() {
        return this.mTransactionExecutor;
    }

    public <T> T getTypeConverter(Class<T> cls) {
        return (T) this.mTypeConverters.get(cls);
    }

    public boolean inTransaction() {
        return this.mOpenHelper.getWritableDatabase().O();
    }

    public void init(wn0 wn0Var) {
        this.mOpenHelper = createOpenHelper(wn0Var);
        Set<Class<Object>> requiredAutoMigrationSpecs = getRequiredAutoMigrationSpecs();
        BitSet bitSet = new BitSet();
        Iterator<Class<Object>> it = requiredAutoMigrationSpecs.iterator();
        while (true) {
            int i = -1;
            if (!it.hasNext()) {
                for (int size = wn0Var.g.size() - 1; size >= 0; size--) {
                    if (!bitSet.get(size)) {
                        xm5.a("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                        return;
                    }
                }
                for (tz2 tz2Var : getAutoMigrations(this.mAutoMigrationSpecs)) {
                    if (!wn0Var.d.e().containsKey(Integer.valueOf(tz2Var.a))) {
                        wn0Var.d.b(tz2Var);
                    }
                }
                ea4 ea4Var = (ea4) f(ea4.class, this.mOpenHelper);
                if (ea4Var != null) {
                    ea4Var.i(wn0Var);
                }
                ji jiVar = (ji) f(ji.class, this.mOpenHelper);
                if (jiVar != null) {
                    ci ciVarB = jiVar.b();
                    this.mAutoCloser = ciVarB;
                    this.mInvalidationTracker.m(ciVarB);
                }
                boolean z = wn0Var.i == v84$b.WRITE_AHEAD_LOGGING;
                this.mOpenHelper.setWriteAheadLoggingEnabled(z);
                this.mCallbacks = wn0Var.e;
                this.mQueryExecutor = wn0Var.j;
                this.mTransactionExecutor = new q25(wn0Var.k);
                this.mAllowMainThreadQueries = wn0Var.h;
                this.mWriteAheadLoggingEnabled = z;
                Intent intent = wn0Var.m;
                if (intent != null) {
                    this.mInvalidationTracker.n(wn0Var.b, wn0Var.c, intent);
                }
                Map<Class<?>, List<Class<?>>> requiredTypeConverters = getRequiredTypeConverters();
                BitSet bitSet2 = new BitSet();
                for (Map$Entry<Class<?>, List<Class<?>>> map$Entry : requiredTypeConverters.entrySet()) {
                    Class<?> key = map$Entry.getKey();
                    for (Class<?> cls : map$Entry.getValue()) {
                        int size2 = wn0Var.f.size() - 1;
                        while (true) {
                            if (size2 < 0) {
                                size2 = -1;
                                break;
                            } else {
                                if (cls.isAssignableFrom(wn0Var.f.get(size2).getClass())) {
                                    bitSet2.set(size2);
                                    break;
                                }
                                size2--;
                            }
                        }
                        if (size2 < 0) {
                            StringBuilder sb = new StringBuilder("A required type converter (");
                            sb.append(cls);
                            String canonicalName = key.getCanonicalName();
                            sb.append(") for ");
                            sb.append(canonicalName);
                            sb.append(" is missing in the database configuration.");
                            throw new IllegalArgumentException(sb.toString());
                        }
                        this.mTypeConverters.put(cls, wn0Var.f.get(size2));
                    }
                }
                for (int size3 = wn0Var.f.size() - 1; size3 >= 0; size3--) {
                    if (!bitSet2.get(size3)) {
                        tk5.a("Unexpected type converter ", wn0Var.f.get(size3), ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                        return;
                    }
                }
                return;
            }
            Class<Object> next = it.next();
            for (int size4 = wn0Var.g.size() - 1; size4 >= 0; size4--) {
                if (next.isAssignableFrom(wn0Var.g.get(size4).getClass())) {
                    bitSet.set(size4);
                    i = size4;
                    break;
                }
            }
            if (i < 0) {
                s84.a("A required auto migration spec (", next.getCanonicalName(), ") is missing in the database configuration.");
                return;
            } else {
                Map<Class<Object>, Object> map = this.mAutoMigrationSpecs;
                ch5.a(wn0Var.g.get(i));
                map.put(next, null);
            }
        }
    }

    public void internalInitInvalidationTracker(cs4 cs4Var) {
        this.mInvalidationTracker.g(cs4Var);
    }

    public boolean isOpen() {
        ci ciVar = this.mAutoCloser;
        if (ciVar != null) {
            return ciVar.g();
        }
        cs4 cs4Var = this.mDatabase;
        return cs4Var != null && cs4Var.isOpen();
    }

    public Cursor query(fs4 fs4Var, CancellationSignal cancellationSignal) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        ds4 ds4Var = this.mOpenHelper;
        return cancellationSignal != null ? ds4Var.getWritableDatabase().I(fs4Var, cancellationSignal) : ds4Var.getWritableDatabase().p(fs4Var);
    }

    public <V> V runInTransaction(Callable<V> callable) {
        beginTransaction();
        try {
            try {
                V vCall = callable.call();
                setTransactionSuccessful();
                endTransaction();
                return vCall;
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                pj4.a(e2);
                endTransaction();
                return null;
            }
        } catch (Throwable th) {
            endTransaction();
            throw th;
        }
    }

    @Deprecated
    public void setTransactionSuccessful() {
        this.mOpenHelper.getWritableDatabase().w();
    }

    public Cursor query(fs4 fs4Var) {
        return query(fs4Var, (CancellationSignal) null);
    }

    public Cursor query(String str, Object[] objArr) {
        return this.mOpenHelper.getWritableDatabase().p(new ai4(str, objArr));
    }

    public void runInTransaction(Runnable runnable) {
        beginTransaction();
        try {
            runnable.run();
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }
}
