package f00;

import com.huawei.hms.network.embedded.c4;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicLong f18762d = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18765c;

    public e0(String str, String str2, long j11) {
        tc.b.k(str, "typeName");
        tc.b.f(!str.isEmpty(), "empty type");
        this.f18763a = str;
        this.f18764b = str2;
        this.f18765c = j11;
    }

    public static e0 a(Class cls, String str) {
        String simpleName = cls.getSimpleName();
        if (simpleName.isEmpty()) {
            simpleName = cls.getName().substring(cls.getPackage().getName().length() + 1);
        }
        return new e0(simpleName, str, f18762d.incrementAndGet());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f18763a + "<" + this.f18765c + ">");
        String str = this.f18764b;
        if (str != null) {
            sb2.append(": (");
            sb2.append(str);
            sb2.append(c4.f11940l);
        }
        return sb2.toString();
    }
}
