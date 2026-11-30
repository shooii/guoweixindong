package net.bitdynamic.bitdynamicapp.db;

import defpackage.*;
import io.netty.handler.codec.rtsp.RtspHeaders.Values;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AppDatabase_Impl$a extends x84$a {
    public final /* synthetic */ AppDatabase_Impl b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppDatabase_Impl$a(AppDatabase_Impl appDatabase_Impl, int i) {
        super(i);
        this.b = appDatabase_Impl;
    }

    public void createAllTables(cs4 cs4Var) {
        cs4Var.t("CREATE TABLE IF NOT EXISTS `ai_meeting` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT, `content` TEXT, `language` TEXT, `time` INTEGER NOT NULL, `file_name` TEXT, `duration` INTEGER NOT NULL, `summary` TEXT, `location` TEXT, `img_url_list` TEXT)");
        cs4Var.t("CREATE TABLE IF NOT EXISTS `interpretation` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `origin_text` TEXT, `translate_text` TEXT, `origin_summary` TEXT, `translate_summary` TEXT, `origin_language` TEXT, `translate_language` TEXT, `location` TEXT, `record_time` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `topic` TEXT)");
        cs4Var.t("CREATE TABLE IF NOT EXISTS `face_dialogue` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `mode` INTEGER NOT NULL, `side` INTEGER NOT NULL, `origin_text` TEXT, `translate_text` TEXT, `record_time` INTEGER NOT NULL)");
        cs4Var.t("CREATE TABLE IF NOT EXISTS `ai_chat` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `user_message` TEXT, `ai_message` TEXT, `record_time` INTEGER NOT NULL)");
        cs4Var.t("CREATE TABLE IF NOT EXISTS `device` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT, `ble_address` TEXT, `address` TEXT, `icon_url` TEXT, `model_url` TEXT)");
        cs4Var.t("CREATE TABLE IF NOT EXISTS `video_translation` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT, `name` TEXT, `origin_text` TEXT, `translate_text` TEXT, `origin_language` TEXT, `translate_language` TEXT, `location` TEXT, `record_time` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `data_type` INTEGER NOT NULL DEFAULT 0)");
        cs4Var.t("CREATE TABLE IF NOT EXISTS `dial_recent` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `phone` TEXT, `record_time` INTEGER NOT NULL)");
        cs4Var.t("CREATE TABLE IF NOT EXISTS `audio_history` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `file_name` TEXT, `record_time` INTEGER NOT NULL, `duration` INTEGER NOT NULL)");
        cs4Var.t("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        cs4Var.t("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a62f5000027fd523fa10b7a679db8586')");
    }

    public void dropAllTables(cs4 cs4Var) {
        cs4Var.t("DROP TABLE IF EXISTS `ai_meeting`");
        cs4Var.t("DROP TABLE IF EXISTS `interpretation`");
        cs4Var.t("DROP TABLE IF EXISTS `face_dialogue`");
        cs4Var.t("DROP TABLE IF EXISTS `ai_chat`");
        cs4Var.t("DROP TABLE IF EXISTS `device`");
        cs4Var.t("DROP TABLE IF EXISTS `video_translation`");
        cs4Var.t("DROP TABLE IF EXISTS `dial_recent`");
        cs4Var.t("DROP TABLE IF EXISTS `audio_history`");
        if (AppDatabase_Impl.access$000(this.b) == null || AppDatabase_Impl.access$100(this.b).size() <= 0) {
            return;
        }
        ch5.a(AppDatabase_Impl.access$200(this.b).get(0));
        throw null;
    }

    public void onCreate(cs4 cs4Var) {
        if (AppDatabase_Impl.access$300(this.b) == null || AppDatabase_Impl.access$400(this.b).size() <= 0) {
            return;
        }
        ch5.a(AppDatabase_Impl.access$500(this.b).get(0));
        throw null;
    }

    public void onOpen(cs4 cs4Var) {
        AppDatabase_Impl.access$602(this.b, cs4Var);
        AppDatabase_Impl.access$700(this.b, cs4Var);
        if (AppDatabase_Impl.access$800(this.b) == null || AppDatabase_Impl.access$900(this.b).size() <= 0) {
            return;
        }
        ch5.a(AppDatabase_Impl.access$1000(this.b).get(0));
        throw null;
    }

    public void onPreMigrate(cs4 cs4Var) {
        wm0.a(cs4Var);
    }

    public x84$b onValidateSchema(cs4 cs4Var) {
        HashMap map = new HashMap(10);
        map.put("id", new ov4$a("id", "INTEGER", true, 1, (String) null, 1));
        map.put("title", new ov4$a("title", "TEXT", false, 0, (String) null, 1));
        map.put("content", new ov4$a("content", "TEXT", false, 0, (String) null, 1));
        map.put("language", new ov4$a("language", "TEXT", false, 0, (String) null, 1));
        map.put(RtspHeaders.Values.TIME, new ov4$a(RtspHeaders.Values.TIME, "INTEGER", true, 0, (String) null, 1));
        map.put("file_name", new ov4$a("file_name", "TEXT", false, 0, (String) null, 1));
        map.put("duration", new ov4$a("duration", "INTEGER", true, 0, (String) null, 1));
        map.put("summary", new ov4$a("summary", "TEXT", false, 0, (String) null, 1));
        map.put("location", new ov4$a("location", "TEXT", false, 0, (String) null, 1));
        map.put("img_url_list", new ov4$a("img_url_list", "TEXT", false, 0, (String) null, 1));
        ov4 ov4Var = new ov4("ai_meeting", map, new HashSet(0), new HashSet(0));
        ov4 ov4VarA = ov4.a(cs4Var, "ai_meeting");
        if (!ov4Var.equals(ov4VarA)) {
            return new x84$b(false, "ai_meeting(net.bitdynamic.bitdynamicapp.model.AiMeetingModel).\n Expected:\n" + ov4Var + "\n Found:\n" + ov4VarA);
        }
        HashMap map2 = new HashMap(11);
        map2.put("id", new ov4$a("id", "INTEGER", true, 1, (String) null, 1));
        map2.put("origin_text", new ov4$a("origin_text", "TEXT", false, 0, (String) null, 1));
        map2.put("translate_text", new ov4$a("translate_text", "TEXT", false, 0, (String) null, 1));
        map2.put("origin_summary", new ov4$a("origin_summary", "TEXT", false, 0, (String) null, 1));
        map2.put("translate_summary", new ov4$a("translate_summary", "TEXT", false, 0, (String) null, 1));
        map2.put("origin_language", new ov4$a("origin_language", "TEXT", false, 0, (String) null, 1));
        map2.put("translate_language", new ov4$a("translate_language", "TEXT", false, 0, (String) null, 1));
        map2.put("location", new ov4$a("location", "TEXT", false, 0, (String) null, 1));
        map2.put("record_time", new ov4$a("record_time", "INTEGER", true, 0, (String) null, 1));
        map2.put("duration", new ov4$a("duration", "INTEGER", true, 0, (String) null, 1));
        map2.put("topic", new ov4$a("topic", "TEXT", false, 0, (String) null, 1));
        ov4 ov4Var2 = new ov4("interpretation", map2, new HashSet(0), new HashSet(0));
        ov4 ov4VarA2 = ov4.a(cs4Var, "interpretation");
        if (!ov4Var2.equals(ov4VarA2)) {
            return new x84$b(false, "interpretation(net.bitdynamic.bitdynamicapp.model.InterpretationModel).\n Expected:\n" + ov4Var2 + "\n Found:\n" + ov4VarA2);
        }
        HashMap map3 = new HashMap(6);
        map3.put("id", new ov4$a("id", "INTEGER", true, 1, (String) null, 1));
        map3.put(RtspHeaders.Values.MODE, new ov4$a(RtspHeaders.Values.MODE, "INTEGER", true, 0, (String) null, 1));
        map3.put("side", new ov4$a("side", "INTEGER", true, 0, (String) null, 1));
        map3.put("origin_text", new ov4$a("origin_text", "TEXT", false, 0, (String) null, 1));
        map3.put("translate_text", new ov4$a("translate_text", "TEXT", false, 0, (String) null, 1));
        map3.put("record_time", new ov4$a("record_time", "INTEGER", true, 0, (String) null, 1));
        ov4 ov4Var3 = new ov4("face_dialogue", map3, new HashSet(0), new HashSet(0));
        ov4 ov4VarA3 = ov4.a(cs4Var, "face_dialogue");
        if (!ov4Var3.equals(ov4VarA3)) {
            return new x84$b(false, "face_dialogue(net.bitdynamic.bitdynamicapp.model.FaceDialogueModel).\n Expected:\n" + ov4Var3 + "\n Found:\n" + ov4VarA3);
        }
        HashMap map4 = new HashMap(4);
        map4.put("id", new ov4$a("id", "INTEGER", true, 1, (String) null, 1));
        map4.put("user_message", new ov4$a("user_message", "TEXT", false, 0, (String) null, 1));
        map4.put("ai_message", new ov4$a("ai_message", "TEXT", false, 0, (String) null, 1));
        map4.put("record_time", new ov4$a("record_time", "INTEGER", true, 0, (String) null, 1));
        ov4 ov4Var4 = new ov4("ai_chat", map4, new HashSet(0), new HashSet(0));
        ov4 ov4VarA4 = ov4.a(cs4Var, "ai_chat");
        if (!ov4Var4.equals(ov4VarA4)) {
            return new x84$b(false, "ai_chat(net.bitdynamic.bitdynamicapp.model.AiChatModel).\n Expected:\n" + ov4Var4 + "\n Found:\n" + ov4VarA4);
        }
        HashMap map5 = new HashMap(6);
        map5.put("id", new ov4$a("id", "INTEGER", true, 1, (String) null, 1));
        map5.put("name", new ov4$a("name", "TEXT", false, 0, (String) null, 1));
        map5.put("ble_address", new ov4$a("ble_address", "TEXT", false, 0, (String) null, 1));
        map5.put("address", new ov4$a("address", "TEXT", false, 0, (String) null, 1));
        map5.put("icon_url", new ov4$a("icon_url", "TEXT", false, 0, (String) null, 1));
        map5.put("model_url", new ov4$a("model_url", "TEXT", false, 0, (String) null, 1));
        ov4 ov4Var5 = new ov4("device", map5, new HashSet(0), new HashSet(0));
        ov4 ov4VarA5 = ov4.a(cs4Var, "device");
        if (!ov4Var5.equals(ov4VarA5)) {
            return new x84$b(false, "device(net.bitdynamic.bitdynamicapp.model.Device).\n Expected:\n" + ov4Var5 + "\n Found:\n" + ov4VarA5);
        }
        HashMap map6 = new HashMap(11);
        map6.put("id", new ov4$a("id", "INTEGER", true, 1, (String) null, 1));
        map6.put("title", new ov4$a("title", "TEXT", false, 0, (String) null, 1));
        map6.put("name", new ov4$a("name", "TEXT", false, 0, (String) null, 1));
        map6.put("origin_text", new ov4$a("origin_text", "TEXT", false, 0, (String) null, 1));
        map6.put("translate_text", new ov4$a("translate_text", "TEXT", false, 0, (String) null, 1));
        map6.put("origin_language", new ov4$a("origin_language", "TEXT", false, 0, (String) null, 1));
        map6.put("translate_language", new ov4$a("translate_language", "TEXT", false, 0, (String) null, 1));
        map6.put("location", new ov4$a("location", "TEXT", false, 0, (String) null, 1));
        map6.put("record_time", new ov4$a("record_time", "INTEGER", true, 0, (String) null, 1));
        map6.put("duration", new ov4$a("duration", "INTEGER", true, 0, (String) null, 1));
        map6.put("data_type", new ov4$a("data_type", "INTEGER", true, 0, "0", 1));
        ov4 ov4Var6 = new ov4("video_translation", map6, new HashSet(0), new HashSet(0));
        ov4 ov4VarA6 = ov4.a(cs4Var, "video_translation");
        if (!ov4Var6.equals(ov4VarA6)) {
            return new x84$b(false, "video_translation(net.bitdynamic.bitdynamicapp.model.VideoTranslationModel).\n Expected:\n" + ov4Var6 + "\n Found:\n" + ov4VarA6);
        }
        HashMap map7 = new HashMap(3);
        map7.put("id", new ov4$a("id", "INTEGER", true, 1, (String) null, 1));
        map7.put("phone", new ov4$a("phone", "TEXT", false, 0, (String) null, 1));
        map7.put("record_time", new ov4$a("record_time", "INTEGER", true, 0, (String) null, 1));
        ov4 ov4Var7 = new ov4("dial_recent", map7, new HashSet(0), new HashSet(0));
        ov4 ov4VarA7 = ov4.a(cs4Var, "dial_recent");
        if (!ov4Var7.equals(ov4VarA7)) {
            return new x84$b(false, "dial_recent(net.bitdynamic.bitdynamicapp.model.DialRecentModel).\n Expected:\n" + ov4Var7 + "\n Found:\n" + ov4VarA7);
        }
        HashMap map8 = new HashMap(4);
        map8.put("id", new ov4$a("id", "INTEGER", true, 1, (String) null, 1));
        map8.put("file_name", new ov4$a("file_name", "TEXT", false, 0, (String) null, 1));
        map8.put("record_time", new ov4$a("record_time", "INTEGER", true, 0, (String) null, 1));
        map8.put("duration", new ov4$a("duration", "INTEGER", true, 0, (String) null, 1));
        ov4 ov4Var8 = new ov4("audio_history", map8, new HashSet(0), new HashSet(0));
        ov4 ov4VarA8 = ov4.a(cs4Var, "audio_history");
        if (ov4Var8.equals(ov4VarA8)) {
            return new x84$b(true, (String) null);
        }
        return new x84$b(false, "audio_history(net.bitdynamic.bitdynamicapp.model.AudioHistoryModel).\n Expected:\n" + ov4Var8 + "\n Found:\n" + ov4VarA8);
    }

    public void onPostMigrate(cs4 cs4Var) {
    }
}
