package com.iflytek.sparkchain.core;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import com.iflytek.sparkchain.core.media.player.PcmPlayer$PcmPlayerListener;
import com.iflytek.sparkchain.core.media.record.IFlyAudioManager;
import com.iflytek.sparkchain.media.PcmPlayerHelper;
import com.iflytek.sparkchain.media.RecorderHelper;
import com.iflytek.sparkchain.media.RecorderHelper$Params;
import com.iflytek.sparkchain.media.record.PcmRecorder$Builder;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AiHelper extends BaseLibrary implements AiAbilityApi {
    private static final String AIKit_VERSION = "2.0";
    private static final int HANDLE_EMPTY = 8305;
    private static final String TAG = "AiHelper";
    protected static Handler handler;
    private final ChatListener chatListener;
    private int contextId;
    private AtomicBoolean isRecord;
    private final AiResponseListener listener;
    private final HashMap<String, AiListener> listeners;
    private AiResponseListener userListener;
    private ChatListener usrChatListener;
    private SparseArray usrContextMap;

    static {
        try {
            System.loadLibrary("SparkChain");
            System.loadLibrary("spark");
        } catch (Exception e) {
            Log.e(TAG, "loadLibrary:" + e.toString());
        }
        handler = new Handler(Looper.getMainLooper());
    }

    private AiHelper() {
        this.usrContextMap = new SparseArray();
        this.contextId = 0;
        this.isRecord = new AtomicBoolean(false);
        this.listeners = new HashMap<>();
        this.usrChatListener = null;
        this.chatListener = new AiHelper$3(this);
        this.userListener = null;
        this.listener = new AiHelper$4(this);
    }

    public static /* synthetic */ AtomicBoolean access$000(AiHelper aiHelper) {
        return aiHelper.isRecord;
    }

    public static /* synthetic */ SparseArray access$100(AiHelper aiHelper) {
        return aiHelper.usrContextMap;
    }

    public static /* synthetic */ ChatListener access$200(AiHelper aiHelper) {
        return aiHelper.usrChatListener;
    }

    public static /* synthetic */ HashMap access$300(AiHelper aiHelper) {
        return aiHelper.listeners;
    }

    public static /* synthetic */ AiResponseListener access$400(AiHelper aiHelper) {
        return aiHelper.userListener;
    }

    private int genUsrContextId(Object obj) {
        int i;
        if (obj == null) {
            return 0;
        }
        synchronized (AiHelper$Holder.access$500()) {
            i = this.contextId + 1;
            this.contextId = i;
            this.usrContextMap.put(i, obj);
        }
        return i;
    }

    public static AiHelper getInst() {
        return AiHelper$Holder.access$500();
    }

    public native int aiKitCodec(String str, String str2, int i, String str3, int i2);

    public native int aikitAsyncChat(Object obj, String str, int i, long j);

    public native int aikitEnd(int i, int i2);

    public native int aikitEndChat(int i, int i2);

    public native int aikitEngineInit(String str, long j);

    public native int aikitEngineInitNoParams(String str);

    public native int aikitEngineUnInit(String str);

    public native int aikitFreeAbility(String str);

    public native JniCallback$JniAuthTimer aikitGetAuthLeftTime(String str);

    public native int aikitLoadData(String str, long j);

    public native int aikitLoadDataSpeakable(String str, long j);

    public int aikitLoadDataSpeakable(String str, AiRequest aiRequest) {
        return aikitLoadDataSpeakable(str, aiRequest.getHandle());
    }

    public native int aikitOneShot(String str, long j, long j2, int i);

    public native int aikitOneShotAsync(String str, long j);

    public native JniCallback$JniOutput aikitOneShotSync(String str, long j, int i);

    public native int aikitPreProcess(String str, long j);

    public native int aikitRead(String str, int i);

    public native JniCallback$JniOutput aikitReadSync(String str, int i);

    public native int aikitSetBoolConfig(String str, boolean z);

    public native int aikitSetConfig(String str, String str2);

    public native int aikitSetDoubleConfig(String str, double d);

    public native int aikitSetIntConfig(String str, int i);

    public native int aikitSetLogInfo(int i, int i2, String str);

    public native int aikitSetLogLevel(int i);

    public native int aikitSetLogMode(int i);

    public native int aikitSetLogPath(String str);

    public native int aikitSetMemoryMode(String str, int i);

    public native int aikitSpecifyDataSet(String str, String str2, int[] iArr);

    public native int[] aikitStart(String str, long j, int i);

    public native int[] aikitStartChat(Object obj, int i, long j);

    public native int[] aikitStartNoParam(String str, int i);

    public native int aikitUnLoadData(String str, String str2, int i);

    public native int aikitWrite(long j, int i);

    public native int aikitWriteChat(String str, int i);

    public int asyncChat(ChatParam chatParam, String str, Object obj) {
        if (chatParam == null) {
            return -1;
        }
        return aikitAsyncChat(chatParam, str, genUsrContextId(obj), chatParam.getParamListHandle());
    }

    public int codeC(String str, String str2, CodeType codeType, AudioType audioType, int i) {
        return aiKitCodec(str, str2, codeType.getValue(), audioType.getValue(), i);
    }

    public native void delBuilder(long j);

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int end(AiHandle aiHandle) {
        if (this.isRecord.get()) {
            this.isRecord.set(false);
            RecorderHelper.getInst().stop();
            return 0;
        }
        if (aiHandle == null) {
            return HANDLE_EMPTY;
        }
        this.usrContextMap.remove(aiHandle.getI());
        return aikitEnd(aiHandle.getId(), aiHandle.getI());
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int engineInit(String str, AiRequest aiRequest) {
        return aikitEngineInit(str, aiRequest.getHandle());
    }

    @Deprecated
    public int engineInitNoParams(String str) {
        return engineInit(str);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int engineUnInit(String str) {
        return aikitEngineUnInit(str);
    }

    public int freeAbility(String str) {
        return aikitFreeAbility(str);
    }

    public JniCallback$JniAuthTimer getAuthLeftTime(String str) {
        return aikitGetAuthLeftTime(str);
    }

    public ChatListener getChatListener() {
        return this.chatListener;
    }

    public native int getContextId(int i);

    public String getDeviceID() {
        return Auth.c().b();
    }

    public Handler getHandler() {
        return handler;
    }

    public String getLibraryPath(String str) {
        return JniCallback.gp(str);
    }

    public AiResponseListener getListener() {
        return this.listener;
    }

    public Object getUsrContext(int i) {
        return this.usrContextMap.get(i);
    }

    public native void header(long j);

    @Deprecated
    public void initPlayer(Context context) {
        PcmPlayerHelper.getInst().initPlayer(context);
    }

    public native void inputClear(long j);

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int loadData(String str, AiRequest aiRequest) {
        return aikitLoadData(str, aiRequest.getHandle());
    }

    public native void newBoolean(long j, String str, boolean z);

    public native void newBuffer(long j, String str, byte[] bArr, int i, int i2, int i3);

    public native void newBuilder(long j, String str, long j2);

    public native void newCustom(long j, String str, byte[] bArr, int i, int i2, int i3);

    public native void newDesc(long j, String str, long j2);

    public native void newDirectBuffer(long j, String str, ByteBuffer byteBuffer, int i, int i2, int i3, int i4);

    public native void newDouble(long j, String str, double d);

    public native void newInteger(long j, String str, int i);

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int oneShot(String str, AiRequest aiRequest, AiRequest aiRequest2, Object obj) {
        return aikitOneShot(str, aiRequest.getHandle(), aiRequest2.getHandle(), genUsrContextId(obj));
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int oneShotAsync(String str, AiRequest aiRequest) {
        return aikitOneShotAsync(str, aiRequest.getHandle());
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public AiOutput oneShotSync(String str, AiRequest aiRequest, Object obj) {
        JniCallback$JniOutput jniCallback$JniOutputAikitOneShotSync = aikitOneShotSync(str, aiRequest.getHandle(), genUsrContextId(obj));
        if (jniCallback$JniOutputAikitOneShotSync == null) {
            return null;
        }
        AiOutput aiOutput = new AiOutput();
        int i = jniCallback$JniOutputAikitOneShotSync.code;
        aiOutput.code = i;
        if (i == 0) {
            aiOutput.data = jniCallback$JniOutputAikitOneShotSync.formatData();
        }
        return aiOutput;
    }

    public native void paramClear(long j);

    @Deprecated
    public void pausePlay() {
        PcmPlayerHelper.getInst().pause();
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int preProcess(String str, AiRequest aiRequest) {
        return aikitPreProcess(str, aiRequest.getHandle());
    }

    @Deprecated
    public void rePercent(int i) {
        PcmPlayerHelper.getInst().resetPercent(i);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int read(String str, AiHandle aiHandle) {
        return aiHandle == null ? HANDLE_EMPTY : aikitRead(str, aiHandle.getId());
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public AiOutput readSync(String str, AiHandle aiHandle) {
        AiOutput aiOutput = new AiOutput();
        if (aiHandle == null) {
            aiOutput.code = HANDLE_EMPTY;
            return aiOutput;
        }
        JniCallback$JniOutput jniCallback$JniOutputAikitReadSync = aikitReadSync(str, aiHandle.getId());
        if (jniCallback$JniOutputAikitReadSync.code == 0) {
            aiOutput.data = jniCallback$JniOutputAikitReadSync.formatData();
        }
        return aiOutput;
    }

    public AiHandle record(String str, AiHandle aiHandle, RecorderHelper$Params recorderHelper$Params, String str2, Object obj) {
        this.isRecord.set(true);
        RecorderHelper.getInst().init(recorderHelper$Params, new AiHelper$2(this, str2, aiHandle, recorderHelper$Params, str));
        return aiHandle;
    }

    public void registerChatListener(ChatListener chatListener) {
        this.usrChatListener = chatListener;
    }

    public void registerListener(AuthListener authListener) {
        Auth.c().a(authListener);
    }

    @Deprecated
    public void resetBuffer(int i) {
        PcmPlayerHelper.getInst().resetBuffer(i);
    }

    @Deprecated
    public void resumePlay() {
        PcmPlayerHelper.getInst().resume();
    }

    public native void service(long j, String str);

    public native void serviceParam(long j, String str, long j2);

    public int setAbilityUrl(String str, String str2) {
        try {
            return setConfig("AseUrl", new AiUrl$Builder().url(str2).build().toJson(str));
        } catch (Exception e) {
            Log.e(TAG, e.toString());
            return 0;
        }
    }

    public int setConfig(String str, double d) {
        return aikitSetDoubleConfig(str, d);
    }

    public int setLogInfo(LogLvl logLvl, int i, String str) {
        return aikitSetLogInfo(logLvl.getValue(), i, str);
    }

    public int setLogLevel(LogLvl logLvl) {
        return aikitSetLogLevel(logLvl.getValue());
    }

    public int setLogMode(int i) {
        return aikitSetLogMode(i);
    }

    public int setLogPath(String str) {
        return aikitSetLogPath(str);
    }

    public int setMemoryMode(String str, int i) {
        return aikitSetMemoryMode(str, i);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int specifyDataSet(String str, String str2, int[] iArr) {
        return aikitSpecifyDataSet(str, str2, iArr);
    }

    public AIChatHandle start(ChatParam chatParam, Object obj) {
        if (chatParam == null) {
            return null;
        }
        long paramListHandle = chatParam.getParamListHandle();
        int iGenUsrContextId = genUsrContextId(obj);
        int[] iArrAikitStartChat = aikitStartChat(chatParam, iGenUsrContextId, paramListHandle);
        if (iArrAikitStartChat[0] != 0) {
            return null;
        }
        AIChatHandle aIChatHandle = new AIChatHandle(obj, "AIKit-Spark", iArrAikitStartChat[1]);
        aIChatHandle.setUsrContextIndex(iGenUsrContextId);
        return aIChatHandle;
    }

    @Deprecated
    public int startPlay(PcmPlayer$PcmPlayerListener pcmPlayer$PcmPlayerListener) {
        return PcmPlayerHelper.getInst().startPlay(pcmPlayer$PcmPlayerListener);
    }

    @Deprecated
    public void stopPlay() {
        PcmPlayerHelper.getInst().stop();
    }

    public void stopRecord() {
        if (this.isRecord.get()) {
            this.isRecord.set(false);
            RecorderHelper.getInst().stop();
        }
    }

    public native void ttsDestroy(int i);

    public void ttsObjDestroy(int i) {
        handler.postDelayed(new AiHelper$5(this, i), 1000L);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int unLoadData(String str, String str2, int i) {
        return aikitUnLoadData(str, str2, i);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int write(AiRequest aiRequest, AiHandle aiHandle) {
        return aiHandle == null ? HANDLE_EMPTY : aikitWrite(aiRequest.getHandle(), aiHandle.getId());
    }

    @Deprecated
    public void writeDateToPlayer(ArrayList<byte[]> arrayList, int i, int i2) {
        PcmPlayerHelper.getInst().write(arrayList, i, i2);
    }

    public int setConfig(String str, int i) {
        return aikitSetIntConfig(str, i);
    }

    public int setConfig(String str, String str2) {
        return aikitSetConfig(str, str2);
    }

    public int setConfig(String str, boolean z) {
        return aikitSetBoolConfig(str, z);
    }

    @Override // com.iflytek.sparkchain.core.BaseLibrary
    public void registerListener(AiResponseListener aiResponseListener) {
        Objects.toString(aiResponseListener);
        this.userListener = aiResponseListener;
    }

    public void registerListener(AuthListener authListener, AiResponseListener aiResponseListener) {
        registerListener(authListener);
        registerListener(aiResponseListener);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int engineInit(String str) {
        return aikitEngineInitNoParams(str);
    }

    public void registerListener(String str, AiListener aiListener) {
        this.listeners.put(str, aiListener);
    }

    public int write(AIChatHandle aIChatHandle, String str) {
        return aIChatHandle == null ? HANDLE_EMPTY : aikitWriteChat(str, aIChatHandle.getHandleId());
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int oneShot(String str, AiRequest aiRequest, Object obj) {
        return aikitOneShot(str, aiRequest.getHandle(), aiRequest.getHandle(), genUsrContextId(obj));
    }

    public AiHandle record(String str, AiHandle aiHandle, PcmRecorder$Builder pcmRecorder$Builder, AiRequest$Builder aiRequest$Builder, String str2, Object obj) {
        this.isRecord.set(true);
        IFlyAudioManager.getInst().initPcmRecorder(pcmRecorder$Builder, new AiHelper$1(this, aiRequest$Builder, str2, aiHandle, pcmRecorder$Builder));
        return aiHandle;
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    @Deprecated
    public AiHandle record(String str, AiHandle aiHandle, PcmRecorder$Builder pcmRecorder$Builder, String str2, Object obj) {
        return record(str, aiHandle, RecorderHelper.genFrom(pcmRecorder$Builder), str2, obj);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public AiHandle start(String str, AiRequest aiRequest, Object obj) {
        int iGenUsrContextId = genUsrContextId(obj);
        int[] iArrAikitStart = aikitStart(str, aiRequest == null ? -1L : aiRequest.getHandle(), iGenUsrContextId);
        return new AiHandle(iArrAikitStart[0], iArrAikitStart[1], iGenUsrContextId);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public AiHandle start(String str, Object obj) {
        int iGenUsrContextId = genUsrContextId(obj);
        int[] iArrAikitStartNoParam = aikitStartNoParam(str, iGenUsrContextId);
        return new AiHandle(iArrAikitStartNoParam[0], iArrAikitStartNoParam[1], iGenUsrContextId);
    }

    public /* synthetic */ AiHelper(AiHelper$1 aiHelper$1) {
        this();
    }

    public int end(AIChatHandle aIChatHandle) {
        if (aIChatHandle == null) {
            return HANDLE_EMPTY;
        }
        this.usrContextMap.remove(aIChatHandle.getUsrContextIndex());
        return aikitEndChat(aIChatHandle.getHandleId(), aIChatHandle.getUsrContextIndex());
    }
}
