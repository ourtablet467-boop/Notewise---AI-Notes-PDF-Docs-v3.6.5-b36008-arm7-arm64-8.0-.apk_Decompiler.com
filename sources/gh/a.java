package gh;

import com.google.android.gms.internal.mlkit_vision_digital_ink.cc;
import com.google.android.gms.internal.mlkit_vision_digital_ink.e5;
import com.google.android.gms.internal.mlkit_vision_digital_ink.zl;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends zl {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e5 f20586b = e5.d(cc.DOWNLOAD_PENDING, cc.DOWNLOAD_UNSPECIFIED, cc.DOWNLOAD_DOWNLOADED);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e5 f20587c = e5.d(cc.GET_DOWNLOADED_FILES_PENDING, cc.GET_DOWNLOADED_FILES_UNSPECIFIED, cc.GET_DOWNLOADED_FILES_DOWNLOADED);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f20588a;

    static {
        e5.d(cc.IS_MODEL_DOWNLOADED_PENDING, cc.IS_MODEL_DOWNLOADED_UNSPECIFIED, cc.IS_MODEL_DOWNLOADED_DOWNLOADED);
    }

    public a(d dVar) {
        this.f20588a = dVar;
    }
}
