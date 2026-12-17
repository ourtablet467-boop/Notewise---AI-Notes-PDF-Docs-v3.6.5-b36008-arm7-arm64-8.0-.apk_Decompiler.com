package r70;

import okhttp3.MediaType;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 extends ResponseBody {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MediaType f37810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f37811f;

    public a0(MediaType mediaType, long j11) {
        this.f37810e = mediaType;
        this.f37811f = j11;
    }

    @Override // okhttp3.ResponseBody
    public final long t() {
        return this.f37811f;
    }

    @Override // okhttp3.ResponseBody
    public final MediaType u() {
        return this.f37810e;
    }

    @Override // okhttp3.ResponseBody
    public final l60.j w() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }
}
