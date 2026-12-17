package ut;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f41557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ku.b f41558b;

    public a(boolean z5, ku.b bVar) {
        this.f41557a = z5;
        this.f41558b = bVar;
    }

    public static a a() {
        return new a(false, null);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                ku.b bVar = aVar.f41558b;
                if (this.f41557a == aVar.f41557a) {
                    ku.b bVar2 = this.f41558b;
                    if (bVar2 == null) {
                        if (bVar == null) {
                        }
                    } else if (bVar2.equals(bVar)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i11 = ((this.f41557a ? 1231 : 1237) ^ 1000003) * 1000003;
        ku.b bVar = this.f41558b;
        return i11 ^ (bVar == null ? 0 : bVar.hashCode());
    }

    public final String toString() {
        return "SketchTextSelectionManagerActionResult{isActionHandled=" + this.f41557a + ", updatedTextSelectionInfo=" + this.f41558b + "}";
    }
}
