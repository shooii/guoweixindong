package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@Deprecated
public class JLibrary extends BaseLibrary {
    private JLibrary() {
    }

    public static JLibrary getInst() {
        return JLibrary$Holder.access$100();
    }

    @Override // com.iflytek.sparkchain.core.BaseLibrary
    public void registerListener(AiResponseListener aiResponseListener) {
        AiHelper.getInst().registerListener(aiResponseListener);
    }

    public /* synthetic */ JLibrary(JLibrary$1 jLibrary$1) {
        this();
    }

    public void registerListener(CoreListener coreListener) {
        Auth.c().a(coreListener);
    }

    public void registerListener(CoreListener coreListener, AiResponseListener aiResponseListener) {
        registerListener(coreListener);
        registerListener(aiResponseListener);
    }

    public void registerListener(String str, AiListener aiListener) {
        AiHelper.getInst().registerListener(str, aiListener);
    }
}
