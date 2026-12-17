package hh;

import com.huawei.hms.network.embedded.a1;
import java.util.Arrays;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22219a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f22220b = {a1.f11732q};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22221c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22222d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f22223e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f22224f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Optional f22225g = Optional.empty();

    public final void a(int i11, int... iArr) {
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
        this.f22220b = iArrCopyOf;
        iArrCopyOf[length] = i11;
    }

    public final void b() {
        this.f22221c = true;
        this.f22222d = true;
        this.f22223e = true;
        this.f22224f = true;
    }
}
