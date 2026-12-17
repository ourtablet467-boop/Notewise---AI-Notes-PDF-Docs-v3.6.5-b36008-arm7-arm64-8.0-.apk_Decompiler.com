package ay;

import cy.e2;
import cy.f2;
import java.util.Optional;
import na.wd;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f2 f1809j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final bo.f f1815f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f1 f1816g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f1 f1817h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Optional f1818i;

    static {
        e2 e2VarZ = f2.z();
        e2VarZ.m("ROOT");
        e2VarZ.n(true);
        e2VarZ.l(wd.a(-1));
        f1809j = (f2) e2VarZ.m19build();
    }

    public c(String str, String str2, long j11, long j12, long j13, bo.f fVar, f1 f1Var, f1 f1Var2, Optional optional) {
        this.f1810a = str;
        this.f1811b = str2;
        this.f1812c = j11;
        this.f1813d = j12;
        this.f1814e = j13;
        this.f1815f = fVar;
        this.f1816g = f1Var;
        this.f1817h = f1Var2;
        this.f1818i = optional;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f1810a.equals(cVar.f1810a) && this.f1811b.equals(cVar.f1811b) && this.f1812c == cVar.f1812c && this.f1813d == cVar.f1813d && this.f1814e == cVar.f1814e && this.f1815f.equals(cVar.f1815f) && this.f1816g.equals(cVar.f1816g) && this.f1817h.equals(cVar.f1817h) && this.f1818i.equals(cVar.f1818i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.f1810a.hashCode() ^ 1000003) * 1000003) ^ this.f1811b.hashCode()) * 1000003;
        long j11 = this.f1812c;
        int i11 = (iHashCode ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f1813d;
        int i12 = (i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        long j13 = this.f1814e;
        return ((((((((i12 ^ ((int) (j13 ^ (j13 >>> 32)))) * 1000003) ^ this.f1815f.hashCode()) * 1000003) ^ this.f1816g.hashCode()) * 1000003) ^ this.f1817h.hashCode()) * 1000003) ^ this.f1818i.hashCode();
    }

    public final String toString() {
        return "Folder{id=" + this.f1810a + ", name=" + this.f1811b + ", lastUpdatedTimestamp=" + this.f1812c + ", creationTimestamp=" + this.f1813d + ", scheduledDeletionTimestamp=" + this.f1814e + ", dbFolderInfo=" + this.f1815f + ", noteList=" + this.f1816g + ", childFolderList=" + this.f1817h + ", parentFolderId=" + this.f1818i + "}";
    }
}
