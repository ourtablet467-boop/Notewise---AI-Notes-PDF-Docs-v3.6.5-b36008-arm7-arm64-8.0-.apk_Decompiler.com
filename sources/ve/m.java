package ve;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f43198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f43199d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f43200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j3.q f43201b;

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        f43198c = timeUnit.toMillis(1L);
        f43199d = timeUnit.toMillis(5L);
    }

    public m(j6.d dVar, j3.q qVar) {
        this.f43200a = dVar;
        this.f43201b = qVar;
    }
}
