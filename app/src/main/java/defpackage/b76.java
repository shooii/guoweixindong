package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class b76 implements Map, Serializable {

    @CheckForNull
    private transient f76 zza;

    @CheckForNull
    private transient f76 zzb;

    @CheckForNull
    private transient h66 zzc;

    public static b76 zzc(Object obj, Object obj2) {
        b46.b("optional-module-barcode", "com.google.android.gms.vision.barcode");
        return x96.zzg(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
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
        return fa6.a(zzf());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        f76 f76Var = this.zzb;
        if (f76Var != null) {
            return f76Var;
        }
        f76 f76VarZze = zze();
        this.zzb = f76VarZze;
        return f76VarZze;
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
        b46.a(size, "size");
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

    public abstract h66 zza();

    public final h66 zzb() {
        h66 h66Var = this.zzc;
        if (h66Var != null) {
            return h66Var;
        }
        h66 h66VarZza = zza();
        this.zzc = h66VarZza;
        return h66VarZza;
    }

    public abstract f76 zzd();

    public abstract f76 zze();

    public final f76 zzf() {
        f76 f76Var = this.zza;
        if (f76Var != null) {
            return f76Var;
        }
        f76 f76VarZzd = zzd();
        this.zza = f76VarZzd;
        return f76VarZzd;
    }
}
