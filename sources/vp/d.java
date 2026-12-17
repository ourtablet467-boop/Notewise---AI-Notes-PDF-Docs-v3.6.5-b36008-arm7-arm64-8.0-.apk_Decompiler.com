package vp;

import cy.t3;
import cy.u3;
import cy.v3;
import java.util.Objects;
import java.util.Optional;
import s.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Optional f43531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Optional f43532c;

    public d(Optional optional, Optional optional2) {
        this.f43531b = optional;
        this.f43532c = optional2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (Objects.equals(this.f43531b, dVar.f43531b) && Objects.equals(this.f43532c, dVar.f43532c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f43532c) + (Objects.hashCode(this.f43531b) * 31);
    }

    public final d m0(long j11) {
        Optional optional = this.f43531b;
        if (!optional.isPresent() || ((u3) optional.get()).C().C() >= j11) {
            return this;
        }
        t3 t3Var = (t3) ((u3) optional.get()).m27toBuilder();
        v3 v3Var = (v3) ((u3) optional.get()).C().m27toBuilder();
        v3Var.o(j11);
        t3Var.n(v3Var);
        return new d(Optional.of((u3) t3Var.m19build()), Optional.empty());
    }

    public final String toString() {
        Object[] objArr = {this.f43531b, this.f43532c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        f.v(d.class, sb2, "[");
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
