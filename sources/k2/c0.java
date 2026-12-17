package k2;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import uc.w3;
import uc.z3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f25454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f25455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f0 f25456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f25457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a0 f25458f;

    static {
        j3.q qVar = new j3.q();
        z3 z3Var = z3.f41363i;
        int i11 = uc.f1.f41183c;
        w3 w3Var = w3.f41348e;
        List list = Collections.EMPTY_LIST;
        w3 w3Var2 = w3.f41348e;
        x xVar = new x();
        a0 a0Var = a0.f25441a;
        qVar.a();
        xVar.a();
        f0 f0Var = f0.B;
        a.b0(0, 1, 2, 3, 4);
        n2.d0.F(5);
    }

    public c0(String str, w wVar, z zVar, y yVar, f0 f0Var, a0 a0Var) {
        this.f25453a = str;
        this.f25454b = zVar;
        this.f25455c = yVar;
        this.f25456d = f0Var;
        this.f25457e = wVar;
        this.f25458f = a0Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c0) {
                c0 c0Var = (c0) obj;
                if (!Objects.equals(this.f25453a, c0Var.f25453a) || !this.f25457e.equals(c0Var.f25457e) || !Objects.equals(this.f25454b, c0Var.f25454b) || !this.f25455c.equals(c0Var.f25455c) || !Objects.equals(this.f25456d, c0Var.f25456d) || !Objects.equals(this.f25458f, c0Var.f25458f)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = this.f25453a.hashCode() * 31;
        z zVar = this.f25454b;
        int iHashCode2 = (this.f25456d.hashCode() + ((this.f25457e.hashCode() + ((this.f25455c.hashCode() + ((iHashCode + (zVar != null ? zVar.hashCode() : 0)) * 31)) * 31)) * 31)) * 31;
        this.f25458f.getClass();
        return iHashCode2;
    }
}
