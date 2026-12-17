package o40;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements e, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Function0 f31498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Object f31499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f31500d;

    public l(Function0 initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.f31498b = initializer;
        this.f31499c = t.f31513a;
        this.f31500d = this;
    }

    public final boolean a() {
        return this.f31499c != t.f31513a;
    }

    @Override // o40.e
    public final Object getValue() {
        Object objInvoke;
        Object obj = this.f31499c;
        t tVar = t.f31513a;
        if (obj != tVar) {
            return obj;
        }
        synchronized (this.f31500d) {
            objInvoke = this.f31499c;
            if (objInvoke == tVar) {
                Function0 function0 = this.f31498b;
                Intrinsics.checkNotNull(function0);
                objInvoke = function0.invoke();
                this.f31499c = objInvoke;
                this.f31498b = null;
            }
        }
        return objInvoke;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
