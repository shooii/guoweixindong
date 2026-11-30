package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import java.util.List;
import net.bitdynamic.bitdynamicapp.model.DialRecentModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface DialRecentDao {
    void clear();

    void delete(DialRecentModel dialRecentModel);

    List<DialRecentModel> get(String str);

    List<DialRecentModel> getAll();

    void insert(DialRecentModel dialRecentModel);

    void update(DialRecentModel dialRecentModel);
}
