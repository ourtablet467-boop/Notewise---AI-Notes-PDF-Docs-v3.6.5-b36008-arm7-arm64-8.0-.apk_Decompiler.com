package qr;

import cy.o3;
import cy.w3;
import xt.c;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o3 f36891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w3 f36892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f36894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f36895e;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final b a() {
        o3 o3Var;
        w3 w3Var;
        if (this.f36895e == 3 && (o3Var = this.f36891a) != null && (w3Var = this.f36892b) != null) {
            return new b(o3Var, w3Var, this.f36893c, this.f36894d);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f36891a == null) {
            sb2.append(" basicNoteInfo");
        }
        if (this.f36892b == null) {
            sb2.append(" simpleNotePageInfo");
        }
        if ((this.f36895e & 1) == 0) {
            sb2.append(" isSelected");
        }
        if ((this.f36895e & 2) == 0) {
            sb2.append(" shouldInvertColor");
        }
        throw new IllegalStateException(c.f(sb2, "Missing required properties:"));
    }
}
