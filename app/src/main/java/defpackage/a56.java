package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class a56 extends AbstractSet {
    public final /* synthetic */ s56 a;

    public a56(s56 s56Var) {
        this.a = s56Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map mapZzl = this.a.zzl();
        if (mapZzl != null) {
            return mapZzl.entrySet().contains(obj);
        }
        if (obj instanceof Map$Entry) {
            Map$Entry map$Entry = (Map$Entry) obj;
            int iZzd = s56.zzd(this.a, map$Entry.getKey());
            if (iZzd != -1 && j06.a(s56.zzj(this.a, iZzd), map$Entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        s56 s56Var = this.a;
        Map mapZzl = s56Var.zzl();
        return mapZzl != null ? mapZzl.entrySet().iterator() : new u46(s56Var);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Map mapZzl = this.a.zzl();
        if (mapZzl != null) {
            return mapZzl.entrySet().remove(obj);
        }
        if (!(obj instanceof Map$Entry)) {
            return false;
        }
        Map$Entry map$Entry = (Map$Entry) obj;
        s56 s56Var = this.a;
        if (s56Var.zzr()) {
            return false;
        }
        int iZzc = s56.zzc(s56Var);
        Object key = map$Entry.getKey();
        Object value = map$Entry.getValue();
        s56 s56Var2 = this.a;
        int iB = v56.b(key, value, iZzc, s56.zzi(s56Var2), s56.zzs(s56Var2), s56.zzt(s56Var2), s56.zzu(s56Var2));
        if (iB == -1) {
            return false;
        }
        this.a.zzq(iB, iZzc);
        s56 s56Var3 = this.a;
        s56.zzm(s56Var3, s56.zzb(s56Var3) - 1);
        this.a.zzo();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.size();
    }
}
