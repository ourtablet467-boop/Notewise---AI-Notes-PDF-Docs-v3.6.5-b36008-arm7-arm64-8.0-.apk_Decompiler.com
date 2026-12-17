package dt;

import android.graphics.Bitmap;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap.KeySetView f17051d;

    public f(e eVar, Bitmap bitmap, Set set) {
        super(eVar, bitmap);
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        this.f17051d = keySetViewNewKeySet;
        keySetViewNewKeySet.addAll(set);
    }
}
