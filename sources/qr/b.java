package qr;

import cy.o3;
import cy.w3;
import df.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o3 f36896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w3 f36897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f36898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f36899d;

    public b(o3 o3Var, w3 w3Var, boolean z5, boolean z11) {
        this.f36896a = o3Var;
        this.f36897b = w3Var;
        this.f36898c = z5;
        this.f36899d = z11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f36896a.equals(bVar.f36896a) && this.f36897b.equals(bVar.f36897b) && this.f36898c == bVar.f36898c && this.f36899d == bVar.f36899d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = 1237;
        int iHashCode = (((((this.f36896a.hashCode() ^ 1000003) * 1000003) ^ this.f36897b.hashCode()) * 1000003) ^ (this.f36898c ? 1231 : 1237)) * 1000003;
        if (this.f36899d) {
            i11 = 1231;
        }
        return iHashCode ^ i11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NoteExportPageItemViewHolderData{basicNoteInfo=");
        sb2.append(this.f36896a);
        sb2.append(", simpleNotePageInfo=");
        sb2.append(this.f36897b);
        sb2.append(", isSelected=");
        sb2.append(this.f36898c);
        sb2.append(", shouldInvertColor=");
        return f.n(sb2, this.f36899d, "}");
    }
}
