package r70;

import okhttp3.MediaType;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class o0 extends RequestBody {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RequestBody f37874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MediaType f37875c;

    public o0(RequestBody requestBody, MediaType mediaType) {
        this.f37874b = requestBody;
        this.f37875c = mediaType;
    }

    @Override // okhttp3.RequestBody
    public final long a() {
        return this.f37874b.a();
    }

    @Override // okhttp3.RequestBody
    public final MediaType b() {
        return this.f37875c;
    }

    @Override // okhttp3.RequestBody
    public final void d(l60.i iVar) {
        this.f37874b.d(iVar);
    }
}
