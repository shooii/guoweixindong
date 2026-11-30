package com.microsoft.cognitiveservices.speech;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Connection$2 implements Runnable {
    final /* synthetic */ Connection this$0;
    final /* synthetic */ Connection val$_this;

    public Connection$2(Connection connection, Connection connection2) {
        this.this$0 = connection;
        this.val$_this = connection2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Connection._connectionObjects.add(this.val$_this);
        Connection connection = this.this$0;
        Connection.access$300(connection, Connection.access$000(connection).getValue());
    }
}
