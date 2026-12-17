package es;

import android.graphics.RectF;
import cy.w3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RectF f18225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RectF f18226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RectF f18227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RectF f18228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w3 f18229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f18232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte f18233i;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final c a() {
        RectF rectF;
        RectF rectF2;
        RectF rectF3;
        RectF rectF4;
        w3 w3Var;
        if (this.f18233i == 7 && (rectF = this.f18225a) != null && (rectF2 = this.f18226b) != null && (rectF3 = this.f18227c) != null && (rectF4 = this.f18228d) != null && (w3Var = this.f18229e) != null) {
            return new c(rectF, rectF2, rectF3, rectF4, w3Var, this.f18230f, this.f18231g, this.f18232h);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f18225a == null) {
            sb2.append(" displayPageRect");
        }
        if (this.f18226b == null) {
            sb2.append(" originalPageRect");
        }
        if (this.f18227c == null) {
            sb2.append(" displayPageRectInPlayground");
        }
        if (this.f18228d == null) {
            sb2.append(" playgroundRect");
        }
        if (this.f18229e == null) {
            sb2.append(" pageInfo");
        }
        if ((this.f18233i & 1) == 0) {
            sb2.append(" playgroundViewWidth");
        }
        if ((this.f18233i & 2) == 0) {
            sb2.append(" playgroundViewHeight");
        }
        if ((this.f18233i & 4) == 0) {
            sb2.append(" zoomLevel");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }
}
