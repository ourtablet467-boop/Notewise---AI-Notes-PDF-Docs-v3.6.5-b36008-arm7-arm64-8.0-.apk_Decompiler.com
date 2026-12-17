package op;

import cy.g2;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Optional f33426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Optional f33427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Optional f33430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f33431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g2 f33432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f33433h;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final b a() {
        g2 g2Var;
        boolean z5 = true;
        if (this.f33433h == 7 && (g2Var = this.f33432g) != null) {
            Optional optional = this.f33426a;
            Optional optional2 = this.f33427b;
            b bVar = new b(optional, optional2, this.f33428c, this.f33429d, this.f33430e, this.f33431f, g2Var);
            tc.b.e(optional2.isPresent() || optional.isPresent());
            if (optional2.isPresent() && optional.isPresent()) {
                z5 = false;
            }
            tc.b.e(z5);
            return bVar;
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f33433h & 1) == 0) {
            sb2.append(" isSelected");
        }
        if ((this.f33433h & 2) == 0) {
            sb2.append(" isInSelectionMode");
        }
        if ((this.f33433h & 4) == 0) {
            sb2.append(" isDownloadFailed");
        }
        if (this.f33432g == null) {
            sb2.append(" viewMode");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }
}
