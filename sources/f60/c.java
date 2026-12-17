package f60;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f19007d = new b(new j(false, true, "    ", "type", true, a.f19003c), h60.e.f22138a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f19008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jm.c f19009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c7.c f19010c = new c7.c(23);

    public c(j jVar, jm.c cVar) {
        this.f19008a = jVar;
        this.f19009b = cVar;
    }

    public final Object a(a60.a deserializer, m element) {
        d60.c mVar;
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(this, "json");
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        String str = null;
        if (element instanceof y) {
            mVar = new g60.o(this, (y) element, str, 12);
        } else if (element instanceof e) {
            mVar = new g60.p(this, (e) element);
        } else {
            if (!(element instanceof s) && !Intrinsics.areEqual(element, v.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            mVar = new g60.m(this, (c0) element, null);
        }
        return mVar.f(deserializer);
    }

    public final Object b(a60.a deserializer, String string) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(string, "string");
        com.google.firebase.storage.d0 d0VarE = g60.k.e(this, string);
        Object objF = new g60.w(this, g60.a0.OBJ, d0VarE, deserializer.getDescriptor(), null).f(deserializer);
        if (d0VarE.k() == 10) {
            return objF;
        }
        com.google.firebase.storage.d0.t(d0VarE, "Expected EOF after parsing, but had " + ((String) d0VarE.f9687g).charAt(d0VarE.f9683c - 1) + " instead", 0, null, 6);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final m c(a60.a serializer, Object obj) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(this, "json");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        new g60.n(this, new c60.g(objectRef, 7), 1).d(serializer, obj);
        T t10 = objectRef.element;
        if (t10 != 0) {
            return (m) t10;
        }
        Intrinsics.throwUninitializedPropertyAccessException("result");
        return null;
    }

    public final String d(a60.a serializer, Object obj) {
        char[] cArr;
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        a8.a aVar = new a8.a((char) 0, 12);
        g60.d dVar = g60.d.f20305d;
        synchronized (dVar) {
            p40.h hVar = (p40.h) dVar.f877c;
            cArr = null;
            char[] cArr2 = (char[]) (hVar.isEmpty() ? null : hVar.removeLast());
            if (cArr2 != null) {
                dVar.f876b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        aVar.f195d = cArr;
        try {
            g60.k.k(this, aVar, serializer, obj);
            return aVar.toString();
        } finally {
            aVar.r();
        }
    }
}
