package cn.jiguang.ak;

import java.util.UUID;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class e {
    public static final e a = new e(new UUID(0, 0));
    private final UUID b;

    public e(UUID uuid) {
        this.b = uuid == null ? UUID.randomUUID() : uuid;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && e.class == obj.getClass() && this.b.compareTo(((e) obj).b) == 0;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return this.b.toString().replace("-", "");
    }

    public e() {
        this(null);
    }
}
