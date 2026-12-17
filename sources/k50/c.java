package k50;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements j50.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f25830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d50.b f25832c;

    public c(CharSequence input, int i11, d50.b getNextMatch) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(getNextMatch, "getNextMatch");
        this.f25830a = input;
        this.f25831b = i11;
        this.f25832c = getNextMatch;
    }

    @Override // j50.i
    public final Iterator iterator() {
        return new b(this);
    }
}
