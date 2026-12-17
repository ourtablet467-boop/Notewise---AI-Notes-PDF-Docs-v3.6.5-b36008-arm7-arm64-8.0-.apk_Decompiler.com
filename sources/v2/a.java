package v2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f42048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f42049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f42050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f42051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f42052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f42053f;

    public a(long j11, int i11, ArrayList arrayList, List list, List list2, List list3) {
        this.f42048a = j11;
        this.f42049b = i11;
        this.f42050c = Collections.unmodifiableList(arrayList);
        this.f42051d = Collections.unmodifiableList(list);
        this.f42052e = Collections.unmodifiableList(list2);
        this.f42053f = Collections.unmodifiableList(list3);
    }
}
