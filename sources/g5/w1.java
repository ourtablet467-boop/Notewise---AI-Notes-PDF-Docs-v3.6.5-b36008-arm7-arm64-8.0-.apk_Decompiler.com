package g5;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.Arrays;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f20244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f20246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f20247g;

    public w1(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f20247g = staggeredGridLayoutManager;
        a();
    }

    public final void a() {
        this.f20241a = -1;
        this.f20242b = IntCompanionObject.MIN_VALUE;
        this.f20243c = false;
        this.f20244d = false;
        this.f20245e = false;
        int[] iArr = this.f20246f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }
}
