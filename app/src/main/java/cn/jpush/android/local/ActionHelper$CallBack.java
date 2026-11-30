package cn.jpush.android.local;

import android.content.Context;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ActionHelper$CallBack {
    public static final String TYPE_ADD_CALLBACK_SUCCESS = "add_callback_success";
    public static final String TYPE_REGISTER = "register";
    public static final String TYPE_TCP_CONNECTED = "tcp_connected";

    public abstract void onData(Context context, String str, Object obj);
}
