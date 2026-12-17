package aw;

import android.content.res.ColorStateList;
import com.google.android.material.button.MaterialButton;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f1720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1723e;

    public /* synthetic */ s(MaterialButton materialButton, int i11, int i12, int i13, int i14) {
        this.f1719a = i14;
        this.f1720b = materialButton;
        this.f1721c = i11;
        this.f1722d = i12;
        this.f1723e = i13;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        MaterialButton materialButton = (MaterialButton) obj;
        switch (this.f1719a) {
            case 0:
                if (materialButton != this.f1720b) {
                    materialButton.setBackgroundColor(0);
                    materialButton.setIconTint(ColorStateList.valueOf(this.f1723e));
                } else {
                    materialButton.setBackgroundColor(this.f1721c);
                    materialButton.setIconTint(ColorStateList.valueOf(this.f1722d));
                }
                break;
            case 1:
                if (materialButton != this.f1720b) {
                    materialButton.setBackgroundColor(0);
                    materialButton.setIconTint(ColorStateList.valueOf(this.f1723e));
                } else {
                    materialButton.setBackgroundColor(this.f1721c);
                    materialButton.setIconTint(ColorStateList.valueOf(this.f1722d));
                }
                break;
            default:
                if (materialButton != this.f1720b) {
                    materialButton.setBackgroundColor(0);
                    materialButton.setIconTint(ColorStateList.valueOf(this.f1723e));
                } else {
                    materialButton.setBackgroundColor(this.f1721c);
                    materialButton.setIconTint(ColorStateList.valueOf(this.f1722d));
                }
                break;
        }
    }
}
