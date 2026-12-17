package l6;

import h6.z;
import kotlin.jvm.internal.Intrinsics;
import n50.e0;
import n50.x1;
import p6.p;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f27142a = 0;

    static {
        Intrinsics.checkNotNullExpressionValue(z.b("WorkConstraintsTracker"), "tagWithPrefix(...)");
    }

    public static final x1 a(b10.c cVar, p spec, n50.z dispatcher, g listener) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return e0.u(e0.b(dispatcher), null, null, new c5.b(cVar, spec, listener, null, 12), 3);
    }
}
