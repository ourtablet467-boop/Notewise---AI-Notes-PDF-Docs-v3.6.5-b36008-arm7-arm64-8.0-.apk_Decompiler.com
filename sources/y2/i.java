package y2;

import android.media.MediaCodecInfo;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f45870b = new i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f45871c = new i();

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint c(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    @Override // y2.r
    public int a(Object obj) {
        String str = ((n) obj).f45875a;
        return (str.startsWith("OMX.google") || str.startsWith("c2.android")) ? 1 : 0;
    }

    public List b(String str, boolean z5, boolean z11) {
        return s.e(str, z5, z11);
    }
}
