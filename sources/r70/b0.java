package r70;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.huawei.hms.support.api.push.emHT.IXayQIX;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal._UtilJvmKt;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r0 f37816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f37817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object[] f37818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Call.Factory f37819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l f37820f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f37821g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Call f37822h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Throwable f37823i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f37824j;

    public b0(r0 r0Var, Object obj, Object[] objArr, Call.Factory factory, l lVar) {
        this.f37816b = r0Var;
        this.f37817c = obj;
        this.f37818d = objArr;
        this.f37819e = factory;
        this.f37820f = lVar;
    }

    @Override // r70.d
    public final void b(g gVar) {
        Call call;
        Throwable th2;
        synchronized (this) {
            try {
                if (this.f37824j) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f37824j = true;
                call = this.f37822h;
                th2 = this.f37823i;
                if (call == null && th2 == null) {
                    try {
                        Call callA = a();
                        this.f37822h = callA;
                        call = callA;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c1.s(th2);
                        this.f37823i = th2;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (th2 != null) {
            gVar.o(this, th2);
            return;
        }
        if (this.f37821g) {
            call.cancel();
        }
        FirebasePerfOkHttpClient.enqueue(call, new p00.e(this, gVar, false, 5));
    }

    public final Call c() throws IOException {
        Call call = this.f37822h;
        if (call != null) {
            return call;
        }
        Throwable th2 = this.f37823i;
        if (th2 != null) {
            if (th2 instanceof IOException) {
                throw ((IOException) th2);
            }
            if (th2 instanceof RuntimeException) {
                throw ((RuntimeException) th2);
            }
            throw ((Error) th2);
        }
        try {
            Call callA = a();
            this.f37822h = callA;
            return callA;
        } catch (IOException | Error | RuntimeException e10) {
            c1.s(e10);
            this.f37823i = e10;
            throw e10;
        }
    }

    @Override // r70.d
    public final void cancel() {
        Call call;
        this.f37821g = true;
        synchronized (this) {
            call = this.f37822h;
        }
        if (call != null) {
            call.cancel();
        }
    }

    public final Object clone() {
        return new b0(this.f37816b, this.f37817c, this.f37818d, this.f37819e, this.f37820f);
    }

    public final s0 d(Response response) throws IOException {
        ResponseBody responseBody = response.f32807h;
        Response.Builder builderS = response.s();
        a0 body = new a0(responseBody.u(), responseBody.t());
        Intrinsics.checkNotNullParameter(body, "body");
        builderS.f32822g = body;
        Response responseA = builderS.a();
        boolean z5 = responseA.f32815q;
        int i11 = responseA.f32804e;
        if (i11 < 200 || i11 >= 300) {
            try {
                c1.d(responseBody);
                if (z5) {
                    throw new IllegalArgumentException("rawResponse should not be successful response");
                }
                s0 s0Var = new s0(responseA, null);
                responseBody.close();
                return s0Var;
            } catch (Throwable th2) {
                responseBody.close();
                throw th2;
            }
        }
        if (i11 == 204 || i11 == 205) {
            responseBody.close();
            if (z5) {
                return new s0(responseA, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        }
        z zVar = new z(responseBody);
        try {
            Object objA = this.f37820f.a(zVar);
            if (z5) {
                return new s0(responseA, objA);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        } catch (RuntimeException e10) {
            IOException iOException = zVar.f37962g;
            if (iOException == null) {
                throw e10;
            }
            throw iOException;
        }
    }

    @Override // r70.d
    public final boolean isCanceled() {
        boolean z5 = true;
        if (this.f37821g) {
            return true;
        }
        synchronized (this) {
            try {
                Call call = this.f37822h;
                if (call == null || !call.isCanceled()) {
                    z5 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z5;
    }

    @Override // r70.d
    public final synchronized Request request() {
        try {
        } catch (IOException e10) {
            throw new RuntimeException("Unable to create request.", e10);
        }
        return c().request();
    }

    public final Call a() {
        HttpUrl url;
        r0 r0Var = this.f37816b;
        c1[] c1VarArr = r0Var.k;
        Object[] objArr = this.f37818d;
        int length = objArr.length;
        if (length != c1VarArr.length) {
            throw new IllegalArgumentException(a2.b.g(c1VarArr.length, ")", a2.b.m(length, IXayQIX.RguyY, ") doesn't match expected count (")));
        }
        p0 p0Var = new p0(r0Var.f37920d, r0Var.f37919c, r0Var.f37921e, r0Var.f37922f, r0Var.f37923g, r0Var.f37924h, r0Var.f37925i, r0Var.f37926j);
        if (r0Var.f37927l) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i11 = 0; i11 < length; i11++) {
            arrayList.add(objArr[i11]);
            c1VarArr[i11].a(p0Var, objArr[i11]);
        }
        HttpUrl.Builder builder = p0Var.f37882d;
        if (builder != null) {
            url = builder.a();
        } else {
            String link = p0Var.f37881c;
            HttpUrl httpUrl = p0Var.f37880b;
            httpUrl.getClass();
            Intrinsics.checkNotNullParameter(link, "link");
            HttpUrl.Builder builderG = httpUrl.g(link);
            url = builderG != null ? builderG.a() : null;
            if (url == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + httpUrl + ", Relative: " + p0Var.f37881c);
            }
        }
        RequestBody o0Var = p0Var.k;
        if (o0Var == null) {
            FormBody.Builder builder2 = p0Var.f37888j;
            if (builder2 != null) {
                o0Var = new FormBody(builder2.f32675a, builder2.f32676b);
            } else {
                MultipartBody.Builder builder3 = p0Var.f37887i;
                if (builder3 != null) {
                    ArrayList arrayList2 = builder3.f32721c;
                    if (arrayList2.isEmpty()) {
                        throw new IllegalStateException("Multipart body must have at least one part.");
                    }
                    o0Var = new MultipartBody(builder3.f32719a, builder3.f32720b, _UtilJvmKt.k(arrayList2));
                } else if (p0Var.f37886h) {
                    byte[] content = new byte[0];
                    RequestBody.f32795a.getClass();
                    Intrinsics.checkNotNullParameter(content, "content");
                    Intrinsics.checkNotNullParameter(content, "content");
                    o0Var = RequestBody.Companion.a(0, null, content);
                }
            }
        }
        MediaType mediaType = p0Var.f37885g;
        Headers.Builder builder4 = p0Var.f37884f;
        if (mediaType != null) {
            if (o0Var != null) {
                o0Var = new o0(o0Var, mediaType);
            } else {
                builder4.a("Content-Type", mediaType.f32707a);
            }
        }
        Request.Builder builder5 = p0Var.f37883e;
        builder5.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        builder5.f32790a = url;
        Headers headers = builder4.c();
        Intrinsics.checkNotNullParameter(headers, "headers");
        builder5.f32792c = headers.d();
        builder5.b(p0Var.f37879a, o0Var);
        builder5.d(t.class, new t(r0Var.f37917a, this.f37817c, r0Var.f37918b, arrayList));
        return this.f37819e.a(new Request(builder5));
    }

    @Override // r70.d
    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final d mo280clone() {
        return new b0(this.f37816b, this.f37817c, this.f37818d, this.f37819e, this.f37820f);
    }
}
