package r70;

import com.huawei.hms.network.embedded.i7;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.internal._HeadersCommonKt;
import okhttp3.internal.url._UrlKt;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class p0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final char[] f37877l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f37878m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HttpUrl f37880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f37881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HttpUrl.Builder f37882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Request.Builder f37883e = new Request.Builder();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Headers.Builder f37884f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MediaType f37885g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f37886h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MultipartBody.Builder f37887i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final FormBody.Builder f37888j;
    public RequestBody k;

    public p0(String str, HttpUrl httpUrl, String str2, Headers headers, MediaType mediaType, boolean z5, boolean z11, boolean z12) {
        this.f37879a = str;
        this.f37880b = httpUrl;
        this.f37881c = str2;
        this.f37885g = mediaType;
        this.f37886h = z5;
        if (headers != null) {
            this.f37884f = headers.d();
        } else {
            this.f37884f = new Headers.Builder();
        }
        if (z11) {
            this.f37888j = new FormBody.Builder();
            return;
        }
        if (z12) {
            MultipartBody.Builder builder = new MultipartBody.Builder();
            this.f37887i = builder;
            MediaType type = MultipartBody.f32711g;
            Intrinsics.checkNotNullParameter(type, "type");
            if (Intrinsics.areEqual(type.f32708b, "multipart")) {
                builder.f32720b = type;
            } else {
                throw new IllegalArgumentException(("multipart != " + type).toString());
            }
        }
    }

    public final void a(String name, String value, boolean z5) {
        FormBody.Builder builder = this.f37888j;
        if (z5) {
            builder.getClass();
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            builder.f32675a.add(_UrlKt.b(name, 0, 0, " !\"#$&'()+,/:;<=>?@[\\]^`{|}~", true, false, true, false, 83));
            builder.f32676b.add(_UrlKt.b(value, 0, 0, " !\"#$&'()+,/:;<=>?@[\\]^`{|}~", true, false, true, false, 83));
            return;
        }
        builder.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        builder.f32675a.add(_UrlKt.b(name, 0, 0, " !\"#$&'()+,/:;<=>?@[\\]^`{|}~", false, false, false, false, 91));
        builder.f32676b.add(_UrlKt.b(value, 0, 0, " !\"#$&'()+,/:;<=>?@[\\]^`{|}~", false, false, false, false, 91));
    }

    public final void b(String name, String value, boolean z5) {
        if ("Content-Type".equalsIgnoreCase(name)) {
            try {
                MediaType.f32704d.getClass();
                this.f37885g = MediaType.Companion.a(value);
                return;
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException(df.f.k("Malformed content type: ", value), e10);
            }
        }
        Headers.Builder builder = this.f37884f;
        if (!z5) {
            builder.a(name, value);
            return;
        }
        builder.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        _HeadersCommonKt.b(name);
        builder.b(name, value);
    }

    public final void c(Headers headers, RequestBody body) {
        MultipartBody.Builder builder = this.f37887i;
        builder.getClass();
        Intrinsics.checkNotNullParameter(body, "body");
        MultipartBody.Part.f32722c.getClass();
        Intrinsics.checkNotNullParameter(body, "body");
        if (headers.a("Content-Type") != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Type");
        }
        if (headers.a("Content-Length") != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }
        MultipartBody.Part part = new MultipartBody.Part(headers, body);
        Intrinsics.checkNotNullParameter(part, "part");
        builder.f32721c.add(part);
    }

    public final void d(String name, String str, boolean z5) {
        String str2 = this.f37881c;
        if (str2 != null) {
            HttpUrl httpUrl = this.f37880b;
            HttpUrl.Builder builderG = httpUrl.g(str2);
            this.f37882d = builderG;
            if (builderG == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + httpUrl + ", Relative: " + this.f37881c);
            }
            this.f37881c = null;
        }
        if (z5) {
            HttpUrl.Builder builder = this.f37882d;
            builder.getClass();
            Intrinsics.checkNotNullParameter(name, "encodedName");
            if (builder.f32702g == null) {
                builder.f32702g = new ArrayList();
            }
            ArrayList arrayList = builder.f32702g;
            Intrinsics.checkNotNull(arrayList);
            arrayList.add(_UrlKt.a(name, 0, 0, 83, i7.f12446p));
            ArrayList arrayList2 = builder.f32702g;
            Intrinsics.checkNotNull(arrayList2);
            arrayList2.add(str != null ? _UrlKt.a(str, 0, 0, 83, i7.f12446p) : null);
            return;
        }
        HttpUrl.Builder builder2 = this.f37882d;
        builder2.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        if (builder2.f32702g == null) {
            builder2.f32702g = new ArrayList();
        }
        ArrayList arrayList3 = builder2.f32702g;
        Intrinsics.checkNotNull(arrayList3);
        arrayList3.add(_UrlKt.a(name, 0, 0, 91, i7.f12447q));
        ArrayList arrayList4 = builder2.f32702g;
        Intrinsics.checkNotNull(arrayList4);
        arrayList4.add(str != null ? _UrlKt.a(str, 0, 0, 91, i7.f12447q) : null);
    }
}
