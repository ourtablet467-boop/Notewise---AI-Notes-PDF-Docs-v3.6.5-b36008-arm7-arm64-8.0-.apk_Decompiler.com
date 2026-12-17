package ao;

import java.util.Date;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class m {
    public static final String COLLECTION_NAME = "pageDeletedContent";
    private Date creationTimestamp;
    private List<String> deletedBlockIds;
    private List<String> deletedGroupIds;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @re.h
    private String f1341id;
    private Date lastUpdatedTimestamp;
    private String noteId;
    private String ownerId;
    private String pageId;

    public Date getCreationTimestamp() {
        return this.creationTimestamp;
    }

    public List<String> getDeletedBlockIds() {
        return this.deletedBlockIds;
    }

    public List<String> getDeletedGroupIds() {
        return this.deletedGroupIds;
    }

    public String getId() {
        return this.f1341id;
    }

    public Date getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp;
    }

    public String getNoteId() {
        return this.noteId;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public String getPageId() {
        return this.pageId;
    }

    public void setCreationTimestamp(Date date) {
        this.creationTimestamp = date;
    }

    public void setDeletedBlockIds(List<String> list) {
        this.deletedBlockIds = list;
    }

    public void setDeletedGroupIds(List<String> list) {
        this.deletedGroupIds = list;
    }

    public void setId(String str) {
        this.f1341id = str;
    }

    public void setLastUpdatedTimestamp(Date date) {
        this.lastUpdatedTimestamp = date;
    }

    public void setNoteId(String str) {
        this.noteId = str;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setPageId(String str) {
        this.pageId = str;
    }
}
