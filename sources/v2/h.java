package v2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f42091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f42092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f42093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f42094d;

    public h(String str, long j11, ArrayList arrayList, List list) {
        this.f42091a = str;
        this.f42092b = j11;
        this.f42093c = Collections.unmodifiableList(arrayList);
        this.f42094d = Collections.unmodifiableList(list);
    }
}
