package ay;

import java.util.Optional;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f1791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f1792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f1793e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public bo.f f1794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f1 f1795g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f1 f1796h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Optional f1797i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte f1798j;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final c a() {
        if (this.f1798j == 7 && this.f1789a != null && this.f1790b != null && this.f1794f != null && this.f1795g != null && this.f1796h != null) {
            return new c(this.f1789a, this.f1790b, this.f1791c, this.f1792d, this.f1793e, this.f1794f, this.f1795g, this.f1796h, this.f1797i);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f1789a == null) {
            sb2.append(" id");
        }
        if (this.f1790b == null) {
            sb2.append(" name");
        }
        if ((this.f1798j & 1) == 0) {
            sb2.append(" lastUpdatedTimestamp");
        }
        if ((this.f1798j & 2) == 0) {
            sb2.append(" creationTimestamp");
        }
        if ((this.f1798j & 4) == 0) {
            sb2.append(" scheduledDeletionTimestamp");
        }
        if (this.f1794f == null) {
            sb2.append(" dbFolderInfo");
        }
        if (this.f1795g == null) {
            sb2.append(" noteList");
        }
        if (this.f1796h == null) {
            sb2.append(" childFolderList");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }
}
