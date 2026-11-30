package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import java.util.List;
import net.bitdynamic.bitdynamicapp.model.InterpretationModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface InterpretationDao {
    void delete(InterpretationModel interpretationModel);

    List<InterpretationModel> getAll();

    List<InterpretationModel> getById(int i);

    List<InterpretationModel> getByRecordTime(long j);

    List<InterpretationModel> getCallList();

    void insert(InterpretationModel interpretationModel);

    void update(InterpretationModel interpretationModel);
}
