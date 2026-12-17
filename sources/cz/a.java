package cz;

import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Optional f16304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Optional f16305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f16307d;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final b a() {
        if (this.f16307d == 1) {
            return new b(this.f16304a, this.f16305b, this.f16306c);
        }
        throw new IllegalStateException("Missing required properties: isEnabled");
    }
}
