package cn.jiguang.net;

import android.content.Context;
import android.os.AsyncTask;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class HttpUtils$a extends AsyncTask<HttpRequest, Void, HttpResponse> {
    private HttpUtils$HttpListener a;
    private Context b;

    public HttpUtils$a(Context context, HttpUtils$HttpListener httpUtils$HttpListener) {
        this.a = httpUtils$HttpListener;
        this.b = context;
    }

    public HttpResponse a(HttpRequest... httpRequestArr) {
        if (httpRequestArr == null || httpRequestArr.length == 0) {
            return null;
        }
        return HttpUtils.httpGet(this.b, httpRequestArr[0]);
    }

    @Override // android.os.AsyncTask
    public /* synthetic */ HttpResponse doInBackground(HttpRequest[] httpRequestArr) {
        return a(httpRequestArr);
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
