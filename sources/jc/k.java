package jc;

import android.text.Editable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k extends ub.q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f25010b;

    public k(m mVar) {
        this.f25010b = mVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.f25010b.b().a();
    }

    @Override // ub.q, android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        this.f25010b.b().b();
    }
}
