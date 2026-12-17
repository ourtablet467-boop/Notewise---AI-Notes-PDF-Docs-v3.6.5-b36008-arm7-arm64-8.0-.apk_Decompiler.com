package r70;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class z extends ResponseBody {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ResponseBody f37960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l60.e0 f37961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public IOException f37962g;

    public z(ResponseBody responseBody) {
        this.f37960e = responseBody;
        this.f37961f = l60.b.c(new y(this, responseBody.w()));
    }

    @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f37960e.close();
    }

    @Override // okhttp3.ResponseBody
    public final long t() {
        return this.f37960e.t();
    }

    @Override // okhttp3.ResponseBody
    public final MediaType u() {
        return this.f37960e.u();
    }

    @Override // okhttp3.ResponseBody
    public final l60.j w() {
        return this.f37961f;
    }
}
