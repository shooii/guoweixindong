package com.huawei.hms.api;

import com.huawei.hms.support.api.entity.auth.PermissionInfo;
import com.huawei.hms.support.api.entity.auth.Scope;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class Api$Options<O> {
    public List<PermissionInfo> getPermissionInfoList(O o) {
        return Collections.EMPTY_LIST;
    }

    public List<Scope> getScopeList(O o) {
        return Collections.EMPTY_LIST;
    }
}
