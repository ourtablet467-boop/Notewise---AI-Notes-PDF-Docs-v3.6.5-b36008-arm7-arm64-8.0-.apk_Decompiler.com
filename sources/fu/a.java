package fu;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f19433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f19434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f19435c;

    public a(f fVar, c cVar, e eVar) {
        this.f19433a = fVar;
        this.f19434b = cVar;
        this.f19435c = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x0039  */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    public final boolean equals(Object obj) {
        c cVar;
        e eVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            e eVar2 = aVar.f19435c;
            c cVar2 = aVar.f19434b;
            f fVar = aVar.f19433a;
            f fVar2 = this.f19433a;
            if (fVar2 == null) {
                if (fVar == null) {
                    cVar = this.f19434b;
                    if (cVar == null) {
                        if (cVar2 == null) {
                            eVar = this.f19435c;
                            if (eVar == null) {
                                if (eVar2 == null) {
                                    return true;
                                }
                            } else if (eVar.equals(eVar2)) {
                                return true;
                            }
                        }
                    } else if (cVar.equals(cVar2)) {
                        eVar = this.f19435c;
                        if (eVar == null) {
                            if (eVar2 == null) {
                                return true;
                            }
                        } else if (eVar.equals(eVar2)) {
                            return true;
                        }
                    }
                }
            } else if (fVar2.equals(fVar)) {
                cVar = this.f19434b;
                if (cVar == null) {
                    if (cVar2 == null) {
                        eVar = this.f19435c;
                        if (eVar == null) {
                            if (eVar2 == null) {
                                return true;
                            }
                        } else if (eVar.equals(eVar2)) {
                            return true;
                        }
                    }
                } else if (cVar.equals(cVar2)) {
                    eVar = this.f19435c;
                    if (eVar == null) {
                        if (eVar2 == null) {
                            return true;
                        }
                    } else if (eVar.equals(eVar2)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 0;
        f fVar = this.f19433a;
        int iHashCode2 = ((fVar == null ? 0 : fVar.hashCode()) ^ 1000003) * 1000003;
        c cVar = this.f19434b;
        int iHashCode3 = (iHashCode2 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        e eVar = this.f19435c;
        if (eVar != null) {
            iHashCode = eVar.hashCode();
        }
        return iHashCode ^ iHashCode3;
    }

    public final String toString() {
        return "SketchSnapReason{forTranslating=" + this.f19433a + ", forResizing=" + this.f19434b + ", forRotating=" + this.f19435c + "}";
    }
}
