package com.bluetrum.devicemanager.db;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface BlockRecordDao {
    void deleteAll();

    void deleteBlockRecord(BlockRecord blockRecord);

    void deleteBlockRecord(String str);

    BlockRecord getBlockRecord(String str);

    void insertBlockRecord(BlockRecord blockRecord);

    void updateBlockRecord(BlockRecord blockRecord);

    int updateBlockTime(String str, long j);
}
