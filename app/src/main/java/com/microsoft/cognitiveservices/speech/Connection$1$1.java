package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Connection$1$1 implements Runnable {
    final /* synthetic */ Connection$1 this$1;

    public Connection$1$1(Connection$1 connection$1) {
        this.this$1 = connection$1;
    }

    @Override // java.lang.Runnable
    public void run() {
        Connection connection = this.this$1.this$0;
        SafeHandle safeHandleAccess$000 = Connection.access$000(connection);
        Connection$1 connection$1 = this.this$1;
        Contracts.throwIfFail(Connection.access$100(connection, safeHandleAccess$000, connection$1.val$finalPath, connection$1.val$finalPayload));
    }
}
