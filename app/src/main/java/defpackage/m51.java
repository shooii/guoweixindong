package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import android.support.v4.media.session.PlaybackStateCompat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class m51 {
    public static final Map a;
    public static final Map b;

    static {
        HashMap map = new HashMap();
        a = map;
        HashMap map2 = new HashMap();
        b = map2;
        l51 l51Var = l51.d;
        map.put(1L, l51Var);
        map2.put(l51Var, Collections.singletonList(1L));
        map.put(2L, l51.f);
        map2.put((l51) map.get(2L), Collections.singletonList(2L));
        l51 l51Var2 = l51.g;
        map.put(4L, l51Var2);
        map2.put(l51Var2, Collections.singletonList(4L));
        l51 l51Var3 = l51.h;
        map.put(8L, l51Var3);
        map2.put(l51Var3, Collections.singletonList(8L));
        List listAsList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            a.put((Long) it.next(), l51.i);
        }
        b.put(l51.i, listAsList);
        List listAsList2 = Arrays.asList(Long.valueOf(PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID), Long.valueOf(PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH), 256L, 512L);
        Iterator it2 = listAsList2.iterator();
        while (it2.hasNext()) {
            a.put((Long) it2.next(), l51.j);
        }
        b.put(l51.j, listAsList2);
    }

    public static Long a(l51 l51Var, DynamicRangeProfiles dynamicRangeProfiles) {
        List<Long> list = (List) b.get(l51Var);
        if (list == null) {
            return null;
        }
        Set<Long> supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        for (Long l : list) {
            if (supportedProfiles.contains(l)) {
                return l;
            }
        }
        return null;
    }

    public static l51 b(long j) {
        return (l51) a.get(Long.valueOf(j));
    }
}
