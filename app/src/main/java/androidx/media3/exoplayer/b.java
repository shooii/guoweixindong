package androidx.media3.exoplayer;

import android.media.MediaFormat;
import android.os.Bundle;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b {
    public static final b b = new b$b().a();
    public final Map a;

    public b(Map map) {
        this.a = Collections.unmodifiableMap(map);
    }

    public static /* synthetic */ Map a(b bVar) {
        return bVar.a;
    }

    public static b$b d(MediaFormat mediaFormat, Set set) {
        b$b b_b = new b$b();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (mediaFormat.containsKey(str)) {
                int valueTypeForKey = mediaFormat.getValueTypeForKey(str);
                if (valueTypeForKey == 1) {
                    b_b.e(str, mediaFormat.getInteger(str));
                } else if (valueTypeForKey == 2) {
                    b_b.f(str, mediaFormat.getLong(str));
                } else if (valueTypeForKey == 3) {
                    b_b.d(str, mediaFormat.getFloat(str));
                } else if (valueTypeForKey == 4) {
                    b_b.g(str, mediaFormat.getString(str));
                } else if (valueTypeForKey == 5) {
                    b_b.c(str, mediaFormat.getByteBuffer(str));
                }
            }
        }
        return b_b;
    }

    public void b(MediaFormat mediaFormat) {
        for (Map$Entry map$Entry : this.a.entrySet()) {
            String str = (String) map$Entry.getKey();
            Object value = map$Entry.getValue();
            if (value == null) {
                mediaFormat.setString(str, null);
            } else if (value instanceof Integer) {
                mediaFormat.setInteger(str, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                mediaFormat.setLong(str, ((Long) value).longValue());
            } else if (value instanceof Float) {
                mediaFormat.setFloat(str, ((Float) value).floatValue());
            } else if (value instanceof String) {
                mediaFormat.setString(str, (String) value);
            } else if (value instanceof ByteBuffer) {
                mediaFormat.setByteBuffer(str, (ByteBuffer) value);
            }
        }
    }

    public b$b c() {
        return new b$b(this, null);
    }

    public Set e() {
        return this.a.keySet();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.a.equals(((b) obj).a);
        }
        return false;
    }

    public Bundle f() {
        Bundle bundle = new Bundle();
        for (Map$Entry map$Entry : this.a.entrySet()) {
            String str = (String) map$Entry.getKey();
            Object value = map$Entry.getValue();
            if (value != null) {
                if (value instanceof Integer) {
                    bundle.putInt(str, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    bundle.putLong(str, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    bundle.putFloat(str, ((Float) value).floatValue());
                } else if (value instanceof String) {
                    bundle.putString(str, (String) value);
                } else if (value instanceof ByteBuffer) {
                    ByteBuffer byteBuffer = (ByteBuffer) value;
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.duplicate().get(bArr);
                    bundle.putByteArray(str, bArr);
                }
            }
        }
        return bundle;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public /* synthetic */ b(Map map, b$a b_a) {
        this(map);
    }
}
