package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import java.util.List;
import net.bitdynamic.bitdynamicapp.model.AiChatModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface AiChatDao {
    void delete(AiChatModel aiChatModel);

    List<AiChatModel> get(String str, long j);

    List<AiChatModel> getAll();

    List<AiChatModel> getLimit(int i, int i2);

    List<AiChatModel> getList(long j);

    void insert(AiChatModel aiChatModel);

    void update(AiChatModel aiChatModel);
}
