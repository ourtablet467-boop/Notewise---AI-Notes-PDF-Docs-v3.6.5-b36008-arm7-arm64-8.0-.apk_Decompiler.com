package sd;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import na.hh;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f39244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f39245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f39246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f39247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f39248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Set f39249g;

    public b(String str, Set set, Set set2, int i11, int i12, e eVar, Set set3) {
        this.f39243a = str;
        this.f39244b = Collections.unmodifiableSet(set);
        this.f39245c = Collections.unmodifiableSet(set2);
        this.f39246d = i11;
        this.f39247e = i12;
        this.f39248f = eVar;
        this.f39249g = Collections.unmodifiableSet(set3);
    }

    public static a a(Class cls) {
        return new a(cls, new Class[0]);
    }

    public static a b(q qVar) {
        return new a(qVar, new q[0]);
    }

    public static b c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(q.a(cls));
        for (Class cls2 : clsArr) {
            hh.a(cls2, "Null interface");
            hashSet.add(q.a(cls2));
        }
        return new b(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new s2.e(obj), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f39244b.toArray()) + ">{" + this.f39246d + ", type=" + this.f39247e + ", deps=" + Arrays.toString(this.f39245c.toArray()) + "}";
    }
}
