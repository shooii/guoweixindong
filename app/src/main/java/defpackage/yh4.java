package defpackage;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class yh4 implements ez3 {
    private final Class<?> clazz;
    private final Set<String> excludes;
    private final Set<String> includes;
    private int maxLevel;

    public yh4(Class cls, String... strArr) {
        this.includes = new HashSet();
        this.excludes = new HashSet();
        this.clazz = cls;
        for (String str : strArr) {
            if (str != null) {
                this.includes.add(str);
            }
        }
    }

    public Class<?> getClazz() {
        return this.clazz;
    }

    public Set getExcludes() {
        return this.excludes;
    }

    public Set getIncludes() {
        return this.includes;
    }

    public int getMaxLevel() {
        return this.maxLevel;
    }

    @Override // defpackage.ez3
    public boolean process(ig2 ig2Var, Object obj, String str) {
        if (obj == null) {
            return true;
        }
        Class<?> cls = this.clazz;
        if (cls != null && !cls.isInstance(obj)) {
            return this.excludes.size() != 0 && this.includes.isEmpty() && this.maxLevel == 0;
        }
        if (this.excludes.contains(str)) {
            return false;
        }
        if (this.maxLevel <= 0 || ig2Var.p0() <= this.maxLevel) {
            return this.includes.size() == 0 || this.includes.contains(str);
        }
        return false;
    }

    public void setMaxLevel(int i) {
        this.maxLevel = i;
    }

    public yh4(String... strArr) {
        this(null, strArr);
    }
}
