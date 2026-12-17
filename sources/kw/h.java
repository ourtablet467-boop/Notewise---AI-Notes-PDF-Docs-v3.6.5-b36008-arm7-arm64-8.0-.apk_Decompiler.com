package kw;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.yygg.note.app.R;
import rs.tYZV.rDwfgPvJwavdOj;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f26793b;

    public void setImageBitmap(Bitmap bitmap) {
        this.f26793b.setImageBitmap(bitmap);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public h(b00.h hVar) {
        super(hVar);
        View viewInflate = LayoutInflater.from(hVar).inflate(R.layout.view_tool_preview_image, (ViewGroup) this, false);
        addView(viewInflate);
        if (viewInflate != null) {
            this.f26793b = (ImageView) viewInflate;
            return;
        }
        throw new NullPointerException(rDwfgPvJwavdOj.Narmg);
    }
}
