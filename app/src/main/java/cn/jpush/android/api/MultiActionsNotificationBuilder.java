package cn.jpush.android.api;

import android.app.ActivityOptions;
import android.app.Notification;
import android.app.Notification$Builder;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build$VERSION;
import android.os.Bundle;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.service.JNotifyActivity;
import cn.jpush.android.x.b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MultiActionsNotificationBuilder extends DefaultPushNotificationBuilder {
    private static final String INTENT_NOTIFICATION_CLICK_ACTION_PROXY = "cn.jpush.android.intent.NOTIFICATION_CLICK_ACTION_PROXY";
    private static final String NOTI_ACT_EXTRA_STR = "notification_action_extra_string";
    private static final String NOTI_ACT_RES_ID = "notification_action_res_id";
    private static final String NOTI_ACT_TEXT = "notification_action_text";
    private static final String TAG = "MultiActionsNotificationBuilder";
    private JSONArray actionJSONArray = new JSONArray();
    protected Context mContext;

    public MultiActionsNotificationBuilder(Context context) {
        this.mContext = context;
    }

    public static PushNotificationBuilder parseFromPreference(Context context, String str) {
        MultiActionsNotificationBuilder multiActionsNotificationBuilder = new MultiActionsNotificationBuilder(context);
        try {
            multiActionsNotificationBuilder.actionJSONArray = new JSONArray(str);
            return multiActionsNotificationBuilder;
        } catch (JSONException e) {
            Logger.ww(TAG, "Parse builder from preference failed!" + e);
            return multiActionsNotificationBuilder;
        }
    }

    public void addJPushAction(int i, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(NOTI_ACT_RES_ID, i);
            jSONObject.put(NOTI_ACT_TEXT, str);
            jSONObject.put(NOTI_ACT_EXTRA_STR, str2);
            this.actionJSONArray.put(jSONObject);
            Logger.i(TAG, this.actionJSONArray.toString());
        } catch (JSONException e) {
            Logger.ww(TAG, "Construct action failed!" + e);
        }
    }

    @Override // cn.jpush.android.api.DefaultPushNotificationBuilder
    public Notification getNotification(Notification$Builder notification$Builder) {
        JSONArray jSONArray;
        ActivityOptions activityOptionsMakeBasic;
        int i = 0;
        while (true) {
            int length = this.actionJSONArray.length();
            jSONArray = this.actionJSONArray;
            if (i >= length) {
                break;
            }
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                Bundle bundle = null;
                if (Build$VERSION.SDK_INT >= 34) {
                    try {
                        activityOptionsMakeBasic = ActivityOptions.makeBasic();
                        try {
                            int i2 = ActivityOptions.class.getField("MODE_BACKGROUND_ACTIVITY_START_ALLOWED").getInt(null);
                            ActivityOptions.class.getField("MODE_BACKGROUND_ACTIVITY_START_DENIED").getInt(null);
                            ActivityOptions.class.getMethod("setPendingIntentCreatorBackgroundActivityStartMode", Integer.TYPE).invoke(activityOptionsMakeBasic, Integer.valueOf(i2));
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                        activityOptionsMakeBasic = null;
                    }
                } else {
                    activityOptionsMakeBasic = null;
                }
                Intent intent = new Intent("cn.jpush.android.intent.NOTIFICATION_CLICK_ACTION_PROXY");
                intent.putExtra(JPushInterface.EXTRA_NOTIFICATION_ACTION_EXTRA, jSONObject.getString(NOTI_ACT_EXTRA_STR));
                intent.setClass(this.mContext, JNotifyActivity.class);
                intent.setFlags(8388608);
                intent.putExtra("isNotification", true);
                intent.putExtra("multi_notification_msg", this.notificationMessage);
                Context context = this.mContext;
                if (activityOptionsMakeBasic != null) {
                    bundle = activityOptionsMakeBasic.toBundle();
                }
                PendingIntent activity = PendingIntent.getActivity(context, i, intent, 201326592, bundle);
                Logger.i(TAG, "Add notification action: res - " + jSONObject.getInt(NOTI_ACT_RES_ID) + ", string - " + jSONObject.getString(NOTI_ACT_TEXT) + ", extra - " + jSONObject.getString(NOTI_ACT_EXTRA_STR));
                notification$Builder.addAction(jSONObject.getInt(NOTI_ACT_RES_ID), jSONObject.getString(NOTI_ACT_TEXT), activity).setAutoCancel(true);
            } catch (JSONException e) {
                Logger.ww(TAG, "Parse Action from preference preference failed!" + e);
            }
            i++;
        }
        if (jSONArray.length() == 0) {
            Context context2 = this.context;
            NotificationMessage notificationMessage = this.notificationMessage;
            b.a(context2, notificationMessage.customButtons, notification$Builder, notificationMessage.msgId, (byte) notificationMessage.platform);
        }
        return notification$Builder.build();
    }

    @Override // cn.jpush.android.api.DefaultPushNotificationBuilder
    public String toString() {
        return this.actionJSONArray.toString();
    }
}
