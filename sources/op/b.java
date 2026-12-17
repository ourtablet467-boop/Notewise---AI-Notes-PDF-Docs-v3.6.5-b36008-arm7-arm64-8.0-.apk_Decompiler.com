package op;

import cy.g2;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Optional f33434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Optional f33435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f33436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f33437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Optional f33438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f33439f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g2 f33440g;

    public b(Optional optional, Optional optional2, boolean z5, boolean z11, Optional optional3, boolean z12, g2 g2Var) {
        this.f33434a = optional;
        this.f33435b = optional2;
        this.f33436c = z5;
        this.f33437d = z11;
        this.f33438e = optional3;
        this.f33439f = z12;
        this.f33440g = g2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            b bVar = (b) ((e) obj);
            if (this.f33434a.equals(bVar.f33434a) && this.f33435b.equals(bVar.f33435b) && this.f33436c == bVar.f33436c && this.f33437d == bVar.f33437d && this.f33438e.equals(bVar.f33438e) && this.f33439f == bVar.f33439f && this.f33440g.equals(bVar.f33440g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = 1237;
        int iHashCode = (((((((((this.f33434a.hashCode() ^ 1000003) * 1000003) ^ this.f33435b.hashCode()) * 1000003) ^ (this.f33436c ? 1231 : 1237)) * 1000003) ^ (this.f33437d ? 1231 : 1237)) * 1000003) ^ this.f33438e.hashCode()) * 1000003;
        if (this.f33439f) {
            i11 = 1231;
        }
        return ((iHashCode ^ i11) * 1000003) ^ this.f33440g.hashCode();
    }

    public final String toString() {
        return "HomeItemViewHolderData{noteItemData=" + this.f33434a + ", folderItemData=" + this.f33435b + ", isSelected=" + this.f33436c + ", isInSelectionMode=" + this.f33437d + ", downloadingPercentage=" + this.f33438e + ", isDownloadFailed=" + this.f33439f + ", viewMode=" + this.f33440g + "}";
    }
}
