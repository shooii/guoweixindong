package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class o67 implements Map, Serializable {

    @CheckForNull
    private transient d87 zza;

    @CheckForNull
    private transient d87 zzb;

    @CheckForNull
    private transient jw6 zzc;

    public static o67 zzc(Object obj, Object obj2) {
        in6.a("optional-module-barcode", "com.google.android.gms.vision.barcode");
        return fh7.zzg(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(@CheckForNull Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(@CheckForNull Object obj) {
        return zzb().contains(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set entrySet() {
        return zzf();
    }

    @Override // java.util.Map
    public final boolean equals(@CheckForNull Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    @CheckForNull
    public abstract Object get(@CheckForNull Object obj);

    @Override // java.util.Map
    @CheckForNull
    public final Object getOrDefault(@CheckForNull Object obj, @CheckForNull Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return fw5.a(zzf());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        d87 d87Var = this.zzb;
        if (d87Var != null) {
            return d87Var;
        }
        d87 d87VarZze = zze();
        this.zzb = d87VarZze;
        return d87VarZze;
    }

    @Override // java.util.Map
    @CheckForNull
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @CheckForNull
    @Deprecated
    public final Object remove(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        if (size < 0) {
            a.a("size cannot be negative but was: ", size);
            return null;
        }
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map$Entry map$Entry : entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(map$Entry.getKey());
            sb.append('=');
            sb.append(map$Entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return zzb();
    }

    public abstract jw6 zza();

    public final jw6 zzb() {
        jw6 jw6Var = this.zzc;
        if (jw6Var != null) {
            return jw6Var;
        }
        jw6 jw6VarZza = zza();
        this.zzc = jw6VarZza;
        return jw6VarZza;
    }

    public abstract d87 zzd();

    public abstract d87 zze();

    public final d87 zzf() {
        d87 d87Var = this.zza;
        if (d87Var != null) {
            return d87Var;
        }
        d87 d87VarZzd = zzd();
        this.zza = d87VarZzd;
        return d87VarZzd;
    }
}
