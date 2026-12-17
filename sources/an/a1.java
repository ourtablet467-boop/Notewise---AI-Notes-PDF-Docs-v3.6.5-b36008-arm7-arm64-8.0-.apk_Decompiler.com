package an;

import java.util.List;
import java.util.Objects;
import s3.NmQI.dkBqHxjtKjAwuU;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a1 extends k2.a {
    private final List<String> editors;
    private final boolean isPublic;
    private final String noteId;
    private final boolean shouldSendEmail;
    private final List<String> viewers;

    public a1(String str, boolean z5, List<String> list, List<String> list2, boolean z11) {
        this.noteId = str;
        this.isPublic = z5;
        this.editors = list;
        this.viewers = list2;
        this.shouldSendEmail = z11;
    }

    public static a1 fromNoteAccess(cy.c cVar, boolean z5) {
        return new a1(cVar.getNoteId(), cVar.v(), cVar.u(), cVar.x(), z5);
    }

    public List<String> editors() {
        return this.editors;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a1) {
            a1 a1Var = (a1) obj;
            if (this.isPublic == a1Var.isPublic && this.shouldSendEmail == a1Var.shouldSendEmail && Objects.equals(this.noteId, a1Var.noteId) && Objects.equals(this.editors, a1Var.editors) && Objects.equals(this.viewers, a1Var.viewers)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        boolean z5 = this.isPublic;
        boolean z11 = this.shouldSendEmail;
        String str = this.noteId;
        List<String> list = this.editors;
        List<String> list2 = this.viewers;
        return Objects.hashCode(list2) + ((Objects.hashCode(list) + a2.b.b(k2.a.U(Boolean.hashCode(z5) * 31, 31, z11), 31, str)) * 31);
    }

    public boolean isPublic() {
        return this.isPublic;
    }

    public String noteId() {
        return this.noteId;
    }

    public boolean shouldSendEmail() {
        return this.shouldSendEmail;
    }

    public List<String> viewers() {
        return this.viewers;
    }

    public final String toString() {
        Object[] objArr = {this.noteId, Boolean.valueOf(this.isPublic), this.editors, this.viewers, Boolean.valueOf(this.shouldSendEmail)};
        String[] strArrSplit = "noteId;isPublic;editors;viewers;shouldSendEmail".length() == 0 ? new String[0] : "noteId;isPublic;editors;viewers;shouldSendEmail".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(a1.class, sb2, dkBqHxjtKjAwuU.eRrn);
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append("=");
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
