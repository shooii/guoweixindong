package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.db.AppDatabase;
import net.bitdynamic.bitdynamicapp.db.dao.InterpretationDao;
import net.bitdynamic.bitdynamicapp.model.InterpretationModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class z05 {
    public final InterpretationDao c;
    public final m42 b = new m42();
    public sp0 a = new sp0();

    public z05() {
        AppDatabase appDatabase = MyApplication.e;
        this.c = (appDatabase == null ? AppDatabase.getInstance(MyApplication.c) : appDatabase).interpretationDao();
    }

    public static /* synthetic */ void a(z05 z05Var) {
        z05Var.e();
    }

    public static /* bridge */ /* synthetic */ m42 b(z05 z05Var) {
        return z05Var.b;
    }

    public static /* bridge */ /* synthetic */ InterpretationDao c(z05 z05Var) {
        return z05Var.c;
    }

    public void d() {
        new Thread(new y05(this)).start();
    }

    public final /* synthetic */ void e() {
        try {
            for (InterpretationModel interpretationModel : this.c.getAll()) {
                if (interpretationModel.getDuration() >= 300 && TextUtils.isEmpty(interpretationModel.getTopic())) {
                    f(interpretationModel);
                    SystemClock.sleep(5000L);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void f(InterpretationModel interpretationModel) {
        String originText = interpretationModel.getOriginText();
        if (TextUtils.isEmpty(originText) || originText.length() <= 20) {
            return;
        }
        this.a.f("你是一名专业的信息提取助手。\n任务：\n从输入文本中提取最能代表核心内容的3个关键词。\n规则：\n关键词数量固定为3个。\n按重要性从高到低排序。\n优先提取实体、技术术语、业务概念和核心名词。\n去除停用词、修饰词和重复含义词。\n无论输入是什么语言，输出必须为简体中文。\n先理解原文含义，再进行中文归一化表达。\n专有名词优先采用通用中文译名。\n仅返回一行结果，以英文逗号分隔。\n不输出解释、引号、编号或其他内容。\n文本：".concat(originText), new z05$a(this, interpretationModel));
    }
}
