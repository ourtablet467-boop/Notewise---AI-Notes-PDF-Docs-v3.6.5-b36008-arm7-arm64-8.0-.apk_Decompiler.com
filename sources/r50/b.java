package r50;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import oa.w0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t40.c[] f37718a = new t40.c[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g60.v f37719b = new g60.v("NULL", 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g60.v f37720c = new g60.v("UNINITIALIZED", 4);

    public static final Object a(t40.i iVar, Object obj, Object obj2, d50.b bVar, t40.c frame) {
        Object objK = s50.f.k(iVar, obj2);
        try {
            x xVar = new x(frame, iVar);
            Object objC = bVar == null ? w0.c(bVar, obj, xVar) : ((d50.b) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bVar, 2)).invoke(obj, xVar);
            s50.f.f(iVar, objK);
            if (objC == u40.a.f40975b) {
                Intrinsics.checkNotNullParameter(frame, "frame");
            }
            return objC;
        } catch (Throwable th2) {
            s50.f.f(iVar, objK);
            throw th2;
        }
    }
}
