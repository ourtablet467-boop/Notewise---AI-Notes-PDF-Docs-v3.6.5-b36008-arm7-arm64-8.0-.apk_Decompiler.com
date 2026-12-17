package c30;

import b3.i1;
import java.util.StringJoiner;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f3971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k30.g f3972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3973c;

    public d(b bVar, k30.g gVar, int i11) {
        if (bVar == null) {
            throw new NullPointerException("Null aggregation");
        }
        this.f3971a = bVar;
        if (gVar == null) {
            throw new NullPointerException("Null attributesProcessor");
        }
        this.f3972b = gVar;
        this.f3973c = i11;
    }

    public static i1 a() {
        i1 i1Var = new i1((char) 0, 2);
        i1Var.f2197d = k30.c.f25771a;
        i1Var.f2198e = k30.g.f25777a;
        i1Var.f2196c = 2000;
        return i1Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f3971a.equals(dVar.f3971a) && this.f3972b.equals(dVar.f3972b) && this.f3973c == dVar.f3973c;
    }

    public final int hashCode() {
        return this.f3973c ^ ((((((1000003 * 1000003) * 1000003) ^ this.f3971a.hashCode()) * 1000003) ^ this.f3972b.hashCode()) * 1000003);
    }

    public final String toString() {
        StringJoiner stringJoiner = new StringJoiner(", ", "View{", "}");
        stringJoiner.add("aggregation=" + this.f3971a);
        stringJoiner.add("attributesProcessor=" + this.f3972b);
        stringJoiner.add("cardinalityLimit=" + this.f3973c);
        return stringJoiner.toString();
    }
}
