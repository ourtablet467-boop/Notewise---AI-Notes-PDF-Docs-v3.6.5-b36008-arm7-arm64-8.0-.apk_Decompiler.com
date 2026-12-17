package w4;

import androidx.lifecycle.j0;
import g1.h1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements j0, FunctionAdapter {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1 f43854b;

    public i(h1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.f43854b = function;
    }

    @Override // androidx.lifecycle.j0
    public final /* synthetic */ void a(Object obj) throws Exception {
        this.f43854b.invoke(obj);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j0) || !(obj instanceof FunctionAdapter)) {
            return false;
        }
        return Intrinsics.areEqual(this.f43854b, ((FunctionAdapter) obj).getFunctionDelegate());
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final o40.c getFunctionDelegate() {
        return this.f43854b;
    }

    public final int hashCode() {
        return this.f43854b.hashCode();
    }
}
