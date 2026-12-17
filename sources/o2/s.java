package o2;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s implements Comparable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f31426c = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f31425b = new ArrayList();

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f31426c, ((s) obj).f31426c);
    }
}
