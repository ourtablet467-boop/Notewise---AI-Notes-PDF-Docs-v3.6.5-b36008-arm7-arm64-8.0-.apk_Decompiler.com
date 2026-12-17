package yf;

import cg.j;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final vf.a f46343f = vf.a.d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HttpURLConnection f46344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wf.e f46345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f46346c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f46347d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f46348e;

    public e(HttpURLConnection httpURLConnection, j jVar, wf.e eVar) {
        this.f46344a = httpURLConnection;
        this.f46345b = eVar;
        this.f46348e = jVar;
        eVar.j(httpURLConnection.getURL().toString());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a() {
        long j11 = this.f46346c;
        wf.e eVar = this.f46345b;
        j jVar = this.f46348e;
        if (j11 == -1) {
            jVar.d();
            long j12 = jVar.f4276b;
            this.f46346c = j12;
            eVar.f(j12);
        }
        try {
            this.f46344a.connect();
        } catch (IOException e10) {
            xt.c.i(jVar, eVar, eVar);
            throw e10;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Object b() throws IOException {
        j jVar = this.f46348e;
        i();
        HttpURLConnection httpURLConnection = this.f46344a;
        int responseCode = httpURLConnection.getResponseCode();
        wf.e eVar = this.f46345b;
        eVar.d(responseCode);
        try {
            Object content = httpURLConnection.getContent();
            if (content instanceof InputStream) {
                eVar.g(httpURLConnection.getContentType());
                return new a((InputStream) content, eVar, jVar);
            }
            eVar.g(httpURLConnection.getContentType());
            eVar.h(httpURLConnection.getContentLength());
            eVar.i(jVar.b());
            eVar.b();
            return content;
        } catch (IOException e10) {
            xt.c.i(jVar, eVar, eVar);
            throw e10;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Object c(Class[] clsArr) throws IOException {
        j jVar = this.f46348e;
        i();
        HttpURLConnection httpURLConnection = this.f46344a;
        int responseCode = httpURLConnection.getResponseCode();
        wf.e eVar = this.f46345b;
        eVar.d(responseCode);
        try {
            Object content = httpURLConnection.getContent(clsArr);
            if (content instanceof InputStream) {
                eVar.g(httpURLConnection.getContentType());
                return new a((InputStream) content, eVar, jVar);
            }
            eVar.g(httpURLConnection.getContentType());
            eVar.h(httpURLConnection.getContentLength());
            eVar.i(jVar.b());
            eVar.b();
            return content;
        } catch (IOException e10) {
            xt.c.i(jVar, eVar, eVar);
            throw e10;
        }
    }

    public final InputStream d() {
        HttpURLConnection httpURLConnection = this.f46344a;
        wf.e eVar = this.f46345b;
        i();
        try {
            eVar.d(httpURLConnection.getResponseCode());
        } catch (IOException unused) {
            f46343f.a();
        }
        InputStream errorStream = httpURLConnection.getErrorStream();
        return errorStream != null ? new a(errorStream, eVar, this.f46348e) : errorStream;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final InputStream e() throws IOException {
        j jVar = this.f46348e;
        i();
        HttpURLConnection httpURLConnection = this.f46344a;
        int responseCode = httpURLConnection.getResponseCode();
        wf.e eVar = this.f46345b;
        eVar.d(responseCode);
        eVar.g(httpURLConnection.getContentType());
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            return inputStream != null ? new a(inputStream, eVar, jVar) : inputStream;
        } catch (IOException e10) {
            xt.c.i(jVar, eVar, eVar);
            throw e10;
        }
    }

    public final boolean equals(Object obj) {
        return this.f46344a.equals(obj);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final OutputStream f() throws IOException {
        j jVar = this.f46348e;
        wf.e eVar = this.f46345b;
        try {
            OutputStream outputStream = this.f46344a.getOutputStream();
            return outputStream != null ? new b(outputStream, eVar, jVar) : outputStream;
        } catch (IOException e10) {
            xt.c.i(jVar, eVar, eVar);
            throw e10;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final int g() throws IOException {
        i();
        long j11 = this.f46347d;
        j jVar = this.f46348e;
        wf.e eVar = this.f46345b;
        if (j11 == -1) {
            long jB = jVar.b();
            this.f46347d = jB;
            eVar.f44264e.z(jB);
        }
        try {
            int responseCode = this.f46344a.getResponseCode();
            eVar.d(responseCode);
            return responseCode;
        } catch (IOException e10) {
            xt.c.i(jVar, eVar, eVar);
            throw e10;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String h() throws IOException {
        HttpURLConnection httpURLConnection = this.f46344a;
        i();
        long j11 = this.f46347d;
        j jVar = this.f46348e;
        wf.e eVar = this.f46345b;
        if (j11 == -1) {
            long jB = jVar.b();
            this.f46347d = jB;
            eVar.f44264e.z(jB);
        }
        try {
            String responseMessage = httpURLConnection.getResponseMessage();
            eVar.d(httpURLConnection.getResponseCode());
            return responseMessage;
        } catch (IOException e10) {
            xt.c.i(jVar, eVar, eVar);
            throw e10;
        }
    }

    public final int hashCode() {
        return this.f46344a.hashCode();
    }

    public final void i() {
        long j11 = this.f46346c;
        wf.e eVar = this.f46345b;
        if (j11 == -1) {
            j jVar = this.f46348e;
            jVar.d();
            long j12 = jVar.f4276b;
            this.f46346c = j12;
            eVar.f(j12);
        }
        HttpURLConnection httpURLConnection = this.f46344a;
        String requestMethod = httpURLConnection.getRequestMethod();
        if (requestMethod != null) {
            eVar.c(requestMethod);
        } else if (httpURLConnection.getDoOutput()) {
            eVar.c("POST");
        } else {
            eVar.c("GET");
        }
    }

    public final String toString() {
        return this.f46344a.toString();
    }
}
