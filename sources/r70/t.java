package r70;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f37933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f37934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Method f37935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f37936d;

    public t(Class cls, Object obj, Method method, ArrayList arrayList) {
        this.f37933a = cls;
        this.f37934b = obj;
        this.f37935c = method;
        this.f37936d = Collections.unmodifiableList(arrayList);
    }

    public final String toString() {
        return String.format("%s.%s() %s", this.f37933a.getName(), this.f37935c.getName(), this.f37936d);
    }
}
