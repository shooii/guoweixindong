package defpackage;

import io.netty.handler.codec.http2.Http2CodecUtil;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class x0$a {
    public /* synthetic */ x0$a(ts0 ts0Var) {
        this();
    }

    public final void a(int i, int i2, int i3) {
        if (i >= 0 && i2 <= i3) {
            if (i <= i2) {
                return;
            }
            th5.a("startIndex: ", i, " > endIndex: ", i2);
        } else {
            throw new IndexOutOfBoundsException("startIndex: " + i + ", endIndex: " + i2 + ", size: " + i3);
        }
    }

    public final void b(int i, int i2) {
        if (i < 0 || i >= i2) {
            pu.a("index: ", i, ", size: ", i2);
        }
    }

    public final void c(int i, int i2) {
        if (i < 0 || i > i2) {
            pu.a("index: ", i, ", size: ", i2);
        }
    }

    public final void d(int i, int i2, int i3) {
        if (i >= 0 && i2 <= i3) {
            if (i <= i2) {
                return;
            }
            th5.a("fromIndex: ", i, " > toIndex: ", i2);
        } else {
            throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + i3);
        }
    }

    public final int e(int i, int i2) {
        int i3 = i + (i >> 1);
        if (i3 - i2 < 0) {
            i3 = i2;
        }
        if (i3 - 2147483639 <= 0) {
            return i3;
        }
        if (i2 > 2147483639) {
            return Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE;
        }
        return 2147483639;
    }

    public final boolean f(Collection collection, Collection collection2) {
        collection.getClass();
        collection2.getClass();
        if (collection.size() != collection2.size()) {
            return false;
        }
        Iterator it = collection2.iterator();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            if (!nc2.a(it2.next(), it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int g(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        int iHashCode = 1;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode = (iHashCode * 31) + (next != null ? next.hashCode() : 0);
        }
        return iHashCode;
    }

    public x0$a() {
    }
}
