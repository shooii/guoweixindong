package cn.jiguang.net;

import android.content.Context;
import android.os.AsyncTask;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class HttpUtils$b extends AsyncTask<String, Void, HttpResponse> {
    private HttpUtils$HttpListener a;
    private Context b;

    public HttpUtils$b(HttpUtils$HttpListener httpUtils$HttpListener, Context context) {
        this.a = httpUtils$HttpListener;
        this.b = context;
    }

    public HttpResponse a(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        return HttpUtils.httpGet(this.b, strArr[0]);
    }

    @Override // android.os.AsyncTask
    public /* synthetic */ HttpResponse doInBackground(String[] strArr) {
        return a(strArr);
    }

    @Override // android.os.AsyncTask
    public /* synthetic */ void onPostExecute(HttpResponse httpResponse) {
        a(httpResponse);
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        HttpUtils$HttpListener httpUtils$HttpListener = this.a;
        if (httpUtils$HttpListener != null) {
            httpUtils$HttpListener.a();
        }
    }

    public void a(HttpResponse httpResponse) {
        HttpUtils$HttpListener httpUtils$HttpListener = this.a;
        if (httpUtils$HttpListener != null) {
            httpUtils$HttpListener.a(httpResponse);
        }
    }
}
