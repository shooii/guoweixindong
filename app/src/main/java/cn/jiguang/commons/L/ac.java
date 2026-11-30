package cn.jiguang.commons.L;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock;
import java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ac {
    private SharedPreferences a;
    private final ReentrantReadWriteLock c;
    private final ReentrantReadWriteLock$ReadLock d;
    private final ReentrantReadWriteLock$WriteLock e;

    private ac() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.c = reentrantReadWriteLock;
        this.d = reentrantReadWriteLock.readLock();
        this.e = reentrantReadWriteLock.writeLock();
        this.a = h.a().getSharedPreferences("app_prefs", 0);
    }

    public String a(String str, String str2) {
        this.d.lock();
        try {
            String string = this.a.getString(ad.a(str), str2);
            if (!TextUtils.equals(string, str2)) {
                string = ad.a(string);
            }
            return string;
        } finally {
            this.d.unlock();
        }
    }

    public void c(String str, String str2) {
        this.e.lock();
        try {
            this.a.edit().putString(ad.a(str), ad.a(str2)).apply();
        } finally {
            this.e.unlock();
        }
    }

    public /* synthetic */ ac(ac$a ac_a) {
        this();
    }

    public void c(String str, long j) {
        this.e.lock();
        try {
            this.a.edit().putLong(ad.a(str), j).apply();
        } finally {
            this.e.unlock();
        }
    }

    public long a(String str, long j) {
        this.d.lock();
        try {
            return this.a.getLong(ad.a(str), j);
        } finally {
            this.d.unlock();
        }
    }

    public void c(String str, int i) {
        this.e.lock();
        try {
            this.a.edit().putInt(ad.a(str), i).apply();
        } finally {
            this.e.unlock();
        }
    }

    public static ac a() {
        return ac$b.a();
    }

    public int a(String str, int i) {
        this.d.lock();
        try {
            return this.a.getInt(ad.a(str), i);
        } finally {
            this.d.unlock();
        }
    }

    public void a(String str) {
        this.e.lock();
        try {
            this.a.edit().remove(str).apply();
        } finally {
            this.e.unlock();
        }
    }
}
