package zy;

import be.c2;
import be.d2;
import be.e2;
import be.h2;
import be.o0;
import c9.tz.ShkgrRFrwilc;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f48169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f48170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f48171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f48172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f48173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f48174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f48175g;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public o0 a() {
        String str;
        c2 c2Var;
        d2 d2Var;
        if (this.f48175g == 1 && (str = this.f48169a) != null && (c2Var = (c2) this.f48170b) != null && (d2Var = (d2) this.f48172d) != null) {
            return new o0(this.f48171c, str, c2Var, d2Var, (e2) this.f48173e, (h2) this.f48174f);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((1 & this.f48175g) == 0) {
            sb2.append(" timestamp");
        }
        if (this.f48169a == null) {
            sb2.append(" type");
        }
        if (((c2) this.f48170b) == null) {
            sb2.append(" app");
        }
        if (((d2) this.f48172d) == null) {
            sb2.append(" device");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public c c() {
        String str;
        String str2;
        f1 f1Var;
        f1 f1Var2;
        uc.h2 h2Var;
        if (this.f48175g == 1 && (str = this.f48169a) != null && (str2 = (String) this.f48170b) != null && (f1Var = (f1) this.f48172d) != null && (f1Var2 = (f1) this.f48173e) != null && (h2Var = (uc.h2) this.f48174f) != null) {
            return new c(str, str2, this.f48171c, f1Var, f1Var2, h2Var);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f48169a == null) {
            sb2.append(" noteId");
        }
        if (((String) this.f48170b) == null) {
            sb2.append(" pageId");
        }
        if ((1 & this.f48175g) == 0) {
            sb2.append(" changeTimestamp");
        }
        if (((f1) this.f48172d) == null) {
            sb2.append(" addedGroups");
        }
        if (((f1) this.f48173e) == null) {
            sb2.append(" modifiedGroups");
        }
        if (((uc.h2) this.f48174f) == null) {
            sb2.append(" deletedGroupIds");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public b b() {
        String str;
        String str2;
        f1 f1Var;
        f1 f1Var2;
        uc.h2 h2Var;
        if (this.f48175g == 1 && (str = this.f48169a) != null && (str2 = (String) this.f48170b) != null && (f1Var = (f1) this.f48172d) != null && (f1Var2 = (f1) this.f48173e) != null && (h2Var = (uc.h2) this.f48174f) != null) {
            return new b(str, str2, this.f48171c, f1Var, f1Var2, h2Var);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f48169a == null) {
            sb2.append(" noteId");
        }
        if (((String) this.f48170b) == null) {
            sb2.append(" pageId");
        }
        if ((1 & this.f48175g) == 0) {
            sb2.append(ShkgrRFrwilc.uyTCeZBAXEDxQ);
        }
        if (((f1) this.f48172d) == null) {
            sb2.append(" addedBlocks");
        }
        if (((f1) this.f48173e) == null) {
            sb2.append(" modifiedBlocks");
        }
        if (((uc.h2) this.f48174f) == null) {
            sb2.append(" deletedBlockIds");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }
}
