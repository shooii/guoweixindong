package defpackage;

import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hd3$a extends LinkedHashMap {
    private final int maxSize;

    public hd3$a(int i) {
        super(16, 0.75f, false);
        this.maxSize = i;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map$Entry<String, Date> map$Entry) {
        return size() > this.maxSize;
    }
}
