package m00;

import com.google.protobuf.e2;
import com.google.protobuf.w1;
import f00.z0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements z0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f28213d = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e2 f28214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w1 f28215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28216c;

    public b(w1 w1Var) {
        tc.b.k(w1Var, "defaultInstance cannot be null");
        this.f28215b = w1Var;
        this.f28214a = w1Var.getParserForType();
        this.f28216c = -1;
    }
}
