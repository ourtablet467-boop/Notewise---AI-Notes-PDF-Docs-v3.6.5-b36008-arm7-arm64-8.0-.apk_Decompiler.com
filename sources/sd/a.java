package sd;

import java.util.Collections;
import java.util.HashSet;
import na.hh;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f39236a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f39237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f39238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f39239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f39240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f39241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashSet f39242g;

    public a(Class cls, Class[] clsArr) {
        HashSet hashSet = new HashSet();
        this.f39237b = hashSet;
        this.f39238c = new HashSet();
        this.f39239d = 0;
        this.f39240e = 0;
        this.f39242g = new HashSet();
        hashSet.add(q.a(cls));
        for (Class cls2 : clsArr) {
            hh.a(cls2, "Null interface");
            this.f39237b.add(q.a(cls2));
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(j jVar) {
        if (this.f39237b.contains(jVar.f39266a)) {
            throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
        }
        this.f39238c.add(jVar);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final b b() {
        if (this.f39241f != null) {
            return new b(this.f39236a, new HashSet(this.f39237b), new HashSet(this.f39238c), this.f39239d, this.f39240e, this.f39241f, this.f39242g);
        }
        throw new IllegalStateException("Missing required property: factory.");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void c(int i11) {
        if (!(this.f39239d == 0)) {
            throw new IllegalStateException("Instantiation type has already been set.");
        }
        this.f39239d = i11;
    }

    public a(q qVar, q[] qVarArr) {
        HashSet hashSet = new HashSet();
        this.f39237b = hashSet;
        this.f39238c = new HashSet();
        this.f39239d = 0;
        this.f39240e = 0;
        this.f39242g = new HashSet();
        hashSet.add(qVar);
        for (q qVar2 : qVarArr) {
            hh.a(qVar2, "Null interface");
        }
        Collections.addAll(this.f39237b, qVarArr);
    }
}
