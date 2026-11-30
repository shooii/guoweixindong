package com.microsoft.cognitiveservices.speech;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Connection$1 implements Callable<Void> {
    final /* synthetic */ Connection this$0;
    final /* synthetic */ String val$finalPath;
    final /* synthetic */ String val$finalPayload;
    final /* synthetic */ Connection val$thisConnection;

    public Connection$1(Connection connection, String str, String str2, Connection connection2) {
        this.this$0 = connection;
        this.val$finalPath = str;
        this.val$finalPayload = str2;
        this.val$thisConnection = connection2;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() {
        Connection.access$200(this.val$thisConnection, new Connection$1$1(this));
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
