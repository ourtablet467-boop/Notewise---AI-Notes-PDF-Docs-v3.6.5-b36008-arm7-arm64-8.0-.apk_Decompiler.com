package yf;

import cg.j;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f implements ResponseHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ResponseHandler f46349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f46350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wf.e f46351c;

    public f(ResponseHandler responseHandler, j jVar, wf.e eVar) {
        this.f46349a = responseHandler;
        this.f46350b = jVar;
        this.f46351c = eVar;
    }

    @Override // org.apache.http.client.ResponseHandler
    public final Object handleResponse(HttpResponse httpResponse) {
        this.f46351c.i(this.f46350b.b());
        this.f46351c.d(httpResponse.getStatusLine().getStatusCode());
        Long lA = g.a(httpResponse);
        if (lA != null) {
            this.f46351c.h(lA.longValue());
        }
        String strB = g.b(httpResponse);
        if (strB != null) {
            this.f46351c.g(strB);
        }
        this.f46351c.b();
        return this.f46349a.handleResponse(httpResponse);
    }
}
