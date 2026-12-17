package e70;

import java.lang.reflect.Method;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import ko.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements c70.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile c70.a f17937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Boolean f17938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Method f17939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e0 f17940f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Queue f17941g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f17942h;

    public b(String str, LinkedBlockingQueue linkedBlockingQueue, boolean z5) {
        this.f17936b = str;
        this.f17941g = linkedBlockingQueue;
        this.f17942h = z5;
    }

    public final c70.a a() {
        if (this.f17937c != null) {
            return this.f17937c;
        }
        if (this.f17942h) {
            return a.f17935b;
        }
        if (this.f17940f == null) {
            Queue queue = this.f17941g;
            e0 e0Var = new e0();
            e0Var.f26561c = this;
            e0Var.f26560b = this.f17936b;
            e0Var.f26562d = queue;
            this.f17940f = e0Var;
        }
        return this.f17940f;
    }

    public final boolean b() {
        Boolean bool = this.f17938d;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.f17939e = this.f17937c.getClass().getMethod("log", d70.a.class);
            this.f17938d = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.f17938d = Boolean.FALSE;
        }
        return this.f17938d.booleanValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && b.class == obj.getClass() && this.f17936b.equals(((b) obj).f17936b);
    }

    @Override // c70.a
    public final void f(Object obj, String str) {
        a().f(obj, str);
    }

    @Override // c70.a
    public final void g(String str, Object... objArr) {
        a().g(str, objArr);
    }

    @Override // c70.a
    public final String getName() {
        return this.f17936b;
    }

    public final int hashCode() {
        return this.f17936b.hashCode();
    }

    @Override // c70.a
    public final void warn(String str) {
        a().warn(str);
    }
}
