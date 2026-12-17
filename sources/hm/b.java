package hm;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import la.ca;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b extends FunctionReferenceImpl implements d50.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f22241b = new b(1, c.class, "sanitize", "sanitize(Ljava/lang/String;)Ljava/lang/String;", 1);

    @Override // d50.a
    public final Object invoke(Object obj) {
        String p10 = (String) obj;
        Intrinsics.checkNotNullParameter(p10, "p0");
        return ca.c(p10);
    }
}
