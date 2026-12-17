package oc;

import com.google.android.gms.tasks.TaskCompletionSource;
import g60.v;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends da.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f32528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TaskCompletionSource f32529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f32530d;

    public f(g gVar, TaskCompletionSource taskCompletionSource) {
        v vVar = new v("OnRequestInstallCallback");
        this.f32530d = gVar;
        super(7);
        attachInterface(this, "com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback");
        this.f32528b = vVar;
        this.f32529c = taskCompletionSource;
    }
}
