package yg;

import com.google.android.gms.common.api.internal.u0;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l extends PhantomReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f46382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u0 f46383b;

    public /* synthetic */ l(a aVar, ReferenceQueue referenceQueue, Set set, u0 u0Var) {
        super(aVar, referenceQueue);
        this.f46382a = set;
        this.f46383b = u0Var;
    }
}
