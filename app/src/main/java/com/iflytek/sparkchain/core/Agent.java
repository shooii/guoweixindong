package com.iflytek.sparkchain.core;

import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Agent {
    private static String TAG = "SparkChain";
    private static AtomicInteger runningCount;
    private AgentType agentType;
    private int id;
    private LLM llm;
    private Memory memory;
    private Tools tools;
    private Agent$b baseOutput = new Agent$b(this);
    private Agent$e result = new Agent$e(this);
    private Agent$d event = new Agent$d(this);
    private Agent$c error = new Agent$c(this);
    private Agent$f syncOutput = new Agent$f(this, null);
    private AtomicInteger runningStatus = new AtomicInteger(0);
    private AgentCallbacks agentCallbacks = null;
    private PluginCallbacks pluginCallbacks = null;
    private Object usrContext = null;

    static {
        try {
            System.loadLibrary("SparkChain");
            Log.v(TAG, "loadLibrary: success");
        } catch (Exception e) {
            Log.e(TAG, "loadLibrary:" + e.toString());
        }
        runningCount = new AtomicInteger(0);
    }

    public Agent(AgentType agentType, LLM llm, Tools tools) {
        this.agentType = agentType;
        this.llm = llm;
        this.tools = tools;
        String string = tools.toString();
        Log.v(TAG, "Plugin Info:" + string);
        Log.v(TAG, "Plugin Info  domain:" + this.llm.getParams().getDomain());
        this.id = agentInit(string, this.agentType.getValue(), this.llm.getParams().getDomain());
    }

    public static /* synthetic */ Agent$b access$100(Agent agent) {
        return agent.baseOutput;
    }

    public static /* synthetic */ Agent$c access$200(Agent agent) {
        return agent.error;
    }

    public static /* synthetic */ Agent$e access$300(Agent agent) {
        return agent.result;
    }

    public native int agentInit(String str, int i, String str2);

    public native String agentRun(String str);

    public native int agentUnInit();

    public int arun(String str, Object obj, Memory memory) {
        if (obj != null) {
            this.usrContext = obj;
        }
        if (memory != null) {
            this.memory = memory;
        }
        int initCode = SparkChain.getInst().getInitCode();
        if (initCode != 0) {
            Log.e(TAG, "SparkChain not init");
            return initCode;
        }
        if (this.runningStatus.get() != 0) {
            return 20107;
        }
        if (runningCount.get() >= 2) {
            return 20108;
        }
        this.runningStatus.set(2);
        runningCount.incrementAndGet();
        new Thread(new Agent$a(this, str)).start();
        return 0;
    }

    public void finalize() throws Throwable {
        super.finalize();
        agentUnInit();
    }

    public void onAgentError(int i, String str) {
        if (this.agentCallbacks != null && this.runningStatus.get() == 2) {
            Agent$c agent$c = new Agent$c(this);
            agent$c.a(i);
            agent$c.a(str);
            this.agentCallbacks.onAgentError(agent$c, this.usrContext);
        }
        this.runningStatus.set(0);
        runningCount.decrementAndGet();
    }

    public void onAgentEvent(int i, String str) {
        if (this.agentCallbacks != null && this.runningStatus.get() == 2) {
            Agent$d agent$d = new Agent$d(this);
            agent$d.a(i);
            agent$d.a(str);
            this.agentCallbacks.onAgentEvent(agent$d, this.usrContext);
        }
        if (i == 2) {
            this.runningStatus.set(0);
            runningCount.decrementAndGet();
        }
    }

    public void onAgentResult(String str, String str2) {
        if (this.agentCallbacks == null || this.runningStatus.get() != 2) {
            return;
        }
        Agent$e agent$e = new Agent$e(this);
        agent$e.a(str);
        agent$e.b(str2);
        this.agentCallbacks.onAgentResult(agent$e, this.usrContext);
    }

    public void onPluginOutput(String str, String str2, String str3) {
        if (this.pluginCallbacks == null || this.runningStatus.get() != 2) {
            return;
        }
        Agent$g agent$g = new Agent$g(this);
        agent$g.a(str);
        agent$g.b(str2);
        agent$g.c(str3);
        this.pluginCallbacks.onPluginOutput(agent$g, this.usrContext);
    }

    public String pluginRun(String str, String str2) {
        if (this.tools == null) {
            Log.e(TAG, "tools is null");
        }
        this.tools.getPlugin(str);
        Log.e(TAG, "plugin not found");
        return "plugin not found";
    }

    public void registerAgentCallbacks(AgentCallbacks agentCallbacks) {
        this.agentCallbacks = agentCallbacks;
    }

    public void registerPluginCallbacks(PluginCallbacks pluginCallbacks) {
        this.pluginCallbacks = pluginCallbacks;
    }

    public AgentSyncOutput run(String str, Memory memory) {
        String str2;
        Agent$c agent$c;
        int i;
        if (memory != null) {
            this.memory = memory;
        }
        this.result.a();
        this.event.a();
        this.error.a();
        int initCode = SparkChain.getInst().getInitCode();
        if (initCode != 0) {
            Log.e(TAG, "SparkChain not init");
            this.error.a(initCode);
            this.error.a("SparkChain not init");
        } else {
            if (this.runningStatus.get() != 0) {
                str2 = "llm inst is running";
                Log.e(TAG, "llm inst is running");
                agent$c = this.error;
                i = 20107;
            } else if (runningCount.get() >= 2) {
                str2 = "llm concurrent overflow";
                Log.e(TAG, "llm concurrent overflow");
                agent$c = this.error;
                i = 20108;
            } else {
                this.runningStatus.set(1);
                runningCount.incrementAndGet();
                String[] strArrSplit = agentRun(str).split(";");
                int i2 = Integer.parseInt(strArrSplit[0]);
                String str3 = strArrSplit[1];
                if (i2 != 0) {
                    this.error.a(i2);
                    this.error.a(str3);
                } else {
                    this.result.a(str);
                    this.result.b(str3);
                }
                this.runningStatus.set(0);
                runningCount.decrementAndGet();
            }
            agent$c.a(i);
            this.error.a(str2);
        }
        return this.syncOutput;
    }

    public int arun(String str, Memory memory) {
        return arun(str, null, memory);
    }

    public int arun(String str, Object obj) {
        return arun(str, obj, null);
    }

    public int arun(String str) {
        return arun(str, null, null);
    }

    public AgentSyncOutput run(String str) {
        return run(str, null);
    }
}
