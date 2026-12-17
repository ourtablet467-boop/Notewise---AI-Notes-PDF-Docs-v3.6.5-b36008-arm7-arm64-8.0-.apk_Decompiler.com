package xe;

import la.y;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f45238c = new m(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final we.n f45239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f45240b;

    public m(we.n nVar, Boolean bool) {
        y.b(nVar == null || bool == null, "Precondition can specify \"exists\" or \"updateTime\" but not both", new Object[0]);
        this.f45239a = nVar;
        this.f45240b = bool;
    }

    public final boolean a(we.k kVar) {
        we.n nVar = this.f45239a;
        if (nVar != null) {
            if (kVar.d() && kVar.f44216c.equals(nVar)) {
                return true;
            }
            return false;
        }
        Boolean bool = this.f45240b;
        if (bool == null) {
            y.b(nVar == null && bool == null, "Precondition should be empty", new Object[0]);
            return true;
        }
        if (bool.booleanValue() == kVar.d()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0044  */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    public final boolean equals(Object obj) {
        Boolean bool;
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            Boolean bool2 = mVar.f45240b;
            we.n nVar = mVar.f45239a;
            we.n nVar2 = this.f45239a;
            if (nVar2 != null) {
                if (!nVar2.equals(nVar)) {
                    return false;
                }
                bool = this.f45240b;
                if (bool != null) {
                    return bool.equals(bool2);
                }
                if (bool2 == null) {
                    return true;
                }
            } else {
                if (nVar != null) {
                    return false;
                }
                bool = this.f45240b;
                if (bool != null) {
                    return bool.equals(bool2);
                }
                if (bool2 == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 0;
        we.n nVar = this.f45239a;
        int iHashCode2 = (nVar != null ? nVar.f44226b.hashCode() : 0) * 31;
        Boolean bool = this.f45240b;
        if (bool != null) {
            iHashCode = bool.hashCode();
        }
        return iHashCode2 + iHashCode;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String toString() {
        Boolean bool = this.f45240b;
        we.n nVar = this.f45239a;
        if (nVar == null && bool == null) {
            return "Precondition{<none>}";
        }
        if (nVar != null) {
            return "Precondition{updateTime=" + nVar + "}";
        }
        if (bool == null) {
            y.a("Invalid Precondition", new Object[0]);
            throw null;
        }
        return "Precondition{exists=" + bool + "}";
    }
}
