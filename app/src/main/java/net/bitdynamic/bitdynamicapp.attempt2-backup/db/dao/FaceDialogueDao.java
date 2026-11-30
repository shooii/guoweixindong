package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import java.util.List;
import net.bitdynamic.bitdynamicapp.model.FaceDialogueModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface FaceDialogueDao {
    void delete(FaceDialogueModel faceDialogueModel);

    List<FaceDialogueModel> getAll();

    List<FaceDialogueModel> getByMode(int i);

    void insert(FaceDialogueModel faceDialogueModel);

    void update(FaceDialogueModel faceDialogueModel);
}
