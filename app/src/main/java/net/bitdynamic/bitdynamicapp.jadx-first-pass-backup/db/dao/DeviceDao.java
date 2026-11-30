package net.bitdynamic.bitdynamicapp.db.dao;

import defpackage.*;
import java.util.List;
import net.bitdynamic.bitdynamicapp.model.Device;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface DeviceDao {
    void clear();

    void delete(Device device);

    List<Device> getAll();

    void insert(List<Device> list);

    void insert(Device device);

    void update(Device device);
}
