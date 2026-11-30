package cn.jpush.android.data;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class JPushCollectControl implements Serializable {
    private static final int APP_LISTS = 1001;
    public static final int APP_RUNNING = 1013;
    private static final int BSSID = 1007;
    private static final int CELL = 1008;
    private static final int GPS = 1000;
    private static final int IMEI = 1003;
    public static final int IMSI = 1010;
    private static final int MAC = 1005;
    private static final int SSID = 1006;
    public static final int WIFI = 1012;
    private static final long serialVersionUID = -3135447319267654288L;
    private ArrayList<Integer> mEnableDatas = new ArrayList<>();
    private ArrayList<Integer> mDisableDatas = new ArrayList<>();

    public JPushCollectControl(JPushCollectControl$Builder jPushCollectControl$Builder) {
        if (JPushCollectControl$Builder.access$000(jPushCollectControl$Builder) != null && !JPushCollectControl$Builder.access$000(jPushCollectControl$Builder).isEmpty()) {
            this.mDisableDatas.addAll(JPushCollectControl$Builder.access$000(jPushCollectControl$Builder));
        }
        if (JPushCollectControl$Builder.access$100(jPushCollectControl$Builder) == null || JPushCollectControl$Builder.access$100(jPushCollectControl$Builder).isEmpty()) {
            return;
        }
        this.mEnableDatas.addAll(JPushCollectControl$Builder.access$100(jPushCollectControl$Builder));
    }

    public ArrayList<Integer> getDisableDatas() {
        return this.mDisableDatas;
    }

    public ArrayList<Integer> getEnableDatas() {
        return this.mEnableDatas;
    }
}
