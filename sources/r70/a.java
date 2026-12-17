package r70;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class a implements l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f37803c = new a(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f37804d = new a(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f37805e = new a(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f37806f = new a(3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f37807g = new a(4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f37808h = new a(5);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f37809b;

    public /* synthetic */ a(int i11) {
        this.f37809b = i11;
    }

    @Override // r70.l
    public Object a(Object obj) {
        switch (this.f37809b) {
            case 0:
                return obj.toString();
            case 1:
                ResponseBody responseBody = (ResponseBody) obj;
                try {
                    return c1.d(responseBody);
                } finally {
                    responseBody.close();
                }
            case 2:
                return (RequestBody) obj;
            case 3:
                return (ResponseBody) obj;
            case 4:
                ((ResponseBody) obj).close();
                return o40.w.f31517a;
            default:
                ((ResponseBody) obj).close();
                return null;
        }
    }

    public List b(Executor executor) {
        return Collections.singletonList(new o(executor));
    }

    public List c() {
        return Collections.EMPTY_LIST;
    }

    public String d(Method method, int i11) {
        return "parameter #" + (i11 + 1);
    }

    public Object e(Method method, Class cls, Object obj, Object[] objArr) {
        throw new AssertionError();
    }

    public boolean f(Method method) {
        return false;
    }
}
