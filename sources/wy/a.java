package wy;

import uc.l1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1 f44761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l1 f44762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l1 f44763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l1 f44764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l1 f44765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l1 f44766f;

    public a(l1 l1Var, l1 l1Var2, l1 l1Var3, l1 l1Var4, l1 l1Var5, l1 l1Var6) {
        this.f44761a = l1Var;
        this.f44762b = l1Var2;
        this.f44763c = l1Var3;
        this.f44764d = l1Var4;
        this.f44765e = l1Var5;
        this.f44766f = l1Var6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f44761a.equals(aVar.f44761a) && this.f44762b.equals(aVar.f44762b) && this.f44763c.equals(aVar.f44763c) && this.f44764d.equals(aVar.f44764d) && this.f44765e.equals(aVar.f44765e) && this.f44766f.equals(aVar.f44766f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((this.f44761a.hashCode() ^ 1000003) * 1000003) ^ this.f44762b.hashCode()) * 1000003) ^ this.f44763c.hashCode()) * 1000003) ^ this.f44764d.hashCode()) * 1000003) ^ this.f44765e.hashCode()) * 1000003) ^ this.f44766f.hashCode();
    }

    public final String toString() {
        return "StorageNoteIdRegenerationResult{noteIdMap=" + this.f44761a + ", pageIdMap=" + this.f44762b + ", imageIdMap=" + this.f44763c + ", pdfIdMap=" + this.f44764d + ", audioRecordingIdMap=" + this.f44765e + ", videoIdMap=" + this.f44766f + "}";
    }
}
