package kv;

import cy.e4;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e4 f26744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1 f26745b;

    public a(e4 e4Var, f1 f1Var) {
        this.f26744a = e4Var;
        this.f26745b = f1Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f26744a.equals(aVar.f26744a) && this.f26745b.equals(aVar.f26745b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f26744a.hashCode() ^ 1000003) * 1000003) ^ this.f26745b.hashCode();
    }

    public final String toString() {
        return "BuiltInTemplateCategoryData{templateCategory=" + this.f26744a + ", thumbnailViewHolderDataList=" + this.f26745b + "}";
    }
}
