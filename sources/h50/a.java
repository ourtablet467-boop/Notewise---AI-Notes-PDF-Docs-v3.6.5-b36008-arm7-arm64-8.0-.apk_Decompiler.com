package h50;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;
import oa.ub;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements Iterable, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f22027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final char f22028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22029d = 1;

    public a(char c8, char c11) {
        this.f22027b = c8;
        this.f22028c = (char) ub.a(c8, c11, 1);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new b(this.f22027b, this.f22028c, this.f22029d);
    }
}
