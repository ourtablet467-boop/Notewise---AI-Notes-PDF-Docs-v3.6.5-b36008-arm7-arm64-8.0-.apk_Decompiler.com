package pg;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import bt.QGKR.VoPyuxrK;
import dc.f;
import dd.h;
import io.ably.lib.http.HttpConstants;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.SocketException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import ko.n;
import org.json.JSONException;
import org.json.JSONObject;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final Uri k = Uri.parse("https://firebasestorage.googleapis.com/v0");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final f f35440l = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Exception f35441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f35442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f35443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map f35444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f35446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35447g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InputStream f35448h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HttpURLConnection f35449i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f35450j = new HashMap();

    public b(n nVar, h hVar) {
        e0.g(hVar);
        this.f35442b = nVar;
        hVar.a();
        this.f35443c = hVar.f16864a;
        hVar.a();
        p("x-firebase-gmpid", hVar.f16866c.f16875b);
    }

    public final void a(HttpURLConnection httpURLConnection, String str, String str2) throws IOException {
        byte[] bArrE;
        int iF;
        OutputStream outputStream;
        e0.g(httpURLConnection);
        if (!TextUtils.isEmpty(str)) {
            httpURLConnection.setRequestProperty(HttpConstants.Headers.AUTHORIZATION, "Firebase " + str);
        }
        if (!TextUtils.isEmpty(str2)) {
            httpURLConnection.setRequestProperty("x-firebase-appcheck", str2);
        }
        httpURLConnection.setRequestProperty("X-Firebase-Storage-Version", "Android/22.0.1");
        for (Map.Entry entry : this.f35450j.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        JSONObject jSONObjectD = d();
        if (jSONObjectD != null) {
            bArrE = jSONObjectD.toString().getBytes("UTF-8");
            iF = bArrE.length;
        } else {
            bArrE = e();
            iF = f();
            if (iF == 0 && bArrE != null) {
                iF = bArrE.length;
            }
        }
        if (bArrE == null || bArrE.length <= 0) {
            httpURLConnection.setRequestProperty("Content-Length", "0");
        } else {
            if (jSONObjectD != null) {
                httpURLConnection.setRequestProperty("Content-Type", HttpConstants.ContentTypes.JSON);
            }
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestProperty("Content-Length", Integer.toString(iF));
        }
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        if (bArrE == null || bArrE.length <= 0 || (outputStream = httpURLConnection.getOutputStream()) == null) {
            return;
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream);
        try {
            bufferedOutputStream.write(bArrE, 0, iF);
        } finally {
            bufferedOutputStream.close();
        }
    }

    public final HttpURLConnection b() {
        Uri uriJ = j();
        Map mapG = g();
        if (mapG != null) {
            Uri.Builder builderBuildUpon = uriJ.buildUpon();
            for (Map.Entry entry : mapG.entrySet()) {
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            uriJ = builderBuildUpon.build();
        }
        URL url = new URL(uriJ.toString());
        f35440l.getClass();
        return (HttpURLConnection) url.openConnection();
    }

    public abstract String c();

    public JSONObject d() {
        return null;
    }

    public byte[] e() {
        return null;
    }

    public int f() {
        return 0;
    }

    public Map g() {
        return null;
    }

    public final JSONObject h() {
        if (TextUtils.isEmpty(this.f35446f)) {
            return new JSONObject();
        }
        try {
            return new JSONObject(this.f35446f);
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }

    public final String i(String str) {
        List list;
        Map map = this.f35444d;
        if (map == null || (list = (List) map.get(str)) == null || list.size() <= 0) {
            return null;
        }
        return (String) list.get(0);
    }

    public Uri j() {
        return (Uri) this.f35442b.f26607d;
    }

    public final boolean k() {
        int i11 = this.f35445e;
        return i11 >= 200 && i11 < 300;
    }

    public final void l(InputStream inputStream) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        if (inputStream != null) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        sb2.append(line);
                    }
                } catch (Throwable th2) {
                    bufferedReader.close();
                    throw th2;
                }
            }
            bufferedReader.close();
        }
        this.f35446f = sb2.toString();
        if (k()) {
            return;
        }
        this.f35441a = new IOException(this.f35446f);
    }

    public final void m(Context context, String str, String str2) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            this.f35441a = new SocketException("Network subsystem is unavailable");
            this.f35445e = -2;
            return;
        }
        o(str, str2);
        try {
            if (k()) {
                l(this.f35448h);
            } else {
                l(this.f35448h);
            }
        } catch (IOException e10) {
            Objects.toString(j());
            this.f35441a = e10;
            this.f35445e = -2;
        }
        n();
    }

    public final void n() {
        HttpURLConnection httpURLConnection = this.f35449i;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    public final void p(String str, String str2) {
        this.f35450j.put(str, str2);
    }

    public final void o(String str, String str2) {
        if (this.f35441a != null) {
            this.f35445e = -1;
            return;
        }
        String str3 = VoPyuxrK.YNCohL;
        if (Log.isLoggable(str3, 3)) {
            Objects.toString(j());
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f35443c.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            this.f35445e = -2;
            this.f35441a = new SocketException("Network subsystem is unavailable");
            return;
        }
        try {
            HttpURLConnection httpURLConnectionB = b();
            this.f35449i = httpURLConnectionB;
            httpURLConnectionB.setRequestMethod(c());
            a(this.f35449i, str, str2);
            HttpURLConnection httpURLConnection = this.f35449i;
            e0.g(httpURLConnection);
            this.f35445e = httpURLConnection.getResponseCode();
            this.f35444d = httpURLConnection.getHeaderFields();
            this.f35447g = httpURLConnection.getContentLength();
            if (k()) {
                this.f35448h = httpURLConnection.getInputStream();
            } else {
                this.f35448h = httpURLConnection.getErrorStream();
            }
            Log.isLoggable(str3, 3);
        } catch (IOException e10) {
            Objects.toString(j());
            this.f35441a = e10;
            this.f35445e = -2;
        }
    }
}
