package cz;

import cy.f2;
import cy.u3;
import df.f;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Optional f16308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Optional f16309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f16310c;

    public b(Optional optional, Optional optional2, boolean z5) {
        this.f16308a = optional;
        this.f16309b = optional2;
        this.f16310c = z5;
    }

    public static a a() {
        a aVar = new a();
        aVar.f16304a = Optional.empty();
        aVar.f16305b = Optional.empty();
        aVar.f16306c = true;
        aVar.f16307d = (byte) (1 | aVar.f16307d);
        return aVar;
    }

    public final String b() {
        Optional optional = this.f16308a;
        if (optional.isPresent()) {
            return ((u3) optional.get()).getNoteId();
        }
        Optional optional2 = this.f16309b;
        return optional2.isPresent() ? ((f2) optional2.get()).getId() : "";
    }

    public final String c() {
        Optional optional = this.f16308a;
        if (optional.isPresent()) {
            return ((u3) optional.get()).G();
        }
        Optional optional2 = this.f16309b;
        return optional2.isPresent() ? ((f2) optional2.get()).getName() : "";
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f16308a.equals(bVar.f16308a) && this.f16309b.equals(bVar.f16309b) && this.f16310c == bVar.f16310c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f16308a.hashCode() ^ 1000003) * 1000003) ^ this.f16309b.hashCode()) * 1000003) ^ (this.f16310c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TargetSelectionItemViewHolderData{noteInfo=");
        sb2.append(this.f16308a);
        sb2.append(", folderInfo=");
        sb2.append(this.f16309b);
        sb2.append(", isEnabled=");
        return f.n(sb2, this.f16310c, "}");
    }
}
