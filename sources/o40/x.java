package o40;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class x implements e, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Function0 f31518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f31519c;

    @Override // o40.e
    public final Object getValue() {
        if (this.f31519c == t.f31513a) {
            Function0 function0 = this.f31518b;
            Intrinsics.checkNotNull(function0);
            this.f31519c = function0.invoke();
            this.f31518b = null;
        }
        return this.f31519c;
    }

    public final String toString() {
        return this.f31519c != t.f31513a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
