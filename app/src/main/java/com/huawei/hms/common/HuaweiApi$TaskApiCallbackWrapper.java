package com.huawei.hms.common;

import com.huawei.hms.common.internal.AnyClient$CallBack;
import com.huawei.hms.common.internal.TaskApiCallWrapper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HuaweiApi$TaskApiCallbackWrapper {
    private final TaskApiCallWrapper a;
    private final AnyClient$CallBack b;

    public HuaweiApi$TaskApiCallbackWrapper(TaskApiCallWrapper taskApiCallWrapper, AnyClient$CallBack anyClient$CallBack) {
        this.a = taskApiCallWrapper;
        this.b = anyClient$CallBack;
    }

    public TaskApiCallWrapper a() {
        return this.a;
    }

    public AnyClient$CallBack b() {
        return this.b;
    }
}
