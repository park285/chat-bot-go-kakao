package eq;

import cq.ChatRoom;
import cq.OpenLink;
import cq.OpenLinkCategory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: eq.M, reason: from toString */
/* JADX INFO: compiled from: CreateLink.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, d2 = {"Leq/M;", "", "Lcq/l;", "openLink", "Lcq/g;", "chatRoom", "Lcq/m;", "openLinkCategory", "<init>", "(Lcq/l;Lcq/g;Lcq/m;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcq/l;", "b", "()Lcq/l;", "Lcq/g;", "()Lcq/g;", "c", "Lcq/m;", "()Lcq/m;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Response {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final OpenLink openLink;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final ChatRoom chatRoom;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final OpenLinkCategory openLinkCategory;

    public Response(OpenLink openLink, ChatRoom chatRoom, OpenLinkCategory openLinkCategory) {
        Intrinsics.j(openLink, "openLink");
        this.openLink = openLink;
        this.chatRoom = chatRoom;
        this.openLinkCategory = openLinkCategory;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ChatRoom getChatRoom() {
        return this.chatRoom;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final OpenLink getOpenLink() {
        return this.openLink;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final OpenLinkCategory getOpenLinkCategory() {
        return this.openLinkCategory;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Response)) {
            return false;
        }
        Response response = (Response) other;
        return Intrinsics.e(this.openLink, response.openLink) && Intrinsics.e(this.chatRoom, response.chatRoom) && Intrinsics.e(this.openLinkCategory, response.openLinkCategory);
    }

    public int hashCode() {
        int iHashCode = this.openLink.hashCode() * 31;
        ChatRoom chatRoom = this.chatRoom;
        int iHashCode2 = (iHashCode + (chatRoom == null ? 0 : chatRoom.hashCode())) * 31;
        OpenLinkCategory openLinkCategory = this.openLinkCategory;
        return iHashCode2 + (openLinkCategory != null ? openLinkCategory.hashCode() : 0);
    }

    public String toString() {
        return "Response(openLink=" + this.openLink + ", chatRoom=" + this.chatRoom + ", openLinkCategory=" + this.openLinkCategory + ")";
    }
}
