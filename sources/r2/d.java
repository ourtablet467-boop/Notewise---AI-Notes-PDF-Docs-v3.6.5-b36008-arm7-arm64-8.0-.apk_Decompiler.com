package r2;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f37274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f37275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f37276h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f37277i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f37278j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f37279l;

    public final String toString() {
        int i11 = this.f37269a;
        int i12 = this.f37270b;
        int i13 = this.f37271c;
        int i14 = this.f37272d;
        int i15 = this.f37273e;
        int i16 = this.f37274f;
        int i17 = this.f37275g;
        int i18 = this.f37276h;
        int i19 = this.f37277i;
        int i21 = this.f37278j;
        long j11 = this.k;
        int i22 = this.f37279l;
        String str = n2.d0.f29648a;
        Locale locale = Locale.US;
        StringBuilder sbN = n2.q.n(i11, i12, "DecoderCounters {\n decoderInits=", ",\n decoderReleases=", "\n queuedInputBuffers=");
        sbN.append(i13);
        sbN.append("\n skippedInputBuffers=");
        sbN.append(i14);
        sbN.append("\n renderedOutputBuffers=");
        sbN.append(i15);
        sbN.append("\n skippedOutputBuffers=");
        sbN.append(i16);
        sbN.append("\n droppedBuffers=");
        sbN.append(i17);
        sbN.append("\n droppedInputBuffers=");
        sbN.append(i18);
        sbN.append("\n maxConsecutiveDroppedBuffers=");
        sbN.append(i19);
        sbN.append("\n droppedToKeyframeEvents=");
        sbN.append(i21);
        sbN.append("\n totalVideoFrameProcessingOffsetUs=");
        sbN.append(j11);
        sbN.append("\n videoFrameProcessingOffsetCount=");
        sbN.append(i22);
        sbN.append("\n}");
        return sbN.toString();
    }
}
