package jc;

import com.google.android.material.internal.CheckableImageButton;
import na.g0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f24993e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(m mVar, int i11) {
        super(mVar);
        this.f24993e = i11;
    }

    @Override // jc.n
    public void q() {
        switch (this.f24993e) {
            case 0:
                m mVar = this.f25034b;
                mVar.f25025p = null;
                CheckableImageButton checkableImageButton = mVar.f25018h;
                checkableImageButton.setOnLongClickListener(null);
                g0.d(checkableImageButton, null);
                break;
        }
    }
}
