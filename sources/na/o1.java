package na;

import android.content.ClipData;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ClipData f30449a = ClipData.newIntent("", new Intent());

    public static boolean a(int i11, int i12) {
        return (i11 & i12) == i12;
    }
}
