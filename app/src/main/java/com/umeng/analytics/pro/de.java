package com.umeng.analytics.pro;

import com.umeng.analytics.pro.de;
import com.umeng.analytics.pro.dl;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface de<T extends de<?, ?>, F extends dl> extends Serializable {
    void clear();

    de<T, F> deepCopy();

    F fieldForId(int i);

    void read(ed edVar) throws dk;

    void write(ed edVar) throws dk;
}
