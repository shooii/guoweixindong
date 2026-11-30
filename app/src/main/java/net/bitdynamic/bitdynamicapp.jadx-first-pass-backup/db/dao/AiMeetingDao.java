package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import java.util.List;
import net.bitdynamic.bitdynamicapp.model.AiMeetingModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface AiMeetingDao {
    void delete(AiMeetingModel aiMeetingModel);

    List<AiMeetingModel> getAll();

    List<AiMeetingModel> getByContent(String str);

    List<AiMeetingModel> getByTime(long j);

    List<AiMeetingModel> getByTitle(String str);

    List<AiMeetingModel> getLimit(int i, int i2);

    Long getTotalNum();

    void insert(List<AiMeetingModel> list);

    void insert(AiMeetingModel aiMeetingModel);

    void update(AiMeetingModel aiMeetingModel);
}
