package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface ImChatItem extends Serializable {
    public static final int DT_CHAT = 1;
    public static final int DT_FRIEND = 0;
    public static final int DT_FRIEND_APPLICATION = 10;
    public static final int DT_FRIEND_LIST = 30;
    public static final int DT_FRIEND_RECOMMEND = 40;
    public static final int DT_FRIEND_REQUEST = 20;
    public static final int HANDLE_AGREE = 1;
    public static final int HANDLE_DECLINED = -1;
    public static final int HANDLING = 0;
    public static final int MESSAGE_TYPE_FILE = 3;
    public static final int MESSAGE_TYPE_IMAGE = 1;
    public static final int MESSAGE_TYPE_MERGER = 5;
    public static final int MESSAGE_TYPE_QUOTE = 4;
    public static final int MESSAGE_TYPE_TEXT = 0;
    public static final int MESSAGE_TYPE_VIDEO = 2;
    public static final int TYPE_CONTENT = 2;
    public static final int TYPE_DIVIDER = 0;
    public static final int TYPE_MESSAGE_RECV = 0;
    public static final int TYPE_MESSAGE_SEND = 1;
    public static final int TYPE_TITLE = 1;
}
