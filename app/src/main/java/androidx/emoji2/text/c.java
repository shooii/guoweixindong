package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import defpackage.hw3;
import defpackage.ud;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    public static final Object n = new Object();
    public static final Object o = new Object();
    public static volatile c p;
    public final Set b;
    public final c$b e;
    public final c$g f;
    public final boolean g;
    public final boolean h;
    public final int[] i;
    public final boolean j;
    public final int k;
    public final int l;
    public final c$d m;
    public final ReadWriteLock a = new ReentrantReadWriteLock();
    public volatile int c = 3;
    public final Handler d = new Handler(Looper.getMainLooper());

    public c(c$c c_c) {
        this.g = c_c.b;
        this.h = c_c.c;
        this.i = c_c.d;
        this.j = c_c.f;
        this.k = c_c.g;
        this.f = c_c.a;
        this.l = c_c.h;
        this.m = c_c.i;
        ud udVar = new ud();
        this.b = udVar;
        Set set = c_c.e;
        if (set != null && !set.isEmpty()) {
            udVar.addAll(c_c.e);
        }
        this.e = new c$a(this);
        l();
    }

    public static /* synthetic */ c$d a(c cVar) {
        return cVar.m;
    }

    public static c b() {
        c cVar;
        synchronized (n) {
            cVar = p;
            hw3.j(cVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return cVar;
    }

    public static boolean e(InputConnection inputConnection, Editable editable, int i, int i2, boolean z) {
        return d.c(inputConnection, editable, i, i2, z);
    }

    public static boolean f(Editable editable, int i, KeyEvent keyEvent) {
        return d.d(editable, i, keyEvent);
    }

    public static c g(c$c c_c) {
        c cVar;
        c cVar2 = p;
        if (cVar2 != null) {
            return cVar2;
        }
        synchronized (n) {
            try {
                cVar = p;
                if (cVar == null) {
                    cVar = new c(c_c);
                    p = cVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    public static boolean h() {
        return p != null;
    }

    public int c() {
        return this.k;
    }

    public int d() {
        this.a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    public boolean i() {
        return this.j;
    }

    public final boolean j() {
        return d() == 1;
    }

    public void k() {
        hw3.j(this.l == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (j()) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.c == 0) {
                this.a.writeLock().unlock();
                return;
            }
            this.c = 0;
            this.a.writeLock().unlock();
            this.e.a();
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    public final void l() {
        this.a.writeLock().lock();
        try {
            if (this.l == 0) {
                this.c = 0;
            }
            this.a.writeLock().unlock();
            if (d() == 0) {
                this.e.a();
            }
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    public void m(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new c$f(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public void n() {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = 1;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new c$f(arrayList, this.c));
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    public CharSequence o(CharSequence charSequence) {
        return p(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public CharSequence p(CharSequence charSequence, int i, int i2) {
        return q(charSequence, i, i2, Integer.MAX_VALUE);
    }

    public CharSequence q(CharSequence charSequence, int i, int i2, int i3) {
        return r(charSequence, i, i2, i3, 0);
    }

    public CharSequence r(CharSequence charSequence, int i, int i2, int i3, int i4) {
        boolean z;
        hw3.j(j(), "Not initialized yet");
        hw3.e(i, "start cannot be negative");
        hw3.e(i2, "end cannot be negative");
        hw3.e(i3, "maxEmojiCount cannot be negative");
        hw3.b(i <= i2, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        hw3.b(i <= charSequence.length(), "start should be < than charSequence length");
        hw3.b(i2 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i == i2) {
            return charSequence;
        }
        if (i4 != 1) {
            z = i4 != 2 ? this.g : false;
        } else {
            z = true;
        }
        return this.e.b(charSequence, i, i2, i3, z);
    }

    public void s(c$e c_e) {
        hw3.h(c_e, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            if (this.c == 1 || this.c == 2) {
                this.d.post(new c$f(c_e, this.c));
            } else {
                this.b.add(c_e);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }

    public void t(c$e c_e) {
        hw3.h(c_e, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            this.b.remove(c_e);
        } finally {
            this.a.writeLock().unlock();
        }
    }

    public void u(EditorInfo editorInfo) {
        if (!j() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.e.c(editorInfo);
    }
}
