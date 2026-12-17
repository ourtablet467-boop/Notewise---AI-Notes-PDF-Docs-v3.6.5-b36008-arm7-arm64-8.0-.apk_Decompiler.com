package hm;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;
import p40.e;
import p40.s;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends e implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f22242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f22243c;

    public d() {
        s immutableList = s.f34277b;
        Intrinsics.checkNotNullParameter(immutableList, "immutableList");
        this.f22242b = immutableList;
        this.f22243c = immutableList;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // p40.e
    public final int a() {
        return this.f22243c.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i11, Object obj) {
        Object obj2 = this.f22243c;
        s sVar = this.f22242b;
        if (obj2 == sVar) {
            this.f22243c = new ArrayList(sVar);
        }
        Object obj3 = this.f22243c;
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type java.util.ArrayList<T of com.squareup.wire.internal.MutableOnWriteList>");
        ((ArrayList) obj3).add(i11, obj);
    }

    @Override // p40.e
    public final Object b(int i11) {
        Object obj = this.f22243c;
        s sVar = this.f22242b;
        if (obj == sVar) {
            this.f22243c = new ArrayList(sVar);
        }
        Object obj2 = this.f22243c;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.util.ArrayList<T of com.squareup.wire.internal.MutableOnWriteList>");
        return ((ArrayList) obj2).remove(i11);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        return this.f22243c.get(i11);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        Object obj2 = this.f22243c;
        s sVar = this.f22242b;
        if (obj2 == sVar) {
            this.f22243c = new ArrayList(sVar);
        }
        Object obj3 = this.f22243c;
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type java.util.ArrayList<T of com.squareup.wire.internal.MutableOnWriteList>");
        return ((ArrayList) obj3).set(i11, obj);
    }
}
