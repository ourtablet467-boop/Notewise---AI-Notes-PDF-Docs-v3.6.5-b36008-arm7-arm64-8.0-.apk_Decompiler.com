package df;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f16930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f16931b;

    public k(l functionsFactory) {
        Intrinsics.checkNotNullParameter(functionsFactory, "functionsFactory");
        this.f16930a = functionsFactory;
        this.f16931b = new HashMap();
    }
}
