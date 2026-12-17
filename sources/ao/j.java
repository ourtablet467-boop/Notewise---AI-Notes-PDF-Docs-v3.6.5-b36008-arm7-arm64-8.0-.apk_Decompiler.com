package ao;

import java.util.Date;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class j {
    public static final String COLLECTION_NAME = "noteDeletedContent";
    private Date creationTimestamp;
    private List<String> deletedPageIds;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @re.h
    private String f1340id;
    private Date lastUpdatedTimestamp;
    private String noteId;
    private String ownerId;

    public Date getCreationTimestamp() {
        return this.creationTimestamp;
    }

    public List<String> getDeletedPageIds() {
        return this.deletedPageIds;
    }

    public String getId() {
        return this.f1340id;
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

    public void setCreationTimestamp(Date date) {
        this.creationTimestamp = date;
    }

    public void setDeletedPageIds(List<String> list) {
        this.deletedPageIds = list;
    }

    public void setId(String str) {
        this.f1340id = str;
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
}
