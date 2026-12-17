package ao;

import bo.n0;
import com.google.protobuf.InvalidProtocolBufferException;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class s {
    public static final String COLLECTION_NAME = "userNotePreference";
    private Date creationTimestamp;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @re.h
    private String f1347id;
    private Date lastOpenTimestamp;
    private Date lastUpdatedTimestamp;
    private String noteId;
    private double notePinOrder;
    private String ownerId;
    private re.d preferenceData;
    private Date shareTimestamp;
    private String tagId;
    private boolean isStarred = false;
    private boolean isPinnedInTab = false;

    public Date getCreationTimestamp() {
        return this.creationTimestamp;
    }

    public String getId() {
        return this.f1347id;
    }

    public boolean getIsPinnedInTab() {
        return this.isPinnedInTab;
    }

    public boolean getIsStarred() {
        return this.isStarred;
    }

    public Date getLastOpenTimestamp() {
        return this.lastOpenTimestamp;
    }

    public Date getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp;
    }

    public String getNoteId() {
        return this.noteId;
    }

    public double getNotePinOrder() {
        return this.notePinOrder;
    }

    public double getNotePinOrderParsed() {
        double d11 = this.notePinOrder;
        return d11 == 0.0d ? this.lastUpdatedTimestamp.getTime() : d11;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public re.d getPreferenceData() {
        return this.preferenceData;
    }

    public Date getShareTimestamp() {
        return this.shareTimestamp;
    }

    public String getTagId() {
        return this.tagId;
    }

    public void setCreationTimestamp(Date date) {
        this.creationTimestamp = date;
    }

    public void setId(String str) {
        this.f1347id = str;
    }

    public void setIsPinnedInTab(boolean z5) {
        this.isPinnedInTab = z5;
    }

    public void setIsStarred(boolean z5) {
        this.isStarred = z5;
    }

    public void setLastOpenTimestamp(Date date) {
        this.lastOpenTimestamp = date;
    }

    public void setLastUpdatedTimestamp(Date date) {
        this.lastUpdatedTimestamp = date;
    }

    public void setNoteId(String str) {
        this.noteId = str;
    }

    public void setNotePinOrder(double d11) {
        this.notePinOrder = d11;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void setPreferenceData(re.d dVar) {
        try {
            tc.b.e(n0.w(dVar.f38091b.u()) != null);
            this.preferenceData = dVar;
        } catch (InvalidProtocolBufferException e10) {
            throw new RuntimeException(e10);
        }
    }

    public void setShareTimestamp(Date date) {
        this.shareTimestamp = date;
    }

    public void setTagId(String str) {
        this.tagId = str;
    }
}
