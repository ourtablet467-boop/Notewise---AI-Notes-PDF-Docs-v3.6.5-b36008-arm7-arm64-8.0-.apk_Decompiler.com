package tq;

import android.content.Context;
import com.yygg.note.app.R;
import cy.s;
import uc.h2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h2 f40496a = h2.p(s.SKETCH_BLOCK_TYPE_PEN_BLOCK, s.SKETCH_BLOCK_TYPE_CREATIVE_BRUSH_BLOCK, s.SKETCH_BLOCK_TYPE_HIGHLIGHTER_BLOCK, s.SKETCH_BLOCK_TYPE_TAPE_BLOCK, s.SKETCH_BLOCK_TYPE_IMAGE_BLOCK);

    public static String a(Context context) {
        int days = (int) oz.a.f33652h.toDays();
        return context.getString(R.string.language_change_reminder_message, context.getResources().getQuantityString(R.plurals.days, days, Integer.valueOf(days)));
    }
}
