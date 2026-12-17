package ms;

import android.widget.FrameLayout;
import b00.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends FrameLayout implements d00.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f29374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29375c;

    @Override // d00.b
    public final Object b() {
        if (this.f29374b == null) {
            this.f29374b = new f(this);
        }
        return this.f29374b.b();
    }
}
